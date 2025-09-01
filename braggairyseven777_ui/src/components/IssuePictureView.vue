<template> 


    <div>
        <div class="row card-container">
            <div class="col issue-card" v-for="issue in issues" :key="issue.issueId">
                <div class="issue-info">
                
                         <div class="issue-image">
                            <img :src="require('@/assets/a01.png')" alt="Issue image" class="issue-img" />
                        </div>

        		<div class="issue-name"><a :href="'#issue/' +  issue.issueId"  target="_blank" class="issue-link">{{ issue.resolution }}</a></div>
		  	  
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
        issues: Array,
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

.issue-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.issue-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.issue-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.issue-info {
    margin-top: 0px;
}

.issue-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.issue-details p {
    margin-top: 0px;
    text-align: left;
}

.issue-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.issue-image {
	height: 200px;

}

.issue-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
