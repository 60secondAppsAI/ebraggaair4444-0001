import http from "../http-common"; 

class BookingCancellationService {
  getAllBookingCancellations(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/bookingCancellation/bookingCancellations`, searchDTO);
  }
 

  get(bookingCancellationId) {
    return this.getRequest(`/bookingCancellation/${bookingCancellationId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/bookingCancellation?field=${matchData}`, null);
  }

  addBookingCancellation(data) {
    return http.post("/bookingCancellation/addBookingCancellation", data);
  }

  update(data) {
  	return http.post("/bookingCancellation/updateBookingCancellation", data);
  }
  
  uploadImage(data,bookingCancellationId) {
  	return http.postForm("/bookingCancellation/uploadImage/"+bookingCancellationId, data);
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

export default new BookingCancellationService();
