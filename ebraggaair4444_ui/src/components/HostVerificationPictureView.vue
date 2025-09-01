<template> 


    <div>
        <div class="row card-container">
            <div class="col hostVerification-card" v-for="hostVerification in hostVerifications" :key="hostVerification.hostVerificationId">
                <div class="hostVerification-info">
                
                         <div class="hostVerification-image">
                            <img :src="require('@/assets/a01.png')" alt="HostVerification image" class="hostVerification-img" />
                        </div>

        		<div class="hostVerification-name"><a :href="'#hostVerification/' +  hostVerification.hostVerificationId"  target="_blank" class="hostVerification-link">{{ hostVerification.verificationType }}</a></div>
		  	        		<div class="hostVerification-detail">{{ hostVerification.status }}</div>
	  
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
        hostVerifications: Array,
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

.hostVerification-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.hostVerification-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.hostVerification-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.hostVerification-info {
    margin-top: 0px;
}

.hostVerification-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.hostVerification-details p {
    margin-top: 0px;
    text-align: left;
}

.hostVerification-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.hostVerification-image {
	height: 200px;

}

.hostVerification-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
