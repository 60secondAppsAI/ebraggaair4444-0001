<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <bookingCancellation-table
            v-if="bookingCancellations && bookingCancellations.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:bookingCancellations="bookingCancellations"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-booking-cancellations="getAllBookingCancellations"
             >

            </bookingCancellation-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import BookingCancellationTable from "@/components/BookingCancellationTable";
import BookingCancellationService from "../services/BookingCancellationService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    BookingCancellationTable,
  },
  data() {
    return {
      bookingCancellations: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllBookingCancellations(sortBy='bookingCancellationId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await BookingCancellationService.getAllBookingCancellations(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.bookingCancellations.length) {
					this.bookingCancellations = response.data.bookingCancellations;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching bookingCancellations:", error);
        }
        
      } catch (error) {
        console.error("Error fetching bookingCancellation details:", error);
      }
    },
  },
  mounted() {
    this.getAllBookingCancellations();
  },
  created() {
    this.$root.$on('searchQueryForBookingCancellationsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllBookingCancellations();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllBookingCancellations('bookingCancellationId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
