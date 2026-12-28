# MOVE

[Русская версия](README.ru.md)

A free Android app that builds bodyweight workouts. No ads, no account, no internet needed.

![MOVE screenshots](docs/screens_en.png)

## What it does

- **Builds a workout** from the areas you pick, 5 to 40 minutes long, at three levels.
- **Shows each exercise** with a simple animated figure: 100 exercises built in, all done on the spot.
- **Runs the timer for you**, with sound signals for rest, rounds and switching sides, shows the time left and lowers your music during signals. The screen turns amber during rest.
- **Shows your balance** on a six-sided chart: upper body, lower body, core, cardio, mobility and mind.
- **Keeps a weekly goal**, 1 to 7 workouts, with a streak counted in weeks.
- **Shares your result** through any app on your phone, when you tap the button.
- **Includes a simple breathing meditation** for 5, 10, 15 or 20 minutes, with optional rain, waves, wind or hum in the background.
- **Takes your own exercises**, with a category and difficulty.
- **Speaks English and Russian.**

## Install

1. Download the APK from the [Releases](https://github.com/lofigym/move/releases) page.
2. Open it on your phone and allow installs from that source if Android asks.

Needs Android 6.0 or later. Play Protect may warn about an unknown developer, because the app isn't on Google Play.

## Privacy

The app asks for no permissions and can't access the internet. Your history and stats stay on your phone, and uninstalling the app deletes them.

## Build from source

Open the folder in Android Studio, let Gradle sync, then choose **Build > Build APK(s)**. The app is one HTML page in `app/src/main/assets/index.html` inside a small Kotlin WebView wrapper.

## Safety

MOVE is not medical advice. Stop if you feel pain, dizziness or unusual discomfort.

## Feedback

Found a bug or have an idea? [Open an issue](https://github.com/lofigym/move/issues/new). If you like MOVE, give it a star.

## License

MIT
