
name: Build TV Player APK

on:
  workflow_dispatch:
  push:
    branches:
      - main

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '11'

      - uses: gradle/gradle-build-action@v2
        with:
          gradle-version: '7.6.4'

      - name: Build Android app
        run: gradle -p app assembleDebug

      - uses: actions/upload-artifact@v4
        with:
          name: TV-Player-APK
          path: app/app/build/outputs/apk/debug/app-debug.apk
          if-no-files-found: error
