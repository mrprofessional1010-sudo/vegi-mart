package com.example.vegiemart.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.vegiemart.VegieMartApplication
import com.example.vegiemart.databinding.FragmentCartBinding
import com.example.vegiemart.ui.adapter.CartAdapter
import com.google.android.material.snackbar.Snackbar

class CartFragment : Fragment() {
    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: CartViewModel
    private lateinit var adapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Manual Injection
        val repository = (requireActivity().application as VegieMartApplication).cartRepository
        val factory = CartViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[CartViewModel::class.java]

        setupRecyclerView()
        observeViewModel()

        binding.btnCheckout.setOnClickListener {
             Snackbar.make(binding.root, "Checkout coming in Phase 5", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun setupRecyclerView() {
        adapter = CartAdapter(
            onPlusClick = { item -> viewModel.updateQuantity(item, item.quantity + 1) },
            onMinusClick = { item -> viewModel.updateQuantity(item, item.quantity - 1) }
        )
        binding.rvCartItems.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.cartItems.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.llEmptyState.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
            binding.rvCartItems.visibility = if (items.isEmpty()) View.GONE else View.VISIBLE
            binding.cvCheckout.visibility = if (items.isEmpty()) View.GONE else View.VISIBLE
        }

        viewModel.subtotal.observe(viewLifecycleOwner) {
            binding.tvSubtotal.text = String.format("₹%.2f", it)
        }

        viewModel.deliveryCharge.observe(viewLifecycleOwner) {
            binding.tvDelivery.text = if (it == 0.0) "Free" else String.format("₹%.2f", it)
        }

        viewModel.totalAmount.observe(viewLifecycleOwner) {
            binding.tvTotalAmount.text = String.format("₹%.2f", it)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
