<template> 


    <div>
        <div class="row card-container">
            <div class="col experienceBooking-card" v-for="experienceBooking in experienceBookings" :key="experienceBooking.experienceBookingId">
                <div class="experienceBooking-info">
                
                         <div class="experienceBooking-image">
                            <img :src="require('@/assets/a01.png')" alt="ExperienceBooking image" class="experienceBooking-img" />
                        </div>

        		<div class="experienceBooking-name"><a :href="'#experienceBooking/' +  experienceBooking.experienceBookingId"  target="_blank" class="experienceBooking-link">{{ experienceBooking.bookingDate }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        experienceBookings: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.experienceBooking-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.experienceBooking-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.experienceBooking-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.experienceBooking-info {
    margin-top: 0px;
}

.experienceBooking-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.experienceBooking-details p {
    margin-top: 0px;
    text-align: left;
}

.experienceBooking-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.experienceBooking-image {
	height: 200px;

}

.experienceBooking-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
