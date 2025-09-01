import http from "../http-common"; 

class HostVerificationService {
  getAllHostVerifications(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/hostVerification/hostVerifications`, searchDTO);
  }
 

  get(hostVerificationId) {
    return this.getRequest(`/hostVerification/${hostVerificationId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/hostVerification?field=${matchData}`, null);
  }

  addHostVerification(data) {
    return http.post("/hostVerification/addHostVerification", data);
  }

  update(data) {
  	return http.post("/hostVerification/updateHostVerification", data);
  }
  
  uploadImage(data,hostVerificationId) {
  	return http.postForm("/hostVerification/uploadImage/"+hostVerificationId, data);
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

export default new HostVerificationService();
