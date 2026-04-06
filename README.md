# User Vault 🔐

User Vault is a streamlined Android application designed to securely capture and display user information. Built with Kotlin and SQLite, it provides a clean interface for data entry and local persistence.

## 🚀 Features

- **User Registration**: Easily input personal details including Name, Date of Birth, and Email.
- **Local Persistence**: Utilizes SQLite for reliable, on-device data storage.
- **Data Validation**: Ensures all fields are completed before submission with real-time feedback.
- **Detailed View**: A secondary activity to confirm and review submitted information.
- **Material Design**: A modern, responsive UI following Android's latest design guidelines.

## 🛠️ Technologies Used

- **Language**: [Kotlin](https://kotlinlang.org/)
- **Database**: SQLite (via `SQLiteOpenHelper`)
- **UI Framework**: XML / View System (AppCompat & Material Components)
- **Architecture**: Standard Android Activity Pattern

## 📥 Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/user-vault.git
   ```
2. **Open in Android Studio**:
   - Go to `File > Open`.
   - Select the `user-vault` directory.
3. **Sync Project**:
   - Wait for Gradle to download dependencies and sync.
4. **Run**:
   - Select an emulator or physical device and click the **Run** button.

## 📂 Project Structure

- `MainActivity.kt`: Handles user input and database interactions.
- `Activity2.kt`: Displays the retrieved user data.
- `DatabaseHelper.kt`: Manages SQLite database creation and CRUD operations.
- `activity_main.xml` & `activity_2.xml`: Defined layouts for the respective activities.

## 📝 Usage

1. Launch the app.
2. Fill in the **Name**, **Birth Date** (Month, Day, Year), and **Email**.
3. Tap **Submit**.
4. A Toast message will confirm if the data was saved successfully.
5. You will be navigated to a summary screen showing your entered details.
