package com.droid.app.skaterTrader.service;

import com.droid.app.skaterTrader.model.NotificationRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface NotificationAPI {
    @POST("sendNotification")
    Call<Object> sendNotification(@Body NotificationRequest request);
}
