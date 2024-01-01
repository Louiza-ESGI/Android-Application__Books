package com.example.myapplication.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.BookRepository.Singleton.bookList
import com.example.myapplication.HomeActivity
import com.example.myapplication.R
import com.example.myapplication.adapter.BookAdapter
import com.example.myapplication.adapter.BookItemDecoration


class HomeFragment(
    private val context : HomeActivity
) : Fragment() {
    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container,false)

        val horizontalRecyclerView = view.findViewById<RecyclerView>(R.id.horizontal_recycler_view)
        horizontalRecyclerView.adapter = BookAdapter(context, bookList.filter{it.liked}, R.layout.item_h_book)

        val verticalRecyclerView = view?.findViewById<RecyclerView>(R.id.vertical_recycler_view)
        verticalRecyclerView?.adapter = BookAdapter(context, bookList, R.layout.item_v_book)
        verticalRecyclerView?.addItemDecoration(BookItemDecoration())

        val addBookButton = view?.findViewById<Button>(R.id.add_book_button)
        addBookButton?.setOnClickListener{addBookButton() }

        return view
    }

    private fun addBookButton() {
        val transaction = requireActivity().supportFragmentManager.beginTransaction()
        transaction.replace(R.id.fragment_container, BookFragment(context))
        transaction.addToBackStack(null)
        transaction.commit()
    }
}