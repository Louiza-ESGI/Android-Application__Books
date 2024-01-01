package com.example.myapplication.fragments

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.myapplication.BookModel
import com.example.myapplication.BookRepository
import com.example.myapplication.BookRepository.Singleton.downloadUri
import com.example.myapplication.HomeActivity
import com.example.myapplication.R
import java.util.UUID


class BookFragment(
    private val context : HomeActivity
) : Fragment() {
    private var file:Uri? = null
    private var uploadedImage:ImageView? = null

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_book, container,false)
        uploadedImage=view?.findViewById(R.id.uploaded_image)

        val pickupImageButton = view?.findViewById<Button>(R.id.add_image_button)
        pickupImageButton?.setOnClickListener{pickupImage()}

        val saveButton = view?.findViewById<Button>(R.id.save_button)
        saveButton?.setOnClickListener{saveBook(view)}

        val returnButton = view.findViewById<Button>(R.id.return_button)
        returnButton.setOnClickListener {
            requireActivity().onBackPressed()
        }

        return view
    }

    private fun saveBook(view: View?) {
        val repo = BookRepository()
        if (file != null) {
            repo.uploadImage(file!!) {
                val bookName = view?.findViewById<EditText>(R.id.title_book)?.text.toString()
                val bookSummary = view?.findViewById<EditText>(R.id.summary)?.text.toString()
                val bookGenre = view?.findViewById<EditText>(R.id.name_show)?.text.toString()
                val bookRating = view?.findViewById<EditText>(R.id.rating)?.text.toString()
                val bookThoughts = view?.findViewById<EditText>(R.id.personnal_thoughts)?.text.toString()
                val downloadImageUrl = downloadUri

                val book = BookModel(
                    UUID.randomUUID().toString(),
                    bookName,
                    bookSummary,
                    bookGenre,
                    bookRating,
                    bookThoughts,
                    downloadImageUrl.toString(),
                )

                repo.insertBook(book)
            }
        }
        else {
            Toast.makeText(context, "Veuillez sélectionner une image", Toast.LENGTH_SHORT).show()
        }
    }

    private fun pickupImage() {
        val intent = Intent()
        intent.type = "image/"
        intent.action = Intent.ACTION_GET_CONTENT
        startActivityForResult(Intent.createChooser(intent, "select picture"), 47)
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if(requestCode == 47 && resultCode== Activity.RESULT_OK) {
            if (data == null || data.data == null) return


            file = data.data
            uploadedImage?.setImageURI(file)

        }
    }
}


