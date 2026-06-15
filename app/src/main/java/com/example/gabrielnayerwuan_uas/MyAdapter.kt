package com.example.gabrielnayerwuan_uas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// 🎯 PERUBAHAN 1: Menambahkan parameter 'onItemClick' di dalam kurung constructor
class MyAdapter(
    private val itemList: ArrayList<ItemModel>,
    private val onItemClick: (ItemModel) -> Unit
) : RecyclerView.Adapter<MyAdapter.MyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_row, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = itemList[position]

        holder.tvTitle.text = currentItem.title
        holder.tvDesc.text = currentItem.desc
        holder.imgWisata.setImageResource(currentItem.imageRes) // Mengatur gambar di sebelah kiri

        // 🎯 PERUBAHAN 2: Menangkap aksi klik pada baris item dan mengirim data item ke HomeActivity
        holder.itemView.setOnClickListener {
            onItemClick(currentItem)
        }
    }

    override fun getItemCount(): Int {
        return itemList.size
    }

    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgWisata: ImageView = itemView.findViewById(R.id.rowImage)
        val tvTitle: TextView = itemView.findViewById(R.id.rowTitle)
        val tvDesc: TextView = itemView.findViewById(R.id.rowDesc)
    }
}