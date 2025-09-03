package com.example.bergertankkotlin.kotlin
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.burgertankkotlin.Bottom_menu_items
import com.example.burgertankkotlin.databinding.BottomWidjetsItemsBinding

class BottomAdapter(
    private val bottomMenuItems: MutableList<Bottom_menu_items>
) : RecyclerView.Adapter<BottomAdapter.BottomViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BottomViewHolder {
        val binding = BottomWidjetsItemsBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return BottomViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BottomViewHolder, position: Int) {
        holder.bind(bottomMenuItems[position])
    }

    override fun getItemCount() = bottomMenuItems.size

    fun moveToFirst(position: Int) {
        if (position > 0 && position < bottomMenuItems.size) {
            val item = bottomMenuItems.removeAt(position)
            bottomMenuItems.add(0, item)
            notifyItemMoved(position, 0)
        }
    }

    inner class BottomViewHolder(
        private val binding: BottomWidjetsItemsBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Bottom_menu_items) {
            binding.resFoodImage.setImageResource(item.foodImage)
            binding.foodPrice.text = item.foodPrice
            binding.foodMass.text = item.foodMass
            binding.foodNazvanie.text = item.foodNazvanie
            binding.foodSelector.text = "✚"

            binding.root.setOnClickListener {
                val pos = layoutPosition
                if (pos != RecyclerView.NO_POSITION) {
                    if (binding.foodSelector.text.toString() == "✚") {
                        binding.foodSelector.text = "✔"
                        if (pos != 0) moveToFirst(pos)
                    } else {
                        binding.foodSelector.text = "✚"
                    }
                }
            }
        }
    }
}
