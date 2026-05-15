package com.mdi2.c8_102_socialmedia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UserProfileScreen()
        }
    }
}
@Composable
fun FriendList(
    friends: List<String>,
    onRemoveFriend: (String) -> Unit
){
    Text(
        text = "Friend (${friends.size})",
        modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
    )
    if(friends.isEmpty()){
        Text("No friends added yet.")
    }else{
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) {
            items(friends) {friend -> FriendItem(
                friendName = friend,
                onRemove = {onRemoveFriend(friend)}
            )}
        }
    }
}

@Composable
fun FriendItem(friendName: String, onRemove: () -> Unit){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ){
            Text(
                text = friendName,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = onRemove){
                Text("Remove")
            }// end of button
        }
    }
}

@Composable
fun UserProfileScreen(){
    var user1 by remember  { mutableStateOf(User(
        fullName = "Neo",
        birthday = "1991-04-02",
        age= 26,
        address = "The Matrix",
        username = "The Choosen One",
        isVerified = true,
        likesCount= 100,
    ))}

    val friends = remember { mutableStateListOf("Ana", "Eddy", "Chelsea", "Max", "Karen")}
    // create a new variable ageGroup, and assign it by calling the getAgeGroup function.
//    val ageGroup: String = getAgeGroup(age)
    // challenge 4
    var newUsername by remember {mutableStateOf(value = user1.username) }
    var newAge by remember { mutableStateOf( value = user1.age.toString())}
    var newFriendName by remember { mutableStateOf( value = "")}

    val backgroundColor = when(user1.getAgeGroup(user1.age)){
        "Child" -> Color(0xFFD2D202)
        "Teenager" -> Color(0xFFCCFFCE)
        "Adult" -> Color(0xFFFFF3C0)
        "Senior" -> Color(0xFFFFDCB3)
        else -> Color.White
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor
    ){
        ProfileContent(
            user=user1,
            friends = friends,
            newUsername = newUsername,
            newAge = newAge,
            newFriendName = newFriendName,
            onChangeUsername = { newUsername = it},
            onAgeChange = {newAge = it},
            onFriendNameChange = { newFriendName = it},
            onLike = {
                user1 = user1.copy(likesCount = user1.likesCount + 1)
            },
            onUpdateProfile = {
                val ageInt = newAge.toIntOrNull()
                if (ageInt != null){
                    user1 = user1.updateProfile(newUsername, newAge=ageInt)
                }
            },
            onAddFriend = {
                user1.addFriend(friendList = friends, newFriend=newFriendName)
                newFriendName = ""
                          },
            onRemoveFriend = {
                friendName -> user1.removeFriend(friendList= friends, removeFriendName=friendName)
                             },
            onResetLikes = {
                user1 = user1.copy(likesCount = 0)
            },


        )
    }
}
@Composable
fun UserProfileCard(user: User) {
    Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(all=8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ){
        Column(modifier = Modifier.padding(16.dp)){
            Text(text = "===== user1 profile ===== ")
            Text(text = "User1 Name is ${user.fullName} ")
            Text(text = "User1 Name is ${user.username} ")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "user1 age is ${user.age}")
            Text(text = "user1 Birthday is ${user.birthday} ")
            Text(text = "user1 address is ${user.address}")
            Text(text = "user1 verified is ${user.isVerified}")
            Text(text = "user1 has a total of ${user.likesCount} likes ")
            Text(text = "user1 age group is ${user.getAgeGroup(user.age)}")

        }
    }
}
@Composable
fun ProfileContent(
    user: User,
    friends: List<String>,
    newUsername: String,
    newAge: String,
    newFriendName: String,
    onChangeUsername: (String) -> Unit,
    onAgeChange: (String) -> Unit,
    onFriendNameChange: (String) -> Unit,
    onLike: () -> Unit,
    onUpdateProfile: () -> Unit,
    onAddFriend: () -> Unit,
    onRemoveFriend: (String) -> Unit,
    onResetLikes: () -> Unit,
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(all=16.dp)
    ) {
        UserProfileCard(user)

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = newUsername,
            onValueChange = onChangeUsername,
            label = { Text("Edit Username") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = newAge,
            onValueChange = onAgeChange,
            label = { Text("Edit age") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onUpdateProfile,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Update Profile")
        }

        // CHALLENGE 7
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = newFriendName,
            onValueChange = onFriendNameChange,
            label = { Text("Enter friend's name") },
            modifier = Modifier.fillMaxWidth()
        )

        // CHALLENGE 8
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onAddFriend,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Friend")
        }

        Spacer(modifier = Modifier.height(8.dp))
        FriendList(
            friends = friends,
            onRemoveFriend = onRemoveFriend
        )



        // CHALLENEGE 9
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onResetLikes,
                modifier = Modifier.weight(1f)
            ) {
                Text("Reset Likes")
            }
            Button(
                onClick = onLike,
                modifier = Modifier.weight(1f)
            ) {
                Text("Likes")
            }
        }// end of row
    }
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        horizontalAlignment =  Alignment.CenterHorizontally
//    ){
//        Text(text = "\n\n\n")
//        Text(text = "User Profile", modifier = Modifier.padding(30.dp))
//        Text(text= "Name: $name",modifier = Modifier.padding(5.dp))
//        Text(text= "Age: $age",modifier = Modifier.padding(5.dp))
//        Text(text= "Date of Birth: $birthdate",modifier = Modifier.padding(5.dp))
//        Text(text= "Location: $address",modifier = Modifier.padding(5.dp))
//        Text(text = "Username (Email): $username",
//            modifier = Modifier.padding(all=5.dp)
//        )
//        Text(text= "Total Likes: $likesCount",modifier = Modifier.padding(5.dp))
//        Text(text= "Age Group: $ageGroup",modifier = Modifier.padding(5.dp))
//        Text(text = "Verification Status: ${if (isVerified) "Yes" else "No"}",modifier = Modifier.padding(5.dp))
//        Text(text = "Friends (${friends.size} total): ",modifier = Modifier.padding(5.dp))
//        friends.forEach{
//            Text("● $it", modifier = Modifier.padding(top = 5.dp))
//        }

}



@Preview(showBackground = true)
@Composable
fun UserProfileScreenPreview() {
    C8102SocialMediaTheme {
        UserProfileScreen()
    }
}


