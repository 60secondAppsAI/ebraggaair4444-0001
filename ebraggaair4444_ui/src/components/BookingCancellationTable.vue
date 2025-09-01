
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Booking Cancellations</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalBookingCancellations = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalBookingCancellations">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add BookingCancellation</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="BookingCancellationId" type="text" placeholder="Enter BookingCancellationId" v-model="bookingCancellationToAdd.bookingCancellationId"></base-input>
  <base-input label="CancellationDate" type="text" placeholder="Enter CancellationDate" v-model="bookingCancellationToAdd.cancellationDate"></base-input>
  <base-input label="CancellationFee" type="text" placeholder="Enter CancellationFee" v-model="bookingCancellationToAdd.cancellationFee"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">BookingCancellations</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="bookingCancellations" :row-key="record => record.BookingCancellationId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="bookingCancellationId" slot-scope="dataIndex">
	              	<router-link  :to="`/bookingCancellation/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <BookingCancellationPictureView :bookingCancellations="bookingCancellations" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import BookingCancellationService from "../services/BookingCancellationService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import BookingCancellationPictureView from './BookingCancellationPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const bookingCancellationsColumns = [
  "bookingCancellationId",
  "bookingCancellationId"
]

export default {
  props: {
    bookingCancellations: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    BookingCancellationPictureView
  },

  data() {
    return {
      modalBookingCancellations: false,
        isTableView: false,

      columns: [
        {
          title: 'Booking Cancellation Id',
		dataIndex: 'bookingCancellationId',
          visible: true,
          scopedSlots: { customRender: 'bookingCancellationId' },
          sorter: true
          //sorter: (a, b) => a.bookingCancellationId - b.bookingCancellationId,
          //sorter: (a, b) => a.bookingCancellationId.localeCompare(b.bookingCancellationId),
        },
        {
          title: 'Cancellation Date',
		dataIndex: 'cancellationDate',
          visible: true,
          scopedSlots: { customRender: 'cancellationDate' },
          sorter: true
          //sorter: (a, b) => a.cancellationDate - b.cancellationDate,
          //sorter: (a, b) => a.cancellationDate.localeCompare(b.cancellationDate),
        },
        {
          title: 'Cancellation Fee',
		dataIndex: 'cancellationFee',
          visible: true,
          scopedSlots: { customRender: 'cancellationFee' },
          sorter: true
          //sorter: (a, b) => a.cancellationFee - b.cancellationFee,
          //sorter: (a, b) => a.cancellationFee.localeCompare(b.cancellationFee),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} bookingCancellations`,
			},

			bookingCancellations: [],
			bookingCancellationToAdd: {},

			bookingCancellationsTable: {
				columns: [...bookingCancellationsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'bookingCancellationId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForBookingCancellationsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderBookingCancellationsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let bookingCancellationsTableData = [];
			for (let i = 0; i < this.bookingCancellations.length; i++) {
				bookingCancellationsTableData.push({
					id: i,
					bookingCancellationId: this.bookingCancellations[i].bookingCancellationId,
					bookingCancellationId: this.bookingCancellations[i].bookingCancellationId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-booking-cancellations', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToAddressDetail(id) {
	      this.$router.push({ name: 'AddressDetail', params: { addressId: id.toString() }})
	    },
	    routingToAmenitiesDetail(id) {
	      this.$router.push({ name: 'AmenitiesDetail', params: { amenitiesId: id.toString() }})
	    },
	    routingToImageDetail(id) {
	      this.$router.push({ name: 'ImageDetail', params: { imageId: id.toString() }})
	    },
	    routingToPolicyDetail(id) {
	      this.$router.push({ name: 'PolicyDetail', params: { policyId: id.toString() }})
	    },
	    routingToSupportTicketDetail(id) {
	      this.$router.push({ name: 'SupportTicketDetail', params: { supportTicketId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToIdentityVerificationDetail(id) {
	      this.$router.push({ name: 'IdentityVerificationDetail', params: { identityVerificationId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToHostVerificationDetail(id) {
	      this.$router.push({ name: 'HostVerificationDetail', params: { hostVerificationId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
	    routingToCleaningScheduleDetail(id) {
	      this.$router.push({ name: 'CleaningScheduleDetail', params: { cleaningScheduleId: id.toString() }})
	    },
	    routingToBookingCancellationDetail(id) {
	      this.$router.push({ name: 'BookingCancellationDetail', params: { bookingCancellationId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalBookingCancellations = false;
	
	      const currentDate = new Date().getTime();
	      this.bookingCancellationToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.bookingCancellationToAdd);
	      console.log(jsonData);
	      
	      const res = await BookingCancellationService.addBookingCancellation(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderBookingCancellationsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.bookingCancellation-link {
	color: #11ba81;
}

</style>
