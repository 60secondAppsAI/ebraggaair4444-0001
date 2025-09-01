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
            <cleaningSchedule-table
            v-if="cleaningSchedules && cleaningSchedules.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:cleaningSchedules="cleaningSchedules"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-cleaning-schedules="getAllCleaningSchedules"
             >

            </cleaningSchedule-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import CleaningScheduleTable from "@/components/CleaningScheduleTable";
import CleaningScheduleService from "../services/CleaningScheduleService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    CleaningScheduleTable,
  },
  data() {
    return {
      cleaningSchedules: [],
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
    async getAllCleaningSchedules(sortBy='cleaningScheduleId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await CleaningScheduleService.getAllCleaningSchedules(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.cleaningSchedules.length) {
					this.cleaningSchedules = response.data.cleaningSchedules;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching cleaningSchedules:", error);
        }
        
      } catch (error) {
        console.error("Error fetching cleaningSchedule details:", error);
      }
    },
  },
  mounted() {
    this.getAllCleaningSchedules();
  },
  created() {
    this.$root.$on('searchQueryForCleaningSchedulesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllCleaningSchedules();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllCleaningSchedules('cleaningScheduleId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
