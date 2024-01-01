package com.example.myapplication.fragments

import android.app.Dialog
import android.net.Uri
import android.os.Bundle
import android.view.Window
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.example.myapplication.BookModel
import com.example.myapplication.BookRepository
import com.example.myapplication.R
import com.example.myapplication.adapter.BookAdapter

class ShowBookFragment(
    private val adapter : BookAdapter,
    private val currentBook : BookModel
) : Dialog(adapter.context) {

    override fun onCreate(
        savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        requestWindowFeature(Window.FEATURE_NO_TITLE)
        setContentView(R.layout.fragment_show_book)
        setupComponents()
        setupDeleteButton()
    }

    private fun setupDeleteButton() {
        findViewById<Button>(R.id.delete_button).setOnClickListener{
            val repo = BookRepository()
            repo.deleteBook((currentBook))
            dismiss()
        }
    }

    private fun setupComponents() {
        val bookImage = findViewById<ImageView>(R.id.image_show)
        Glide.with(adapter.context).load(Uri.parse(currentBook.imgUrl)).into(bookImage)
        findViewById<TextView>(R.id.name_show).text = currentBook.name
        findViewById<TextView>(R.id.summary_show).text = currentBook.summary
        findViewById<TextView>(R.id.genre_show).text = currentBook.genre
        findViewById<TextView>(R.id.rating_show).text = currentBook.rating
        findViewById<TextView>(R.id.thoughts_show).text = currentBook.thoughts



    }
}