<template> 


    <div>
        <div class="row card-container">
            <div class="col amenities-card" v-for="amenities in amenitiess" :key="amenities.amenitiesId">
                <div class="amenities-info">
                
                         <div class="amenities-image">
                            <img :src="require('@/assets/a01.png')" alt="Amenities image" class="amenities-img" />
                        </div>

        		<div class="amenities-name"><a :href="'#amenities/' +  amenities.amenitiesId"  target="_blank" class="amenities-link">{{ amenities.name }}</a></div>
		  	  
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
        amenitiess: Array,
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

.amenities-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.amenities-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.amenities-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.amenities-info {
    margin-top: 0px;
}

.amenities-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.amenities-details p {
    margin-top: 0px;
    text-align: left;
}

.amenities-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.amenities-image {
	height: 200px;

}

.amenities-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
