package com.example.vegiemart.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.vegiemart.R
import com.example.vegiemart.VegieMartApplication
import com.example.vegiemart.data.local.SharedPrefsManager
import com.example.vegiemart.data.model.Vegetable
import com.example.vegiemart.databinding.FragmentHomeBinding
import com.example.vegiemart.ui.adapter.VegetableAdapter
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()
    private lateinit var adapter: VegetableAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        val prefs = SharedPrefsManager(requireContext())
        binding.tvWelcome.text = getString(R.string.welcome_user, prefs.getUserName() ?: "Guest")

        adapter = VegetableAdapter { vegetable ->
            addToCart(vegetable)
        }
        binding.rvVegetables.layoutManager = GridLayoutManager(context, 2)
        binding.rvVegetables.adapter = adapter

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadVegetables()
        }
    }

    private fun addToCart(vegetable: Vegetable) {
        // Direct Repository Access for Simplicity (Ideally via HomeViewModel)
        val repository = (requireActivity().application as VegieMartApplication).cartRepository
        
        lifecycleScope.launch {
            repository.addToCart(vegetable)
            Snackbar.make(binding.root, "${vegetable.name} added to cart", Snackbar.LENGTH_SHORT)
                .setAnchorView(requireActivity().findViewById(R.id.bottomNav)) // Avoid overlapping bottom nav
                .show()
        }
    }

    private fun observeViewModel() {
        viewModel.vegetables.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.swipeRefresh.isRefreshing = isLoading
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                Snackbar.make(binding.root, it, Snackbar.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
