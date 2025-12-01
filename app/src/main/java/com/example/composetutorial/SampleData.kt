package com.example.composetutorial

data class Message(val author: String, val body: String)

object SampleData {
    val conversationSample = listOf(
        Message(
            "Jan",
            "Test...Test...Test..."
        ),
        Message(
            "Jan",
            "List of Android versions:\n" +
                    "Android KitKat (API 19)\n" +
                    "Android Lollipop (API 21)\n" +
                    "Android Marshmallow (API 23)\n" +
                    "Android Nougat (API 24)\n" +
                    "Android Oreo (API 26)\n" +
                    "Android Pie (API 28)\n" +
                    "Android 10 (API 29)\n" +
                    "Android 11 (API 30)\n" +
                    "Android 12 (API 31)\n"
        ),
        Message(
            "Jan",
            "I think Kotlin is my favorite programming language.\n" +
                    "It's so much fun!"
        ),
        Message(
            "Jan",
            "Searching for alternatives to XML layouts..."
        ),
        Message(
            "Jan",
            "Hey, take a look at Jetpack Compose, it's great!\n" +
                    "It's the Android's modern toolkit for building native UI." +
                    "It simplifies and accelerates UI development on Android." +
                    "Less code, powerful tools, and intuitive Kotlin APIs :)"
        ),
        Message(
            "Jan",
            "It's available from API 21+ :)"
        ),
        Message(
            "Jan",
            "Writing Kotlin for UI seems so natural, Compose where have you been all my life?"
        ),
        Message(
            "Jan",
            "Android Studio next version's name is Arctic Fox"
        ),
        Message(
            "Jan",
            "Android Studio Arctic Fox tooling for Compose is top notch ^_^"
        ),
        Message(
            "Jan",
            "I didn't know you can now run the emulator directly from Android Studio"
        ),
        Message(
            "Jan",
            "Compose Previews are great to check quickly how a composable layout looks like"
        ),
        Message(
            "Jan",
            "Previews are also interactive after enabling the experimental setting"
        ),
        Message(
            "Jan",
            "Have you tried writing build.gradle with KTS?"
        ),
    )
}
