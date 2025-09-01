import http from "../http-common"; 

class CleaningScheduleService {
  getAllCleaningSchedules(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/cleaningSchedule/cleaningSchedules`, searchDTO);
  }
 

  get(cleaningScheduleId) {
    return this.getRequest(`/cleaningSchedule/${cleaningScheduleId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/cleaningSchedule?field=${matchData}`, null);
  }

  addCleaningSchedule(data) {
    return http.post("/cleaningSchedule/addCleaningSchedule", data);
  }

  update(data) {
  	return http.post("/cleaningSchedule/updateCleaningSchedule", data);
  }
  
  uploadImage(data,cleaningScheduleId) {
  	return http.postForm("/cleaningSchedule/uploadImage/"+cleaningScheduleId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new CleaningScheduleService();
