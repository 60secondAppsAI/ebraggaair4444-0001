
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Cleaning Schedules</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalCleaningSchedules = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalCleaningSchedules">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add CleaningSchedule</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="CleaningScheduleId" type="text" placeholder="Enter CleaningScheduleId" v-model="cleaningScheduleToAdd.cleaningScheduleId"></base-input>
  <base-input label="DateScheduled" type="text" placeholder="Enter DateScheduled" v-model="cleaningScheduleToAdd.dateScheduled"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">CleaningSchedules</span>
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
            <a-table :columns="columnsBound" :data-source="cleaningSchedules" :row-key="record => record.CleaningScheduleId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="cleaningScheduleId" slot-scope="dataIndex">
	              	<router-link  :to="`/cleaningSchedule/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <CleaningSchedulePictureView :cleaningSchedules="cleaningSchedules" />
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
import CleaningScheduleService from "../services/CleaningScheduleService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import CleaningSchedulePictureView from './CleaningSchedulePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const cleaningSchedulesColumns = [
  "cleaningScheduleId",
  "cleaningScheduleId"
]

export default {
  props: {
    cleaningSchedules: {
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
    CleaningSchedulePictureView
  },

  data() {
    return {
      modalCleaningSchedules: false,
        isTableView: false,

      columns: [
        {
          title: 'Cleaning Schedule Id',
		dataIndex: 'cleaningScheduleId',
          visible: true,
          scopedSlots: { customRender: 'cleaningScheduleId' },
          sorter: true
          //sorter: (a, b) => a.cleaningScheduleId - b.cleaningScheduleId,
          //sorter: (a, b) => a.cleaningScheduleId.localeCompare(b.cleaningScheduleId),
        },
        {
          title: 'Date Scheduled',
		dataIndex: 'dateScheduled',
          visible: true,
          scopedSlots: { customRender: 'dateScheduled' },
          sorter: true
          //sorter: (a, b) => a.dateScheduled - b.dateScheduled,
          //sorter: (a, b) => a.dateScheduled.localeCompare(b.dateScheduled),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} cleaningSchedules`,
			},

			cleaningSchedules: [],
			cleaningScheduleToAdd: {},

			cleaningSchedulesTable: {
				columns: [...cleaningSchedulesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'cleaningScheduleId',           // Column to sort by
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
			this.$root.$emit('searchQueryForCleaningSchedulesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderCleaningSchedulesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let cleaningSchedulesTableData = [];
			for (let i = 0; i < this.cleaningSchedules.length; i++) {
				cleaningSchedulesTableData.push({
					id: i,
					cleaningScheduleId: this.cleaningSchedules[i].cleaningScheduleId,
					cleaningScheduleId: this.cleaningSchedules[i].cleaningScheduleId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-cleaning-schedules', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalCleaningSchedules = false;
	
	      const currentDate = new Date().getTime();
	      this.cleaningScheduleToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.cleaningScheduleToAdd);
	      console.log(jsonData);
	      
	      const res = await CleaningScheduleService.addCleaningSchedule(jsonData);
	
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
	    this.renderCleaningSchedulesTable();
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

.cleaningSchedule-link {
	color: #11ba81;
}

</style>
