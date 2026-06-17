package com.securitylab.webviewdemo

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.webkit.ConsoleMessage
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.securitylab.webviewdemo.ui.theme.AndroidWebViewSecurityLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AndroidWebViewSecurityLabTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WebViewSecurityLabScreen()
                }
            }
        }
    }
}

@Composable
fun WebViewSecurityLabScreen() {
    var currentUrl by remember {
        mutableStateOf("file:///android_asset/trusted-page.html")
    }

    var secureMode by remember {
        mutableStateOf(false)
    }

    var scenarioTitle by remember {
        mutableStateOf("Trusted content baseline")
    }

    var scenarioDescription by remember {
        mutableStateOf("Loads a trusted local HTML page from the Android assets folder.")
    }

    var scenarioResult by remember {
        mutableStateOf("Security result: trusted local content loads normally inside the WebView.")
    }

    val modeText = if (secureMode) {
        "Safer WebView configuration"
    } else {
        "Insecure WebView demo configuration"
    }

    val settingsText = if (secureMode) {
        "JavaScript: Disabled • File access: Enabled for local assets • Debugging: Disabled"
    } else {
        "JavaScript: Enabled • File access: Enabled • Debugging: Enabled"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Android WebView Security Lab",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "A Kotlin demo showing how WebView settings affect client-side script execution.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = scenarioTitle,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = scenarioDescription,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Mode: $modeText",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = settingsText,
                    style = MaterialTheme.typography.bodySmall
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = scenarioResult,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    secureMode = false
                    currentUrl = "file:///android_asset/trusted-page.html"
                    scenarioTitle = "Trusted content baseline"
                    scenarioDescription = "Loads a trusted local HTML page from the Android assets folder."
                    scenarioResult = "Security result: trusted local content loads normally inside the WebView."
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Trusted")
            }

            Button(
                onClick = {
                    secureMode = false
                    currentUrl = "file:///android_asset/vulnerable-page.html?q=markDemoExecuted%28%29"
                    scenarioTitle = "Insecure WebView demo"
                    scenarioDescription = "Loads the vulnerable page with JavaScript enabled so query input can execute."
                    scenarioResult = "Security result: query input executes as script because JavaScript is enabled."
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Vulnerable")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = {
                    secureMode = false
                    currentUrl = "file:///android_asset/receiver-demo.html"
                    scenarioTitle = "Sanitized receiver demo"
                    scenarioDescription = "Shows the receiver concept without collecting, transmitting, or storing sensitive data."
                    scenarioResult = "Security result: this sanitized page does not collect, transmit, or store sensitive data."
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Receiver")
            }

            OutlinedButton(
                onClick = {
                    secureMode = true
                    currentUrl = "file:///android_asset/vulnerable-page.html?q=markDemoExecuted%28%29&mode=safer"
                    scenarioTitle = "Safer WebView comparison"
                    scenarioDescription = "Loads the same vulnerable page with JavaScript disabled to show the input no longer executes."
                    scenarioResult = "Security result: the same query input does not execute because JavaScript is disabled."
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Safer Mode")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                Text(
                    text = "Live WebView output",
                    style = MaterialTheme.typography.titleSmall
                )

                Spacer(modifier = Modifier.height(8.dp))

                WebViewDemo(
                    url = currentUrl,
                    secureMode = secureMode,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewDemo(
    url: String,
    secureMode: Boolean,
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                webViewClient = WebViewClient()

                webChromeClient = object : WebChromeClient() {
                    override fun onConsoleMessage(consoleMessage: ConsoleMessage?): Boolean {
                        Log.d("WebViewSecurityLab", "Console: ${consoleMessage?.message()}")
                        return true
                    }
                }
            }
        },
        update = { webView ->
            if (secureMode) {
                // JavaScript is disabled so query input cannot execute as script.
                webView.settings.javaScriptEnabled = false

                // Kept enabled so the demo can load bundled local asset files.
                webView.settings.allowFileAccess = true

                webView.settings.allowContentAccess = false
                WebView.setWebContentsDebuggingEnabled(false)
            } else {
                // Intentionally permissive settings for a controlled security lab.
                webView.settings.javaScriptEnabled = true
                webView.settings.allowFileAccess = true
                webView.settings.allowContentAccess = true
                WebView.setWebContentsDebuggingEnabled(true)
            }

            if (webView.url != url) {
                webView.loadUrl(url)
            }
        }
    )
}