package com.sup.sup.presentation.viewmodels

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import android.util.Log
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.sup.sup.models.Message
import com.sup.sup.presentation.chatbox.ChatDesignModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream

class BaseViewModel : ViewModel() {

    fun searchUserByPhoneNumber(phoneNumber: String, callback: (ChatDesignModel?) -> Unit) {
        val currentUser = FirebaseAuth.getInstance().currentUser
        if (currentUser == null) {
            Log.e("BaseViewModel", "User is not authenticated")
            callback(null)
            return
        }
        val databaseReference = FirebaseDatabase.getInstance().getReference("users")
        databaseReference.orderByChild("phoneNumber").equalTo(phoneNumber)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val user = snapshot.children.first().getValue(ChatDesignModel::class.java)
                        callback(user)
                    } else {
                        callback(null)
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Log.e("BaseViewModel", "Error: ${error.message}")
                    callback(null)
                }
            })
    }

    fun getChatForUser(userId: String, callback: (List<ChatDesignModel>) -> Unit) {
        val chatRef = FirebaseDatabase.getInstance().getReference("users/$userId/chats")
        chatRef.orderByChild("userId").equalTo(userId)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val chatList = mutableListOf<ChatDesignModel>()
                    for (childSnapshot in snapshot.children) {
                        val chat = childSnapshot.getValue(ChatDesignModel::class.java)
                        if (chat != null) chatList.add(chat)
                    }
                    callback(chatList)
                }

                override fun onCancelled(error: DatabaseError) {
                    callback(emptyList())
                }
            })
    }

    private val _chatList = MutableStateFlow<List<ChatDesignModel>>(emptyList())
    val chatList = _chatList.asStateFlow()

    init {
        loadChatData()
    }

    private fun loadChatData() {
        val currentUserId = FirebaseAuth.getInstance().currentUser?.uid
        if (currentUserId != null) {
            val chatRef = FirebaseDatabase.getInstance().getReference("chats")
            chatRef.orderByChild("userId").equalTo(currentUserId)
                .addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        val chatList = mutableListOf<ChatDesignModel>()
                        for (childSnapshot in snapshot.children) {
                            val chat = childSnapshot.getValue(ChatDesignModel::class.java)
                            if (chat != null) chatList.add(chat)
                        }
                        _chatList.value = chatList
                    }

                    override fun onCancelled(error: DatabaseError) {}
                })
        }
    }

    fun addChat(newChat: ChatDesignModel) {
        val currentUserId = FirebaseAuth.getInstance().currentUser?.uid
        if (currentUserId != null) {
            val newChatRef = FirebaseDatabase.getInstance().getReference("chats").push()
            val chatWithUserId = newChat.copy(userId = currentUserId)
            newChatRef.setValue(chatWithUserId)
        }
    }

    private val dataBaseRef = FirebaseDatabase.getInstance().reference
    fun sendMessage(senderPhoneNumber: String, receiverPhoneNumber: String, message: String) {
        val messageId = dataBaseRef.push().key ?: return
        val messageObj = Message(senderPhoneNumber, message, System.currentTimeMillis())
        dataBaseRef.child("messages").child(senderPhoneNumber).child(receiverPhoneNumber)
            .child(messageId).setValue(messageObj)
        dataBaseRef.child("messages").child(receiverPhoneNumber).child(senderPhoneNumber)
            .child(messageId).setValue(messageObj)
    }

    fun getMessage(
        senderPhoneNumber: String,
        receiverPhoneNumber: String,
        onNewMessage: (Message) -> Unit
    ) {
        val messageRef =
            dataBaseRef.child("messages").child(senderPhoneNumber).child(receiverPhoneNumber)
        messageRef.addChildEventListener(object : ChildEventListener {
            override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
                val message = snapshot.getValue(Message::class.java)
                if (message != null) onNewMessage(message)
            }

            override fun onChildChanged(p0: DataSnapshot, p1: String?) {}
            override fun onChildRemoved(p0: DataSnapshot) {}
            override fun onChildMoved(p0: DataSnapshot, p1: String?) {}
            override fun onCancelled(p0: DatabaseError) {}
        })
    }

    fun fetchLastMessageOfChat(
        senderPhoneNumber: String,
        receiverPhoneNumber: String,
        onLastMessageFetched: (String, String) -> Unit
    ) {
        val chatRef =
            dataBaseRef.child("messages").child(senderPhoneNumber).child(receiverPhoneNumber)
        chatRef.orderByChild("timestamp").limitToLast(1)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val lastMessage =
                        snapshot.children.firstOrNull()?.child("message")?.value as? String
                    val timeStamp =
                        snapshot.children.firstOrNull()?.child("timestamp")?.value?.toString()
                    onLastMessageFetched(lastMessage ?: "No message", timeStamp ?: "--:--")
                }

                override fun onCancelled(p0: DatabaseError) {
                    onLastMessageFetched("No message", "--:--")
                }
            })
    }

    fun loadChatList(
        currentUserPhoneNumber: String,
        onChatListLoaded: (List<ChatDesignModel>) -> Unit
    ) {
        val chatList = mutableListOf<ChatDesignModel>()
        val chatRef = dataBaseRef.child("chats").child(currentUserPhoneNumber)
        chatRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    snapshot.children.forEach { child ->
                        val phoneNumber = child.key ?: return@forEach
                        val name = child.child("name").value as? String ?: "Unknown"
                        val image = child.child("image").value as? String
                        val profileImageBitmap = image?.let { decodeBase64toBitmap(it) }

                        fetchLastMessageOfChat(
                            currentUserPhoneNumber,
                            phoneNumber
                        ) { lastMessage, time ->
                            chatList.add(
                                ChatDesignModel(
                                    name = name,
                                    image = profileImageBitmap as Int,
                                    message = lastMessage,
                                    time = time
                                )
                            )
                            if (chatList.size == snapshot.childrenCount.toInt()) onChatListLoaded(
                                chatList
                            )
                        }
                    }
                } else {
                    onChatListLoaded(emptyList())
                }
            }

            override fun onCancelled(p0: DatabaseError) {
                onChatListLoaded(chatList)
            }
        })
    }

    private fun decodeBase64toBitmap(base64Image: String): Bitmap? {
        return try {
            val decodedByte = Base64.decode(base64Image, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(decodedByte, 0, decodedByte.size)
        } catch (e: IOException) {
            null
        }
    }

    fun base64toBitmap(base64String: String): Bitmap? {
        return try {
            val decodedByte = Base64.decode(base64String, Base64.DEFAULT)
            val inputStream: InputStream = ByteArrayInputStream(decodedByte)
            BitmapFactory.decodeStream(inputStream)
        } catch (e: IOException) {
            null
        }
    }
}