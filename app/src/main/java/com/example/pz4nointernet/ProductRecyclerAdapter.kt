package com.example.pz4nointernet

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class ProductRecyclerAdapter(
    private val products: MutableList<Product>,
    private val onProductClick: (Product) -> Unit,
    private val onEditClick: (Product) -> Unit,
    private val onDeleteClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductRecyclerAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imageProduct)
        val title: TextView = itemView.findViewById(R.id.textProductTitle)
        val price: TextView = itemView.findViewById(R.id.textProductPrice)
        val edit: TextView = itemView.findViewById(R.id.buttonEdit)
        val delete: TextView = itemView.findViewById(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.image.setImageResource(product.imageResId)
        holder.title.text = product.title
        holder.price.text = "${product.price} ₽"

        holder.itemView.setOnClickListener { onProductClick(product) }
        holder.edit.setOnClickListener { onEditClick(product) }
        holder.delete.setOnClickListener { onDeleteClick(product) }
    }

    override fun getItemCount(): Int = products.size

    fun addProduct(product: Product) {
        products.add(product)
        notifyItemInserted(products.lastIndex)
    }

    fun removeItem(position: Int) {
        if (position in products.indices) {
            products.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    fun updateProduct(updatedProduct: Product) {
        val position = products.indexOfFirst { it.id == updatedProduct.id }
        if (position != -1) {
            products[position] = updatedProduct
            notifyItemChanged(position)
        }
    }
}
