package com.example.vegiemart.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.vegiemart.data.model.Vegetable
import com.example.vegiemart.databinding.ItemVegetableBinding

class VegetableAdapter(private val onAddClick: (Vegetable) -> Unit) :
    ListAdapter<Vegetable, VegetableAdapter.VegetableViewHolder>(VegetableDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VegetableViewHolder {
        val binding = ItemVegetableBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VegetableViewHolder(binding)
    }

    override fun onBindViewHolder(holder: holder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class VegetableViewHolder(private val binding: ItemVegetableBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(vegetable: Vegetable) {
            binding.tvName.text = vegetable.name
            binding.tvPrice.text = "₹${vegetable.price} / ${vegetable.unit}"
            // Load image placeholder for now. In real app use Coil:
            // binding.ivVegetable.load(vegetable.imageUrl)
            
            binding.btnAdd.setOnClickListener {
                onAddClick(vegetable)
            }
        }
    }

    class VegetableDiffCallback : DiffUtil.ItemCallback<Vegetable>() {
        override fun areItemsTheSame(oldItem: Vegetable, newItem: Vegetable): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Vegetable, newItem: Vegetable): Boolean {
            return oldItem == newItem
        }
    }
}
