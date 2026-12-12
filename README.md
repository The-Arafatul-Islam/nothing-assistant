# Nothing Assistant

**A tiny Android "digital assistant" that does absolutely nothing, on purpose.**

Stops the annoying Google Assistant popup when you long-press your TWS earbuds, without disabling Bluetooth or any other earbud function.

![Platform](https://img.shields.io/badge/platform-Android-green)
![Language](https://img.shields.io/badge/language-Java-orange)
![Permissions](https://img.shields.io/badge/permissions-none-brightgreen)
![License](https://img.shields.io/badge/license-MIT-blue)

---

## The problem

Many budget TWS earbuds (no companion app, no gesture settings) send a standard "launch voice assistant" command to the phone when you long-press an earbud. Android forwards that command to the **default digital assistant**, which is usually Google Assistant, so it keeps popping up.

Key-mapping apps cannot catch this gesture because it is not a normal button key event. The setting that controls it is the phone's default assistant.

## The solution

Nothing Assistant registers itself as a digital assistant app. When the earbud sends the assistant command, the phone launches *this* app, and it immediately closes without showing anything.

- Long-press assistant command is swallowed
- Play/pause, track skip, call answer and other touch gestures keep working (they are separate commands)
- Bluetooth stays on and unchanged

## Features

- **Zero permissions.** No internet, no storage, no microphone, no contacts.
- **No UI, no background work, no data collection.** Open source, so you can verify it.
- **Tiny.** A few Java classes only.

## Install

1. Go to the [**Releases**](../../releases) page and download `Nothing-Assistant.apk`.
2. Open the file and allow "Install unknown apps" if asked.
3. Go to **Settings → Apps → Default apps → Digital assistant app** (on some phones: *Assist and voice input*) and select **Nothing Assistant**.
4. Long-press your earbud. Nothing should happen.

> Tip: To reduce what any assistant app can access, you can also turn off *Use text from screen* and *Use screenshot* on that same settings page. This app does not use them anyway.

## Tested on

| Phone | OS | Earbuds | Result |
|---|---|---|---|
| Redmi 15 4G | Android 16 / HyperOS | HOCO EQ2 TWS | Works (mostly) |

The result may vary on other phones and earbuds. If you test it, please open an issue and share your device and result.

## How it works

The app declares these Android components:

- `VoiceInteractionService`, `VoiceInteractionSessionService` and `VoiceInteractionSession` make the app eligible as a digital assistant. The session calls `finish()` the moment it is shown.
- `RecognitionService` (empty) helps the app appear in the assistant list on more Android versions.
- `NoopActivity` handles the `ASSIST`, `VOICE_COMMAND` and `VOICE_ASSIST` intents and closes instantly, so HyperOS has somewhere to send the command.

## Known limitations

- Only the assistant long-press command is affected. This app cannot remap other gestures.
- While it is your default assistant, you cannot use Google Assistant or Gemini through the assistant shortcut. Switch the default back in settings if you need it.
- The APK is a debug build signed with a temporary key. Updating may require uninstalling the old version first.
- Behaviour on other phones is untested.

## FAQ

**How do I stop Google Assistant from opening when I long-press my earbuds?**
Install Nothing Assistant and set it as your default digital assistant app. The long-press command then goes to this app, which closes instantly.

**Can I disable the long-press gesture on earbuds that have no app?**
Yes, indirectly. The gesture sends an assistant command to the phone, so replacing the default assistant swallows it. Other touch gestures keep working.

**Does it work on Xiaomi, Redmi, POCO (HyperOS / MIUI)?**
Tested on Redmi 15 4G with HOCO EQ2 earbuds. Other devices are untested.

## Build it yourself (no PC needed)

The repo includes a GitHub Actions workflow (`.github/workflows/build.yml`). Every push builds the APK and publishes it to Releases. You can also run it manually from the **Actions** tab.

## Credits

- **Code:** written by **Claude** (AI by [Anthropic](https://www.anthropic.com)).
- **Idea, testing, GitHub setup and direction:** [**The-Arafatul-Islam**](https://github.com/The-Arafatul-Islam), vibe coder.

Built entirely from a phone through a conversation with Claude, with no PC.

## License

Released under the [MIT License](LICENSE).

---

## বাংলায় সংক্ষেপে

অনেক সস্তা TWS ইয়ারবাডে লং-প্রেস করলে ফোনে Google Assistant খুলে যায়, আর ইয়ারবাডের সেটিংস বদলানোর কোনো অ্যাপ থাকে না। এই অ্যাপটি নিজেকে "Digital assistant" হিসেবে ফোনে নিবন্ধন করে। লং-প্রেস করলে ফোন এই অ্যাপটিকেই ডাকে, আর অ্যাপটি কিছু না করেই সাথে সাথে বন্ধ হয়ে যায়। ফলে Google Assistant আর খোলে না।

**ইনস্টল:** Releases থেকে APK নামান, ইনস্টল করুন, তারপর Settings → Apps → Default apps → Digital assistant app থেকে **Nothing Assistant** সিলেক্ট করুন।

**কোড:** Claude (Anthropic-এর AI) লিখেছে। **আইডিয়া, পরীক্ষা ও পরিচালনা:** The-Arafatul-Islam (vibe coder)।# nothing-assistant
