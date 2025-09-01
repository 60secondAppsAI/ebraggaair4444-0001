<template> 


    <div>
        <div class="row card-container">
            <div class="col cleaningSchedule-card" v-for="cleaningSchedule in cleaningSchedules" :key="cleaningSchedule.cleaningScheduleId">
                <div class="cleaningSchedule-info">
                
                         <div class="cleaningSchedule-image">
                            <img :src="require('@/assets/a01.png')" alt="CleaningSchedule image" class="cleaningSchedule-img" />
                        </div>

        		<div class="cleaningSchedule-name"><a :href="'#cleaningSchedule/' +  cleaningSchedule.cleaningScheduleId"  target="_blank" class="cleaningSchedule-link">{{ cleaningSchedule.dateScheduled }}</a></div>
		  	  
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
        cleaningSchedules: Array,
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

.cleaningSchedule-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.cleaningSchedule-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.cleaningSchedule-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.cleaningSchedule-info {
    margin-top: 0px;
}

.cleaningSchedule-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.cleaningSchedule-details p {
    margin-top: 0px;
    text-align: left;
}

.cleaningSchedule-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.cleaningSchedule-image {
	height: 200px;

}

.cleaningSchedule-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
