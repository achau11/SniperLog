package com.achau.sniperlog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.achau.sniperlog.model.sampleEntries
import com.achau.sniperlog.ui.journal.JournalScreen
import com.achau.sniperlog.ui.theme.SniperLogTheme

class MainActivity : ComponentActivity() {
   override fun onCreate(savedInstanceState: Bundle?) {
      super.onCreate(savedInstanceState)

      enableEdgeToEdge(
         statusBarStyle = SystemBarStyle.light(
            scrim = android.graphics.Color.TRANSPARENT,
            darkScrim = android.graphics.Color.TRANSPARENT
         ),
         navigationBarStyle = SystemBarStyle.light(
            scrim = android.graphics.Color.TRANSPARENT,
            darkScrim = android.graphics.Color.TRANSPARENT
         ),
      )

      setContent {
         SniperLogTheme {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
               JournalScreen(
                  entries = sampleEntries,
                  modifier = Modifier
                     .fillMaxSize()
                     .padding(innerPadding),
               )
            }
         }
      }
   }
}
