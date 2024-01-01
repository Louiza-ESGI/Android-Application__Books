package com.example.myapplication.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.BookModel
import com.example.myapplication.BookRepository
import com.example.myapplication.R
import com.example.myapplication.HomeActivity
import com.example.myapplication.fragments.ShowBookFragment

class BookAdapter (
    val context : HomeActivity,
    private val bookList: List<BookModel>,
    private val layoutId:Int)
    : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val bookImage: ImageView = view.findViewById(R.id.image_item)
        val bookName: TextView? = view.findViewById(R.id.name_item)
        val bookRating = view.findViewById<TextView>(R.id.rating_item)
        val starIcon = view.findViewById<ImageView>(R.id.star_icon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(layoutId, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return bookList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentBook = bookList[position]
        val repo = BookRepository()

        Glide.with(context).load(Uri.parse(currentBook.imgUrl)).into(holder.bookImage)

        holder.bookName?.text = currentBook.name
        holder.bookRating?.text = currentBook.rating

        holder.starIcon?.let { starIcon ->
            if (currentBook.liked) {
                starIcon.setImageResource(R.drawable.unlike)
            } else {
                starIcon.setImageResource(R.drawable.like)
            }

            starIcon.setOnClickListener {
                currentBook.liked = !currentBook.liked
                repo.updateBook(currentBook)
                notifyItemChanged(position)
            }
        }

        holder.itemView.setOnClickListener{
            ShowBookFragment(this, currentBook).show()
        }
    }
}