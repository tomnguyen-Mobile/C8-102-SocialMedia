package com.mdi2.c8_102_socialmedia

import androidx.compose.runtime.snapshots.SnapshotStateList

data class User(
    var fullName: String,
    var birthday: String,
    var age: Int,
    var address: String,
    var username: String,
    var isVerified: Boolean,
    var likesCount: Int,
){
    // challenge 1
    fun getAgeGroup(age: Int): String{
        return when{
            age < 13 -> "Child"
            age in 13..17 -> "Teenager"
            age in 18.. 59 -> "Adult"
            else -> "Senior"
        }
    }

    // challenge 2
    // CHALLENGE 4
    fun removeFriend(friendList: MutableList<String>, removeFriendName: String?){
        if(removeFriendName != null)
            friendList.remove(removeFriendName)
        // same as: removeFriendName?.let { name ->
        //        friendList.remove(name)
        //    }
    }

    fun addFriend(friendList: SnapshotStateList<String>, newFriend: String) {
        // could use a set
        if (newFriend.isNotBlank() && !friendList.contains(newFriend)){
            friendList.add(newFriend)
        }
//        if(!friendList.contains(newFriendName)){
//            friendList.add(newFriendName)
//        }
    }

    fun updateProfile(newUsername: String, newAge: Int): User {
        return copy(
            username = newUsername,
            age = newAge
        )
    }

}
