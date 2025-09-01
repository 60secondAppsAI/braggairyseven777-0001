<template> 


    <div>
        <div class="row card-container">
            <div class="col cityGuide-card" v-for="cityGuide in cityGuides" :key="cityGuide.cityGuideId">
                <div class="cityGuide-info">
                
                         <div class="cityGuide-image">
                            <img :src="require('@/assets/a01.png')" alt="CityGuide image" class="cityGuide-img" />
                        </div>

        		<div class="cityGuide-name"><a :href="'#cityGuide/' +  cityGuide.cityGuideId"  target="_blank" class="cityGuide-link">{{ cityGuide.cityName }}</a></div>
		  	        		<div class="cityGuide-detail">{{ cityGuide.contents }}</div>
	  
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
        cityGuides: Array,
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

.cityGuide-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.cityGuide-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.cityGuide-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.cityGuide-info {
    margin-top: 0px;
}

.cityGuide-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.cityGuide-details p {
    margin-top: 0px;
    text-align: left;
}

.cityGuide-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.cityGuide-image {
	height: 200px;

}

.cityGuide-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
