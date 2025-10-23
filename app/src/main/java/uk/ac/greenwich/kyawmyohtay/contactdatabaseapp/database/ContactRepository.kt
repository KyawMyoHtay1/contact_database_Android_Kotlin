package uk.ac.greenwich.kyawmyohtay.contactdatabaseapp.database

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ContactRepository(private val contactDao: ContactDao) {
    
    fun getAllContacts(): Flow<List<Contact>> = contactDao.getAllContactsFlow()
    
    suspend fun insertContact(contact: Contact): Long = contactDao.insert(contact)
    
    suspend fun updateContact(contact: Contact) = contactDao.update(contact)
    
    suspend fun deleteContact(contact: Contact) = contactDao.delete(contact)
    
    suspend fun getContactById(id: Int): Contact? = contactDao.getContactById(id)
    
    suspend fun searchContacts(query: String): List<Contact> = contactDao.searchContacts("%$query%")
    
    suspend fun getContactCount(): Int = contactDao.getContactCount()
    
    suspend fun deleteAllContacts() = contactDao.deleteAllContacts()
}
