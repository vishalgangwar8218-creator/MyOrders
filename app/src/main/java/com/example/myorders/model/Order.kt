package com.example.myorders.model

data class Order(
    val id: String,
    val vehicleType: String,
    val dateTime: String,
    val orderId: String,
    val pickupArea: String,
    val pickupAddress: String,
    val status: String,
    val price: String
)
