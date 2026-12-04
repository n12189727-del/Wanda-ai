# WANDA AI — Android starter project

Yeh WANDA ka **starter prototype** hai, complete JARVIS-level assistant nahi.

## Is version mein kya kaam karta hai
- Android app screen: WANDA
- Button dabakar Hindi speech recognition
- Hindi text-to-speech reply (phone mein installed voice par nirbhar)
- Mic permission request

## Abhi kya nahi hai
- Sirf "WANDA" bolkar background mein always-on wake-word detection
- Full AI brain / online AI API connection
- WhatsApp/call/message automation
- Guaranteed female Hindi voice on every phone
- Signed production APK

## APK banane ka tareeqa (Android phone se)
1. GitHub par account banao ya sign in karo.
2. Naya **public ya private repository** banao, naam `WANDA-AI`.
3. Is ZIP ke andar ke saare files/folders repository mein upload karo (ZIP ko extract karke).
4. GitHub repository mein **Actions** tab kholo.
5. `Build WANDA APK` workflow select karke **Run workflow** dabao.
6. Build complete hone par run ke neeche **Artifacts** mein `WANDA-debug-APK` download karo.
7. ZIP artifact extract karo. `app-debug.apk` install karo.
8. Install karte waqt Android permission maange to microphone permission allow karo.

## Important
- Debug APK testing ke liye hota hai, public release ke liye nahi.
- Voice recognition Android ke installed speech-recognition provider par depend karta hai.
- Background microphone / hotword detection ke liye alag foreground-service implementation, persistent notification, battery testing aur Android-version testing zaroori hai.
- Unknown websites se APK download mat karna. Sirf apne GitHub Actions build artifact ko use karo.
