import http from "../http-common"; 

class ExperienceBookingService {
  getAllExperienceBookings(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/experienceBooking/experienceBookings`, searchDTO);
  }
 

  get(experienceBookingId) {
    return this.getRequest(`/experienceBooking/${experienceBookingId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/experienceBooking?field=${matchData}`, null);
  }

  addExperienceBooking(data) {
    return http.post("/experienceBooking/addExperienceBooking", data);
  }

  update(data) {
  	return http.post("/experienceBooking/updateExperienceBooking", data);
  }
  
  uploadImage(data,experienceBookingId) {
  	return http.postForm("/experienceBooking/uploadImage/"+experienceBookingId, data);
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

export default new ExperienceBookingService();
