<template> 


    <div>
        <div class="row card-container">
            <div class="col bookingCancellation-card" v-for="bookingCancellation in bookingCancellations" :key="bookingCancellation.bookingCancellationId">
                <div class="bookingCancellation-info">
                
                         <div class="bookingCancellation-image">
                            <img :src="require('@/assets/a01.png')" alt="BookingCancellation image" class="bookingCancellation-img" />
                        </div>

        		<div class="bookingCancellation-name"><a :href="'#bookingCancellation/' +  bookingCancellation.bookingCancellationId"  target="_blank" class="bookingCancellation-link">{{ bookingCancellation.cancellationDate }}</a></div>
		  	        		<div class="bookingCancellation-detail">{{ bookingCancellation.cancellationFee }}</div>
	  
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
        bookingCancellations: Array,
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

.bookingCancellation-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.bookingCancellation-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.bookingCancellation-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.bookingCancellation-info {
    margin-top: 0px;
}

.bookingCancellation-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.bookingCancellation-details p {
    margin-top: 0px;
    text-align: left;
}

.bookingCancellation-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.bookingCancellation-image {
	height: 200px;

}

.bookingCancellation-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
