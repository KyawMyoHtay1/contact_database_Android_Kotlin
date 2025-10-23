package uk.ac.greenwich.kyawmyohtay.contactdatabaseapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import uk.ac.greenwich.kyawmyohtay.contactdatabaseapp.database.*

class ContactListActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var contactDao: ContactDao
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactAdapter
    private lateinit var emptyState: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)
        
        // Hide ActionBar title since we have a header card
        supportActionBar?.setDisplayShowTitleEnabled(false)

        recyclerView = findViewById(R.id.recyclerView)
        emptyState = findViewById(R.id.emptyState)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = ContactAdapter(emptyList())
        recyclerView.adapter = adapter

        // Build the database
        db = DatabaseFactory.getDatabase(this)
        contactDao = db.contactDao()

        // Load contacts from database
        lifecycleScope.launch {
            val contacts = contactDao.getAllContacts()
            runOnUiThread {
                adapter.updateContacts(contacts)
                updateEmptyState(contacts.isEmpty())
            }
        }
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        if (isEmpty) {
            emptyState.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyState.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }
}
