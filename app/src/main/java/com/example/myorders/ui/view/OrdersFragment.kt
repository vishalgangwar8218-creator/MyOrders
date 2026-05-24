package com.example.myorders.ui.view

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myorders.R
import com.example.myorders.databinding.FragmentOrdersBinding
import com.example.myorders.ui.adapter.OrderAdapter
import com.example.myorders.ui.viewmodel.OrderViewModel

class OrdersFragment : Fragment() {

    private var _binding: FragmentOrdersBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: OrderViewModel
    private lateinit var orderAdapter: OrderAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentOrdersBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[OrderViewModel::class.java]

        binding.rvOrder.layoutManager = LinearLayoutManager(requireContext())

        viewModel.orders.observe(viewLifecycleOwner) {orderList ->
            orderAdapter = OrderAdapter(orderList)
            binding.rvOrder.adapter = orderAdapter
        }
        setupTabsLogic()
    }
    private fun setupTabsLogic(){
        val allTabs = listOf(
            binding.tabAllOrders,
            binding.tabCompleted,
            binding.tabCancelled,
            binding.tabBookedAgain
        )

        fun selectTab(selectedTab: TextView){
            for (tab in allTabs){
                if (tab == selectedTab){
                    tab.setBackgroundResource(R.drawable.bg_active_tab_yellow)
                    tab.setTextColor(Color.parseColor("#000000"))
                    tab.setTypeface(null, Typeface.BOLD)
                }else{
                    tab.setBackgroundResource(R.drawable.bg_tab_transparent)
                    tab.setTextColor(Color.parseColor("#555555"))
                    tab.setTypeface(null, Typeface.NORMAL)
                }
            }
        }

        binding.tabAllOrders.setOnClickListener { selectTab(binding.tabAllOrders) }
        binding.tabCompleted.setOnClickListener { selectTab(binding.tabCompleted) }
        binding.tabCancelled.setOnClickListener { selectTab(binding.tabCancelled) }
        binding.tabBookedAgain.setOnClickListener { selectTab(binding.tabBookedAgain) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}