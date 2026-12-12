# RAJ AI – आपकी बताई सभी सुविधाओं का Master Matrix

यह एक संयुक्त Android प्रोजेक्ट है। नीचे हर feature की वास्तविक स्थिति साफ लिखी गई है। कोई demo सुविधा पूर्ण होने का दावा नहीं किया गया है।

## इस build में implemented foundation
- [x] Java Android application scaffold और purple JARVIS-style chat UI
- [x] Hindi speech-to-text intent (फोन में speech service होने पर)
- [x] Hindi Text-to-Speech
- [x] OpenAI-compatible Chat Completions endpoint configuration
- [x] Model name और API key configuration
- [x] Local conversation history (अधिकतम 40 messages), clear-memory control
- [x] Android Settings, Wi-Fi Settings, Bluetooth Settings shortcuts
- [x] Camera app launch
- [x] Notification Listener service foundation (user को Android Settings में access enable करना होगा)
- [x] Basic local command router

## Feature requirements included in architecture; device/provider integration and testing still required
- [ ] Gemini-native API adapter (वर्तमान LLM client OpenAI-compatible endpoint है)
- [ ] Secure backend proxy (production में API key APK में नहीं रखनी चाहिए)
- [ ] Hey RAJ AI / Hey MYRA wake-word engine; opt-in foreground service + wake-word model आवश्यक
- [ ] Background voice recognition; Android foreground-service, notification और battery restrictions के अनुसार
- [ ] English, Hindi, Rajasthani/Shekhawati speech model selection
- [ ] Male/female TTS voice selection (फोन के installed TTS engines पर निर्भर)
- [ ] Emotion/personality profiles: simulated affection, happiness, humor, sadness, anger, playful jealousy; user-controlled
- [ ] CameraX live preview and image-to-model vision pipeline
- [ ] Face enrollment/matching for consenting owner only; local biometric/secure storage preferred
- [ ] Facial-expression estimation (अनिश्चित अनुमान; medical/identity claims नहीं)
- [ ] Screen understanding/sharing with explicit Android consent
- [ ] Calls, contacts and SMS: permissions + confirmation; WhatsApp via supported intents/deep links
- [ ] Notification reading/reply: user-enabled Notification Listener; replies only where notification RemoteInput supports it
- [ ] Torch on/off with camera availability and permission/error handling
- [ ] Alarm, reminders, calendar, location-aware features
- [ ] Offline command pack and on-device speech recognition
- [ ] Optional local LLM: model download, device storage/RAM check, runtime integration
- [ ] Image generation via connected image provider
- [ ] PDF/document/file creation and code workspace
- [ ] PC control only through a separately paired, authenticated companion
- [ ] Self diagnostics, crash logs with consent, signed update delivery and rollback
- [ ] Backup/export/delete controls and privacy dashboard
- [ ] Automated tests, Realme GT Neo 3 Android 14 device QA, battery/network testing

## Important
- Android security does not allow an ordinary app to silently control every phone feature.
- Face recognition is limited to an enrolled, consenting person; no covert identification.
- Wake-word listening must be visible, opt-in, and stoppable.
- An offline LLM is a large optional model and may not run well on every device.
- The project needs Android Studio/Gradle build and real-device QA before it can be called a working APK.
