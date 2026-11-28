# AI Video Studio: Android app (Android 7.0 and above)

A small app that opens the Local AI Video Studio running on your PC.
Your PC makes the videos. The phone is the remote control.

## Get the APK (free, about 5 minutes, needs a computer browser)
1. Make a free account at github.com, then click **New repository** (public), name it anything.
2. Click **uploading an existing file**. Drag in EVERYTHING from this folder
   (including the `.github` folder, `app` folder, and the .gradle files). Commit.
   - If `.github` did not upload: click **Add file > Create new file**, type
     `.github/workflows/build-apk.yml` as the name, and paste the file's content.
3. Open the **Actions** tab. The "Build APK" job starts by itself (about 5 minutes).
   If it does not, click "Build APK" > **Run workflow**.
4. When it shows a green tick, open it, scroll to **Artifacts**, download
   `AI-Video-Studio-apk`, unzip it, and you have `app-debug.apk`.
5. Send the APK to your phone and install it (allow "install from unknown sources").

## Use it
1. On your PC run `python app.py` (from Local AI Video Studio). It prints a link such as
   `http://192.168.1.23:7860`.
2. Open the app, type that link when asked. Phone and PC on the same Wi-Fi.
3. Change the address later: menu (top right) > Change server address.

## Notes
- Needs Android 7.0+ and a reasonably up-to-date "Android System WebView"
  (update it in Google Play if the page looks broken).
- The APK is a debug build signed with a debug key. It is fine for your own use.
- If the build fails, open the failed run, copy the red error text, and send it to Claude.
