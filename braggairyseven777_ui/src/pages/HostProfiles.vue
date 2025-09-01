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
            <hostProfile-table
            v-if="hostProfiles && hostProfiles.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:hostProfiles="hostProfiles"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-host-profiles="getAllHostProfiles"
             >

            </hostProfile-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import HostProfileTable from "@/components/HostProfileTable";
import HostProfileService from "../services/HostProfileService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    HostProfileTable,
  },
  data() {
    return {
      hostProfiles: [],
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
    async getAllHostProfiles(sortBy='hostProfileId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await HostProfileService.getAllHostProfiles(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.hostProfiles.length) {
					this.hostProfiles = response.data.hostProfiles;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching hostProfiles:", error);
        }
        
      } catch (error) {
        console.error("Error fetching hostProfile details:", error);
      }
    },
  },
  mounted() {
    this.getAllHostProfiles();
  },
  created() {
    this.$root.$on('searchQueryForHostProfilesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllHostProfiles();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllHostProfiles('hostProfileId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
