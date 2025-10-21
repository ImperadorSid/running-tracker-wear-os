/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.imperadorsid.runningtracker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.tooling.preview.devices.WearDevices
import com.imperadorsid.runningtracker.R
import com.imperadorsid.runningtracker.presentation.theme.RunningTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)

        setTheme(android.R.style.Theme_DeviceDefault)

        setContent {
            WearApp("Moisés", "Paulo")
        }
    }
}

@Composable
fun WearApp(greetingName: String, personalTrainerName: String) {
    RunningTrackerTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.Center

        ) {
            TimeText()
            Column (
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PersonalTrainerImage()
                Greeting(greetingName = greetingName, personalTrainerName = personalTrainerName)
            }
        }
    }
}

@Composable
fun Greeting(greetingName: String, personalTrainerName: String) {
    Text(
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center,
        color = MaterialTheme.colors.primary,
        text = stringResource(R.string.hello_world, greetingName, personalTrainerName)
    )
}

@Composable
fun PersonalTrainerImage() {
    Image(
        painter = painterResource(R.drawable.paulo_insider),
        contentDescription = "Paulo Insider"
    )
}

@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = false)
@Composable
fun DefaultPreview() {
    WearApp("Preview Android", "Preview Android")
}