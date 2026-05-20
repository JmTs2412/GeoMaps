package com.jmts.geomaps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.jmts.geomaps.ui.navigation.AppNavigation
import com.jmts.geomaps.ui.theme.GeoMapsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GeoMapsTheme{
                AppNavigation()
            }
        }
    }
}