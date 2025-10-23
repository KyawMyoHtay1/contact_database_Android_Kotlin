# Database Package

This package contains all database-related components for the ContactDatabaseApp using Room persistence library.

## Structure

### Core Files

- **Contact.kt** - Entity class representing a contact in the database
- **ContactDao.kt** - Data Access Object with database operations
- **AppDatabase.kt** - Room database configuration and setup
- **ContactRepository.kt** - Repository pattern for data management
- **DatabaseFactory.kt** - Factory class for database instance management
- **Converters.kt** - Type converters for complex data types

## Usage

### Getting Database Instance

```kotlin
val database = DatabaseFactory.getDatabase(context)
val contactDao = database.contactDao()
```

### Using Repository Pattern

```kotlin
val repository = DatabaseFactory.getContactRepository(context)
val contacts = repository.getAllContacts()
```

### Direct DAO Usage

```kotlin
val contactDao = database.contactDao()
val contacts = contactDao.getAllContacts()
```

## Features

- **CRUD Operations**: Create, Read, Update, Delete contacts
- **Search Functionality**: Search contacts by name or email
- **Flow Support**: Reactive data updates with Kotlin Flow
- **Migration Support**: Database schema migration capabilities
- **Type Converters**: Support for complex data types
- **Repository Pattern**: Clean separation of data access logic

## Database Schema

### Contacts Table

- `id` (Primary Key, Auto-generated)
- `name` (String)
- `dob` (String) - Date of Birth
- `email` (String)
- `avatarResId` (Int, Nullable) - Avatar resource ID
