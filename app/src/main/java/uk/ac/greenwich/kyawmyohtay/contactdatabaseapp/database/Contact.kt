package uk.ac.greenwich.kyawmyohtay.contactdatabaseapp.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val dob: String,
    val email: String,
    val avatarResId: Int? = null
)
