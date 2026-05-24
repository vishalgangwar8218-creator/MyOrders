package com.example.myorders.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myorders.model.Order

class OrderViewModel: ViewModel() {

    private val _orders = MutableLiveData<List<Order>>()
    val orders: LiveData<List<Order>> get() = _orders

    init {
        loadOrders()
    }

    private fun loadOrders() {
        val orderList = listOf(
            Order(
                id = "1",
                vehicleType = "Four Wheeler",
                dateTime = "05 Feb, 4:46 PM",
                orderId = "#ORD12345",
                pickupArea = "741, Gumanwara",
                pickupAddress = "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India",
                status = "CANCELLED",
                price = "₹ 229.0"
            ),
            Order(
                id = "2",
                vehicleType = "Four Wheeler",
                dateTime = "05 Feb, 4:46 PM",
                orderId = "#ORD12346",
                pickupArea = "741, Gumanwara",
                pickupAddress = "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India",
                status = "CANCELLED",
                price = "₹ 229.0"
            ),
            Order(
                id = "3",
                vehicleType = "Four Wheeler",
                dateTime = "05 Feb, 4:46 PM",
                orderId = "#ORD12347",
                pickupArea = "332, Gumanwara",
                pickupAddress = "GC72+GGV, Kamrari, Madhya Pradesh 475661, India",
                status = "CANCELLED",
                price = "₹ 1515.0"
            ),
            Order(
                id = "4",
                vehicleType = "Four Wheeler",
                dateTime = "05 Feb, 4:46 PM",
                orderId = "#ORD12348",
                pickupArea = "332, Gumanwara",
                pickupAddress = "GC72+GGV, Kamrari, Madhya Pradesh 475661, India",
                status = "CANCELLED",
                price = "₹ 1634.0"
            )
        )
        _orders.value = orderList
    }
}