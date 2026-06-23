package com.example.userprofile.exception

class DuplicateUserNameException(userName: String) :
    RuntimeException("User with userName '$userName' already exists")

class UserProfileNotFoundException(id: Long) :
    RuntimeException("UserProfile with id $id not found")

class UserProfileNotFoundByNameException(userName: String) :
    RuntimeException("UserProfile with userName '$userName' not found")
