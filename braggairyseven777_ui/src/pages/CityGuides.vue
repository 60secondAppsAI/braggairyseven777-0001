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
            <cityGuide-table
            v-if="cityGuides && cityGuides.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:cityGuides="cityGuides"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-city-guides="getAllCityGuides"
             >

            </cityGuide-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import CityGuideTable from "@/components/CityGuideTable";
import CityGuideService from "../services/CityGuideService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    CityGuideTable,
  },
  data() {
    return {
      cityGuides: [],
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
    async getAllCityGuides(sortBy='cityGuideId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await CityGuideService.getAllCityGuides(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.cityGuides.length) {
					this.cityGuides = response.data.cityGuides;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching cityGuides:", error);
        }
        
      } catch (error) {
        console.error("Error fetching cityGuide details:", error);
      }
    },
  },
  mounted() {
    this.getAllCityGuides();
  },
  created() {
    this.$root.$on('searchQueryForCityGuidesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllCityGuides();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllCityGuides('cityGuideId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
