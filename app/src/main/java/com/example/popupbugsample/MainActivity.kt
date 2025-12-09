package com.example.popupbugsample

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView
import com.example.popupbugsample.ui.theme.PopUpBugSampleTheme

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PopUpBugSampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        AndroidView(
                            factory = { context ->
                                FragmentContainerView(context).apply {
                                    id = android.view.View.generateViewId()
                                }
                            },
                            update = { view ->
                                val fragment = supportFragmentManager.findFragmentById(view.id)
                                if (fragment == null) {
                                    supportFragmentManager.beginTransaction()
                                        .replace(view.id, TooltipFragment())
                                        .commitNow()
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}