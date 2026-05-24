package com.example.myorders.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.myorders.databinding.ItemOrderBinding
import com.example.myorders.model.Order

class OrderAdapter(private val orderList: List<Order>): RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: OrderViewHolder,
        position: Int
    ) {
        val order = orderList[position]
        holder.binding.apply {
            tvVehicleType.text = order.vehicleType
            tvOrderDetails.text = "${order.dateTime} | Order ID: ${order.orderId}"
            tvPrice.text = order.price
            tvPickupArea.text = order.pickupArea
            tvPickupAddress.text = order.pickupAddress
            tvStatus.text = order.status

            btnBookAgain.setOnClickListener {
                Toast.makeText(root.context,"Rebooking Order: ${order.orderId}", Toast.LENGTH_SHORT).show()
            }
            btnInvoice.setOnClickListener {
                Toast.makeText(root.context,"Downloading Invoice for ${order.orderId}....", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int = orderList.size

    class OrderViewHolder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root)

}