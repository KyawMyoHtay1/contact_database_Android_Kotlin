package uk.ac.greenwich.kyawmyohtay.contactdatabaseapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import kotlinx.coroutines.launch

class ContactListActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var contactDao: ContactDao
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = ContactAdapter(emptyList())
        recyclerView.adapter = adapter

        // Build the database
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "contact-db"
        ).build()
        contactDao = db.contactDao()

        // Load contacts from database
        lifecycleScope.launch {
            val contacts = contactDao.getAllContacts()
            runOnUiThread {
                adapter.updateContacts(contacts)
            }
        }
    }
}
