package com.blahaj.mygut

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.blahaj.mygut.ui.AppRoot
import com.blahaj.mygut.ui.theme.MyGutTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyGutTheme {
                AppRoot()
            }
        }
    }
}