<template> 


    <div>
        <div class="row card-container">
            <div class="col policy-card" v-for="policy in policys" :key="policy.policyId">
                <div class="policy-info">
                
                         <div class="policy-image">
                            <img :src="require('@/assets/a01.png')" alt="Policy image" class="policy-img" />
                        </div>

        		<div class="policy-name"><a :href="'#policy/' +  policy.policyId"  target="_blank" class="policy-link">{{ policy.cancellationPolicy }}</a></div>
		  	  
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
        policys: Array,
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

.policy-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.policy-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.policy-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.policy-info {
    margin-top: 0px;
}

.policy-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.policy-details p {
    margin-top: 0px;
    text-align: left;
}

.policy-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.policy-image {
	height: 200px;

}

.policy-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
