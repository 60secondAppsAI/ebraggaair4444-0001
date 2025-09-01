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
            <hostVerification-table
            v-if="hostVerifications && hostVerifications.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:hostVerifications="hostVerifications"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-host-verifications="getAllHostVerifications"
             >

            </hostVerification-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import HostVerificationTable from "@/components/HostVerificationTable";
import HostVerificationService from "../services/HostVerificationService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    HostVerificationTable,
  },
  data() {
    return {
      hostVerifications: [],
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
    async getAllHostVerifications(sortBy='hostVerificationId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await HostVerificationService.getAllHostVerifications(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.hostVerifications.length) {
					this.hostVerifications = response.data.hostVerifications;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching hostVerifications:", error);
        }
        
      } catch (error) {
        console.error("Error fetching hostVerification details:", error);
      }
    },
  },
  mounted() {
    this.getAllHostVerifications();
  },
  created() {
    this.$root.$on('searchQueryForHostVerificationsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllHostVerifications();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllHostVerifications('hostVerificationId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
