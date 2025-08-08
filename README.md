
# Habit Tracker App

- "Neurons that fire together wire together" - Donald Hebb

An Android app to help you build and track good habits using the habit loop concept: **Trigger → Routine → Reward**.  
Create any habit you want, track progress daily, and stay motivated!

---

## Features

- Create custom habits with:
  - Habit name
  - Trigger (environment or cue)
  - Routine (action to perform)
  - Reward (motivation)
  - Objective (goal)
- View a list of your habits with progress percentages
- Track daily completion for 30 days using a dynamic calendar grid
- Edit and delete habits easily
- Local data persistence using SQLite database

---

## Screenshots

<div align="center">
  <img src="docs/loading.png" width="175" />
  <img src="docs/main.png" width="175" />
  <img src="docs/habit_view.png" width="175" />
  <img src="docs/habit_add.png" width="175" />
</div>

---

## Tech Stack

- Language: Java
- Build system: Gradle (Kotlin DSL)
- Storage: SQLite (local)

---

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/rolandbartha/BuildHabitsApp.git
   ```

2. Open the project in Android Studio.

3. Build and run on an emulator or physical device.

---

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/net/rolandbrt/buildhabits/
│   │   │   ├── adapters/
│   │   │   │   ├── HabitAdapter.java
│   │   │   │   └── HabitDayAdapter.java
│   │   │   ├── helpers/HabitDatabaseHelper.java
│   │   │   ├── models/Habit.java
│   │   │   ├── utils/Util.java
│   │   │   ├── HabitActivity.java
│   │   │   ├── HabitAddActivity.java
│   │   │   ├── LoadingScreenActivity.java
│   │   │   └── MainActivity.java
│   │   ├── res/layout/
│   │   │   ├── activity_habit.xml
│   │   │   ├── activity_habit_add.xml
│   │   │   ├── activity_loading_screen.xml
│   │   │   ├── activity_main.xml
│   │   │   ├── habit_day.xml
│   │   │   └── habit_item.xml
│   │   └── AndroidManifest.xml
├── build.gradle.kts
└── README.md
```

---

## 👨‍💻 Author

**Roland-Mark Bartha**  
Java Developer | Android Application

- LinkedIn: [linkedin.com/in/roland-mark-bartha](https://www.linkedin.com/in/roland-mark-bartha-574526223/)
- GitHub: [github.com/rolandbartha](https://github.com/rolandbartha)

---

## 📄 License

This project is open-source and available under the [Apache License 2.0](LICENSE).