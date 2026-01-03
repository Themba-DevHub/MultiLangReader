# MultiLangReader

MultiLangReader is an Android application designed to demonstrate robust and scalable localization (l10n) and internationalization (i18n) practices. It allows users to dynamically switch languages within the app, persisting their preference and updating the UI instantly across different activities.

## Features

-   **Dynamic Language Switching**: Change the app's language at runtime without restarting the app.
-   **Supported Languages**:
    -   English (Default)
    -   isiZulu
    -   Afrikaans
-   **Persistent Preferences**: The selected language is saved and automatically applied on next launch.
-   **Modern Architecture**: Uses a `LocaleHelper` class (ContextWrapper pattern) to handle `Context` attachment properly, ensuring compatibility with newer Android versions (Nougat+).
-   **Multi-Activity Support**: Demonstrates how to maintain language settings when navigating between different screens (`MainActivity` <-> `SecondActivity`).

## Screenshots

*(Add screenshots here)*

## Technical Implementation

The project moves away from manual string management (e.g., HashMaps) and utilizes Android's native resource system (`strings.xml` in `values`, `values-zu`, `values-af`). 

Key components:
-   **`LocaleHelper.java`**: A utility class that manages `Locale` settings and wraps the `Context` to inject the correct configuration.
-   **`attachBaseContext`**: Overridden in Activities to attach the modified context containing the updated locale.
-   **`resources`**: Separate XML files for each language ensure easier maintenance and standard Android compliance.

## Getting Started

### Prerequisites

-   Android Studio Arctic Fox or newer.
-   Java Development Kit (JDK) 8 or higher.
-   Android SDK (API 33/34 recommended).

### Installation

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/Themba-DevHub/MultiLangReader.git
    ```
2.  **Open in Android Studio**:
    -   Launch Android Studio -> `File` -> `Open` -> Select the cloned folder.
3.  **Build the Project**:
    -   Allow Gradle to sync.
    -   Click the `Run` button (Green arrow) or use `Shift + F10`.

## How to Use

1.  Launch the app on an emulator or physical device.
2.  Click the 3-dot menu icon in the top right corner.
3.  Select a language (English, Zulu, or Afrikaans).
4.  The app will refresh and display text in the selected language.
5.  Navigate to the second screen to verify the language persists.

## License

This project is open-source and available for educational purposes.
