# Sample Widget

Minimal standalone sender for Yamada's **External** lock-screen widget. It pushes only the white text `Sample` — no icon, no counter, no other content — and lets you switch between the 1×1 and 2×1 modes.

Yamada (`immo.yamada`) must be installed and an **External** or **External compact** widget must be added and bound to this app as its source app. The card renders the text in white automatically; the sender only provides the string.

## External widget protocol

```kotlin
val intent = Intent("immo.yamada.action.UPDATE_WIDGET")
    .setComponent(ComponentName("immo.yamada", "immo.yamada.WidgetUpdateReceiver"))
    .putExtra("text", "Sample")               // up to 200 characters
    .putExtra("source", context.packageName)  // fallback for Android 13 and older apps
    .addFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES or Intent.FLAG_RECEIVER_FOREGROUND)

if (Build.VERSION.SDK_INT >= 34) {
    // Android 14+ hides the sender unless the app opts in. This is the
    // trustworthy path; Yamada prefers this over the "source" extra.
    context.sendBroadcast(intent, null,
        BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle())
} else {
    context.sendBroadcast(intent)
}
```

The 1×1 mode pairs with Yamada's **External compact** widget and the 2×1 mode with **External**. See `SampleWidget.java` for the complete implementation.

## Build

Use JDK 17 or newer and Android SDK Platform 37 with build-tools 36.0.0.

```sh
./gradlew :app:assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

[`.github/workflows/build.yml`](.github/workflows/build.yml) builds the APK on every push and pull request and uploads it as the `sample-widget-debug` artifact, also linked from the run summary.

## Related

- [Yamada module](https://github.com/Dim1xs/immo.yamada)
- [Love Days sample](https://github.com/Dim1xs/yamada-love-days)
