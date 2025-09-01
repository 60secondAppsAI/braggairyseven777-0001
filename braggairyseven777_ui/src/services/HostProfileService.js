import http from "../http-common"; 

class HostProfileService {
  getAllHostProfiles(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/hostProfile/hostProfiles`, searchDTO);
  }
 

  get(hostProfileId) {
    return this.getRequest(`/hostProfile/${hostProfileId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/hostProfile?field=${matchData}`, null);
  }

  addHostProfile(data) {
    return http.post("/hostProfile/addHostProfile", data);
  }

  update(data) {
  	return http.post("/hostProfile/updateHostProfile", data);
  }
  
  uploadImage(data,hostProfileId) {
  	return http.postForm("/hostProfile/uploadImage/"+hostProfileId, data);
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

export default new HostProfileService();
