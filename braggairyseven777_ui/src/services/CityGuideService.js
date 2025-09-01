import http from "../http-common"; 

class CityGuideService {
  getAllCityGuides(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/cityGuide/cityGuides`, searchDTO);
  }
 

  get(cityGuideId) {
    return this.getRequest(`/cityGuide/${cityGuideId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/cityGuide?field=${matchData}`, null);
  }

  addCityGuide(data) {
    return http.post("/cityGuide/addCityGuide", data);
  }

  update(data) {
  	return http.post("/cityGuide/updateCityGuide", data);
  }
  
  uploadImage(data,cityGuideId) {
  	return http.postForm("/cityGuide/uploadImage/"+cityGuideId, data);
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

export default new CityGuideService();
