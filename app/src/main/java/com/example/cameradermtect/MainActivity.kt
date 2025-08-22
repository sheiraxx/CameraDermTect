package com.example.cameradermtect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.cameradermtect.ui.theme.CameraDermTectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CameraDermTectTheme {
                TakePhotoScreen()
            }
        }
    }
}
