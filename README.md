# StreamPulse Android — Native UI

This project is a native Android implementation of the StreamPulse home screen. It uses Android Java Views and local drawable assets; it does not load the StreamPulse website in a WebView.

## Build

```bash
gradle assembleDebug
```

APK output:

`app/build/outputs/apk/debug/app-debug.apk`

## Current scope

- Persian RTL native home dashboard.
- Live stream feature card, summary cards, top streamer cards, community banner, news card, and bottom navigation.
- Sample names, counts, and stream details are currently local preview content. They are not connected to the live StreamPulse API yet.
- Non-home navigation tabs currently show a placeholder toast until their native screens and API integrations are implemented.
