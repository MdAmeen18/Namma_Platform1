package com.example.myapplication.api

import retrofit2.Call
import retrofit2.http.GET

interface RailwayApi {

    @GET("posts/1")
    fun getTrainData(): Call<TrainResponse>
}