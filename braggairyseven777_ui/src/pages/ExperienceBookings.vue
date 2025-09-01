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
            <experienceBooking-table
            v-if="experienceBookings && experienceBookings.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:experienceBookings="experienceBookings"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-experience-bookings="getAllExperienceBookings"
             >

            </experienceBooking-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ExperienceBookingTable from "@/components/ExperienceBookingTable";
import ExperienceBookingService from "../services/ExperienceBookingService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ExperienceBookingTable,
  },
  data() {
    return {
      experienceBookings: [],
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
    async getAllExperienceBookings(sortBy='experienceBookingId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ExperienceBookingService.getAllExperienceBookings(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.experienceBookings.length) {
					this.experienceBookings = response.data.experienceBookings;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching experienceBookings:", error);
        }
        
      } catch (error) {
        console.error("Error fetching experienceBooking details:", error);
      }
    },
  },
  mounted() {
    this.getAllExperienceBookings();
  },
  created() {
    this.$root.$on('searchQueryForExperienceBookingsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllExperienceBookings();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllExperienceBookings('experienceBookingId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
