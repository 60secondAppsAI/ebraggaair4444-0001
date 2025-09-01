<template> 


    <div>
        <div class="row card-container">
            <div class="col identityVerification-card" v-for="identityVerification in identityVerifications" :key="identityVerification.identityVerificationId">
                <div class="identityVerification-info">
                
                         <div class="identityVerification-image">
                            <img :src="require('@/assets/a01.png')" alt="IdentityVerification image" class="identityVerification-img" />
                        </div>

        		<div class="identityVerification-name"><a :href="'#identityVerification/' +  identityVerification.identityVerificationId"  target="_blank" class="identityVerification-link">{{ identityVerification.documentType }}</a></div>
		  	        		<div class="identityVerification-detail">{{ identityVerification.documentNumber }}</div>
	  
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
        identityVerifications: Array,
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

.identityVerification-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.identityVerification-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.identityVerification-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.identityVerification-info {
    margin-top: 0px;
}

.identityVerification-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.identityVerification-details p {
    margin-top: 0px;
    text-align: left;
}

.identityVerification-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.identityVerification-image {
	height: 200px;

}

.identityVerification-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
