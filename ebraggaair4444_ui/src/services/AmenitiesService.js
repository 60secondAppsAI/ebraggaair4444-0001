import http from "../http-common"; 

class AmenitiesService {
  getAllAmenitiess(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/amenities/amenitiess`, searchDTO);
  }
 

  get(amenitiesId) {
    return this.getRequest(`/amenities/${amenitiesId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/amenities?field=${matchData}`, null);
  }

  addAmenities(data) {
    return http.post("/amenities/addAmenities", data);
  }

  update(data) {
  	return http.post("/amenities/updateAmenities", data);
  }
  
  uploadImage(data,amenitiesId) {
  	return http.postForm("/amenities/uploadImage/"+amenitiesId, data);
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

export default new AmenitiesService();
