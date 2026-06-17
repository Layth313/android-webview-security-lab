# Android WebView Security Lab

A Kotlin Android security lab demonstrating how WebView configuration affects client-side script execution.

This project compares an intentionally permissive WebView configuration with a safer WebView configuration. It loads local HTML test pages from the Android assets folder and shows how the same vulnerable input behaves differently depending on WebView settings.

## Overview

Android apps sometimes use WebView to display web content inside a native application. If WebView is configured too permissively, unsafe input handling can create security risks.

This lab demonstrates that concept through four local demo screens:

* Trusted content baseline
* Insecure WebView demo
* Safer WebView comparison
* Sanitized receiver demo

The project is defensive and educational. It does not collect, transmit, or store real sensitive data.

## Features

* Kotlin Android app built with Jetpack Compose
* Embedded Android WebView using `AndroidView`
* Local HTML demo pages loaded from `app/src/main/assets`
* Insecure mode with JavaScript enabled
* Safer mode with JavaScript disabled
* Side-by-side comparison of vulnerable behavior vs safer configuration
* Sanitized receiver page that does not collect or transmit sensitive data
* Clean UI explaining the active scenario, WebView settings, and security result

## Screenshots

### Trusted Content Baseline

Shows trusted local content loading normally inside the WebView.

![Trusted page](screenshots/01-trusted-page.png)

### Insecure WebView Demo

Shows the vulnerable page running with JavaScript enabled. The page reads query input and processes it as script in the controlled demo.

![Vulnerable demo](screenshots/02-vulnerable-demo.png)

### Safer WebView Comparison

Shows the same vulnerable page loaded with JavaScript disabled. The same query input does not execute.

![Safer mode](screenshots/03-safer-mode.png)

### Sanitized Receiver Demo

Shows a safe receiver concept page. This page does not collect, transmit, or store sensitive data.

![Receiver demo](screenshots/04-receiver-demo.png)

## Security Concepts Demonstrated

| Security Area     | Insecure Demo Configuration                 | Safer Configuration                          |
| ----------------- | ------------------------------------------- | -------------------------------------------- |
| JavaScript        | Enabled                                     | Disabled                                     |
| File access       | Enabled for local demo assets               | Enabled only for local demo assets           |
| Content access    | Enabled                                     | Disabled                                     |
| WebView debugging | Enabled                                     | Disabled                                     |
| Input handling    | Query input is treated as executable script | Same query input does not execute            |
| Data handling     | Controlled local demo only                  | No sensitive data collection or transmission |

## How the Demo Works

The app uses a single Android WebView and changes its configuration based on the selected scenario.

In the insecure demo, the app loads:

```text
vulnerable-page.html?q=markDemoExecuted%28%29
```

The local vulnerable page reads the `q` query parameter and treats it as script. Because JavaScript is enabled in the insecure WebView configuration, the page output changes.

In safer mode, the app loads the same vulnerable page with the same query input, but JavaScript is disabled. Because JavaScript is disabled, the script does not execute and the page behavior does not change.

## Project Structure

```text
app/
└── src/
    └── main/
        ├── java/com/securitylab/webviewdemo/
        │   └── MainActivity.kt
        └── assets/
            ├── trusted-page.html
            ├── vulnerable-page.html
            └── receiver-demo.html
screenshots/
├── 01-trusted-page.png
├── 02-vulnerable-demo.png
├── 03-safer-mode.png
└── 04-receiver-demo.png
```

## Key Files

### `MainActivity.kt`

Contains the Kotlin and Jetpack Compose UI for the lab. It controls the WebView, switches between insecure and safer settings, and displays the current scenario explanation.

### `trusted-page.html`

A baseline local HTML page representing trusted WebView content.

### `vulnerable-page.html`

A controlled demo page that reads query input and shows why treating input as executable script is unsafe.

### `receiver-demo.html`

A sanitized receiver concept page that does not collect, transmit, or store sensitive data.

## Tech Stack

* Kotlin
* Android Studio
* Jetpack Compose
* Material 3
* Android WebView
* HTML
* JavaScript

## Running the Project

1. Clone the repository.

```bash
git clone https://github.com/Layth313/android-webview-security-lab
```

2. Open the project in Android Studio.

3. Let Gradle sync finish.

4. Run the app on an Android emulator or physical Android device.

5. Use the four buttons in the app to test each WebView scenario.

## Minimum Requirements

* Android Studio
* Android SDK
* Android emulator or physical Android device
* Minimum SDK: API 26

## Demo Flow

1. Click **Trusted** to load safe local WebView content.
2. Click **Vulnerable** to load the vulnerable page with JavaScript enabled.
3. Click **Safer Mode** to load the same vulnerable page with JavaScript disabled.
4. Click **Receiver** to view the sanitized receiver page.

## Security Note

This project is a defensive security demonstration. It uses local demo pages and controlled placeholder behavior to explain WebView risk. It does not collect real cookies, credentials, tokens, or sensitive user data, and it does not transmit sensitive data to an external server.

## What This Project Shows

This project demonstrates:

* How Android WebView settings affect script execution
* Why JavaScript should be carefully controlled in WebView
* Why untrusted input should not be treated as executable code
* How safer WebView settings can reduce attack surface
* How to build a small Android security lab with Kotlin and Jetpack Compose
