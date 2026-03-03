package com.example.userprofileregistration.ViewModel

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.userprofileregistration.Model.Data
import com.example.userprofileregistration.databinding.ItemListBinding

class UserAdapter(
    private val list: List<Data>,
    private val onEdit: (Data) -> Unit,
    private val onDelete: (Data) -> Unit,
    private val onItem: (Data) -> Unit,
    ) : RecyclerView.Adapter<UserAdapter.viewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): viewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return viewHolder(binding)    }

    override fun onBindViewHolder(
        holder: viewHolder,
        position: Int
    ) {
        val data = list[position]
        holder.binding.tvEmployeeName.text = data.name
        holder.binding.Email.text = data.email
        holder.binding.age.text = data.age.toString()

        holder.binding.ivEdit.setOnClickListener {
            onEdit(data)
        }
        holder.binding.ivDelete.setOnClickListener {
            onDelete(data)
        }
        holder.binding.root.setOnClickListener {
            onItem(data)
        }


    }

    override fun getItemCount(): Int {
        return list.size

    }

    inner class viewHolder(val binding: ItemListBinding) : RecyclerView.ViewHolder(binding.root)


}


