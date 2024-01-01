package com.example.myapplication

import android.net.Uri
import com.example.myapplication.BookRepository.Singleton.bookList
import com.example.myapplication.BookRepository.Singleton.databaseRef
import com.example.myapplication.BookRepository.Singleton.downloadUri
import com.example.myapplication.BookRepository.Singleton.storageReference
import com.google.android.gms.tasks.Continuation
import com.google.android.gms.tasks.Task
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.UploadTask
import java.util.UUID

class BookRepository {

    object Singleton {
        private const val BUCKET_URL: String = "gs://my-application-dd7ba.appspot.com"
        val storageReference = FirebaseStorage.getInstance().getReferenceFromUrl(BUCKET_URL)

        val databaseRef = FirebaseDatabase.getInstance().getReference("books")

        val bookList = arrayListOf<BookModel>()

        var downloadUri : Uri? = null
    }

    fun updateData(callback: () -> Unit ){
        databaseRef.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                bookList.clear()
                for(ds in snapshot.children) {
                    val book = ds.getValue(BookModel::class.java)

                    if (book != null) {
                        bookList.add(book)
                    }
                }
                callback()
            }

            override fun onCancelled(error: DatabaseError) {}

        })
    }

    fun uploadImage(file: Uri, callback: () -> Unit) {
        if (file != null) {
            val fileName = UUID.randomUUID().toString() + ".jpg"
            val ref = storageReference.child(fileName)
            val uploadTask = ref.putFile(file)


            uploadTask.continueWithTask(Continuation<UploadTask.TaskSnapshot, Task<Uri>> { task ->
                if (!task.isSuccessful) {
                    task.exception?.let { throw it }
                }

                return@Continuation ref.downloadUrl
            }).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    downloadUri = task.result
                    callback()
                }
            }
        }
    }

    fun updateBook(book: BookModel) = databaseRef.child(book.id).setValue(book)

    fun insertBook(book: BookModel) = databaseRef.child(book.id).setValue(book)

    fun deleteBook(book: BookModel) = databaseRef.child(book.id).removeValue()

}