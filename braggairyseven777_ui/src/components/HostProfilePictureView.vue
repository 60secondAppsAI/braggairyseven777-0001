<template> 


    <div>
        <div class="row card-container">
            <div class="col hostProfile-card" v-for="hostProfile in hostProfiles" :key="hostProfile.hostProfileId">
                <div class="hostProfile-info">
                
                         <div class="hostProfile-image">
                            <img :src="require('@/assets/a01.png')" alt="HostProfile image" class="hostProfile-img" />
                        </div>

        		<div class="hostProfile-name"><a :href="'#hostProfile/' +  hostProfile.hostProfileId"  target="_blank" class="hostProfile-link">{{ hostProfile.bio }}</a></div>
		  	        		<div class="hostProfile-detail">{{ hostProfile.ratingsAverage }}</div>
	  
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
        hostProfiles: Array,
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

.hostProfile-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.hostProfile-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.hostProfile-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.hostProfile-info {
    margin-top: 0px;
}

.hostProfile-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.hostProfile-details p {
    margin-top: 0px;
    text-align: left;
}

.hostProfile-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.hostProfile-image {
	height: 200px;

}

.hostProfile-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
