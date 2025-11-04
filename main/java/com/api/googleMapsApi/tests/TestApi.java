package com.api.googleMapsApi.tests;

import com.api.googleMapsApi.httpMethods.AddPlaceApi;
import com.api.googleMapsApi.httpMethods.GetPlaceApi;
import com.api.googleMapsApi.httpMethods.UpdatePlaceApi;
import com.api.common.ReusableMethods;
import org.testng.Assert;

public class TestApi {

    public static void main(String []args){

        // Add Place
        String addPlaceResponse = AddPlaceApi.addPlace();
        String placeId = ReusableMethods.rawToJson(addPlaceResponse).getString("place_id");
        System.out.println("Place Id : "+placeId);

        // Update Place
        String newAddress = "70 Summer walk, Florida";
        String updatePlaceResponse = UpdatePlaceApi.updatePlace(placeId, newAddress);
        System.out.println("Message: "+ ReusableMethods.rawToJson(updatePlaceResponse).getString("msg"));

        // Get Place
        String getPlaceResponse = GetPlaceApi.getPlace(placeId);
        System.out.println("Address :"+ ReusableMethods.rawToJson(getPlaceResponse).getString("address"));
        Assert.assertEquals(ReusableMethods.rawToJson(getPlaceResponse).getString("address"), newAddress);
    }
}
