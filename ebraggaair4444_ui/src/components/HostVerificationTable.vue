
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Host Verifications</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalHostVerifications = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalHostVerifications">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add HostVerification</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="HostVerificationId" type="text" placeholder="Enter HostVerificationId" v-model="hostVerificationToAdd.hostVerificationId"></base-input>
  <base-input label="VerificationType" type="text" placeholder="Enter VerificationType" v-model="hostVerificationToAdd.verificationType"></base-input>
  <base-input label="Status" type="text" placeholder="Enter Status" v-model="hostVerificationToAdd.status"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">HostVerifications</span>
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
            <a-table :columns="columnsBound" :data-source="hostVerifications" :row-key="record => record.HostVerificationId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="hostVerificationId" slot-scope="dataIndex">
	              	<router-link  :to="`/hostVerification/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <HostVerificationPictureView :hostVerifications="hostVerifications" />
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
import HostVerificationService from "../services/HostVerificationService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import HostVerificationPictureView from './HostVerificationPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const hostVerificationsColumns = [
  "hostVerificationId",
  "hostVerificationId"
]

export default {
  props: {
    hostVerifications: {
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
    HostVerificationPictureView
  },

  data() {
    return {
      modalHostVerifications: false,
        isTableView: false,

      columns: [
        {
          title: 'Host Verification Id',
		dataIndex: 'hostVerificationId',
          visible: true,
          scopedSlots: { customRender: 'hostVerificationId' },
          sorter: true
          //sorter: (a, b) => a.hostVerificationId - b.hostVerificationId,
          //sorter: (a, b) => a.hostVerificationId.localeCompare(b.hostVerificationId),
        },
        {
          title: 'Verification Type',
		dataIndex: 'verificationType',
          visible: true,
          scopedSlots: { customRender: 'verificationType' },
          sorter: true
          //sorter: (a, b) => a.verificationType - b.verificationType,
          //sorter: (a, b) => a.verificationType.localeCompare(b.verificationType),
        },
        {
          title: 'Status',
		dataIndex: 'status',
          visible: true,
          scopedSlots: { customRender: 'status' },
          sorter: true
          //sorter: (a, b) => a.status - b.status,
          //sorter: (a, b) => a.status.localeCompare(b.status),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} hostVerifications`,
			},

			hostVerifications: [],
			hostVerificationToAdd: {},

			hostVerificationsTable: {
				columns: [...hostVerificationsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'hostVerificationId',           // Column to sort by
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
			this.$root.$emit('searchQueryForHostVerificationsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderHostVerificationsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let hostVerificationsTableData = [];
			for (let i = 0; i < this.hostVerifications.length; i++) {
				hostVerificationsTableData.push({
					id: i,
					hostVerificationId: this.hostVerifications[i].hostVerificationId,
					hostVerificationId: this.hostVerifications[i].hostVerificationId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-host-verifications', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalHostVerifications = false;
	
	      const currentDate = new Date().getTime();
	      this.hostVerificationToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.hostVerificationToAdd);
	      console.log(jsonData);
	      
	      const res = await HostVerificationService.addHostVerification(jsonData);
	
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
	    this.renderHostVerificationsTable();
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

.hostVerification-link {
	color: #11ba81;
}

</style>
