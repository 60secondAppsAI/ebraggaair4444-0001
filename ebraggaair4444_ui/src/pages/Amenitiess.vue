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
            <amenities-table
            v-if="amenitiess && amenitiess.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:amenitiess="amenitiess"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-amenitiess="getAllAmenitiess"
             >

            </amenities-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import AmenitiesTable from "@/components/AmenitiesTable";
import AmenitiesService from "../services/AmenitiesService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    AmenitiesTable,
  },
  data() {
    return {
      amenitiess: [],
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
    async getAllAmenitiess(sortBy='amenitiesId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await AmenitiesService.getAllAmenitiess(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.amenitiess.length) {
					this.amenitiess = response.data.amenitiess;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching amenitiess:", error);
        }
        
      } catch (error) {
        console.error("Error fetching amenities details:", error);
      }
    },
  },
  mounted() {
    this.getAllAmenitiess();
  },
  created() {
    this.$root.$on('searchQueryForAmenitiessChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllAmenitiess();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllAmenitiess('amenitiesId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
