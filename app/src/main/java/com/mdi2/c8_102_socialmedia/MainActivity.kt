package com.mdi2.c8_102_socialmedia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.pm.ShortcutInfoCompat
import com.mdi2.c8_102_socialmedia.ui.theme.C8102SocialMediaTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import kotlin.String

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UserProfileScreen()
        }
    }
}


fun GetAgeGroup(age: Int): String{
    return when{
        age < 13 -> "Child"
        age in 13..17 -> "Teenager"
        age in 18.. 59 -> "Adult"
        else -> "Senior"
    }
}

fun AddFriend(friendList: MutableList<String>, newFriendName: String) {
    // could use a set
    if(!friendList.contains(newFriendName)){
        friendList.add(newFriendName)
    }
}

// CHALLENGE 4
fun RemoveFriend(friendList: MutableList<String>, removeFriendName: String?){
    if(removeFriendName != null)
        friendList.remove(removeFriendName)
    // same as: removeFriendName?.let { name ->
    //        friendList.remove(name)
    //    }
}

@Composable
fun UserProfileScreen(){
    var name by remember { mutableStateOf( value = "Tom")}
    var age by remember { mutableStateOf( value = 36)}
    val birthdate : String = "1990-04-02"
    var address by remember { mutableStateOf(value = "San Diego, CA") }
    var username by remember { mutableStateOf(value = "tomn@sdgku.edu") }
    val isVerified: Boolean = true
    var like by remember { mutableIntStateOf(value = 0) }
    val friends = remember { mutableStateListOf("Ana", "Eddy", "Chelsea", "Max", "Karen")}
    // create a new variable ageGroup, and assign it by calling the getAgeGroup function.
    val ageGroup: String = GetAgeGroup(age)

    Surface{
        ProfileContent(
            name,
            age,
            birthdate,
            address,
            username,
            isVerified,
            likesCount=like,
            // Challenge 4 Session 2
            onLike = { like++ },
            onChangeUsername = { username = "@newUserName"},
            ageGroup,
            friends = friends,
            onAddFriend = { AddFriend( friendList = friends, newFriendName="Sophia")},
            onRemoveFriend = {RemoveFriend(friendList= friends, removeFriendName="Sophia")}
        )
    }
}

@Composable
fun ProfileContent(
    name:String,
    age: Int,
    birthdate: String,
    address: String,
    username: String,
    isVerified: Boolean,
    likesCount: Int,
    onLike: () -> Unit,
    onChangeUsername: () -> Unit,
    ageGroup: String,
    friends: List<String>,
    onAddFriend: () -> Unit,
    onRemoveFriend: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment =  Alignment.CenterHorizontally
    ){
        Text(text = "\n\n\n")
        Text(text = "User Profile", modifier = Modifier.padding(30.dp))
        Text(text= "Name: $name",modifier = Modifier.padding(5.dp))
        Text(text= "Age: $age",modifier = Modifier.padding(5.dp))
        Text(text= "Date of Birth: $birthdate",modifier = Modifier.padding(5.dp))
        Text(text= "Location: $address",modifier = Modifier.padding(5.dp))
        Text(text = "Username (Email): $username",
            modifier = Modifier.padding(all=5.dp)
        )
        Text(text= "Total Likes: $likesCount",modifier = Modifier.padding(5.dp))
        Text(text= "Age Group: $ageGroup",modifier = Modifier.padding(5.dp))
        Text(text = "Verification Status: ${if (isVerified) "Yes" else "No"}",modifier = Modifier.padding(5.dp))
        Text(text = "Friends (${friends.size} total): ",modifier = Modifier.padding(5.dp))
        friends.forEach{
            Text("● $it", modifier = Modifier.padding(top = 5.dp))
        }
        Row(){
            Button(onChangeUsername){
                Text("Change Username",
                    modifier = Modifier.padding(all=2.dp))
            }

            // CHALLENGE 1 SESSION 2
            Button(onLike){
                Text("Like: $likesCount",
                    modifier = Modifier.padding(all=2.dp))
            }
        } // end or row
        Row(){
            Button(onAddFriend){
                Text("Add Friend",
                    modifier = Modifier.padding(all=2.dp))
            }

            // CHALLENGE 1 SESSION 2
            Button(onClick = onRemoveFriend){
                Text("Remove Friend",
                    modifier = Modifier.padding(all=2.dp))
            }
        } // end of row
    }

}

@Preview(showBackground = true)
@Composable
fun UserProfileScreenPreview() {
    C8102SocialMediaTheme {
        UserProfileScreen()
    }
}

