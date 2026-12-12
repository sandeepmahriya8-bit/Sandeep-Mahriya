# RAJ AI — Master Project

## Project rules
- Do not silently remove a requested feature.
- Build modules incrementally, test them, then integrate.
- Clearly label each feature as Planned, In progress, Implemented, Tested, or Restricted.
- Free-first: no paid API, subscription, or billing activation without explicit approval.
- Never claim a provider or feature works until configured and tested on-device.

## Confirmed choices
- App name: RAJ AI
- Package: `com.rajai.assistant`
- Language: Java
- Minimum Android: API 24 (Android 7.0)
- Voice target: “Muskaan - Friendly” female voice (availability and licensing still to be checked)
- Multi-AI mode: All AI — query all configured/available providers, compare outputs, synthesize one answer
- Budget: start at ₹0; free tiers/open-source options first

## Build status
- [x] Starter Android project structure created
- [x] Basic RAJ AI chat screen scaffold created
- [x] GitHub Actions debug APK workflow added
- [ ] Build verified in GitHub Actions
- [ ] APK installed and tested on Realme GT Neo 3

## Feature register

| Module | Requested scope | Status |
|---|---|---|
| Core app | Chat UI, settings, permissions, modular architecture | In progress |
| AI providers | Gemini, OpenAI, Claude, Grok, DeepSeek, Llama, Mistral, Qwen, Cohere and compatible providers | Planned |
| Multi-AI brain | Query all configured providers, compare and combine answers | Planned |
| Voice | Hindi, English, Shekhawati/Rajasthani; male/female selection; “Muskaan - Friendly” target | Planned |
| Offline AI | Offline-only mode and local model support where device/storage allow | Planned |
| Wake word | “Hey MYRA” / wake and sleep controls | Planned; Android background limits apply |
| Phone actions | Calls, apps, WhatsApp, files, notifications, replies with consent | Planned; permissions/API limits apply |
| Memory | Permission-based memory, review and clear controls | Planned |
| Avatar | Natural human female 3D avatar, expressions and gestures | Planned; expressions are simulated |
| Camera/recognition | Face recognition and emotion detection with consent and deletion controls | Planned; privacy safeguards required |
| Vision | Camera/screen understanding and screen sharing | Planned; Android permission and foreground-session limits apply |
| Research | Web search, news, maps, sources and deep research | Planned |
| Creation | Image generation, coding and project creation | Planned |
| Automation | Scheduler, reminders, shortcuts, battery widget, diagnostics and updates | Planned |
| PC link | Connect to a PC when available | Planned |
| Trade tools | Electrician calculator/tools and plumbing guide | Planned |
| Onboarding | Tutorial/help overlay and language packs | Planned |

## Important limitations to record
- “All AI” means all providers that the user has configured and that are available at that moment; unavailable or paid-only providers must be shown as skipped, never faked.
- ChatGPT app access does not include OpenAI API access. Each provider needs its own authorized API/model endpoint; free quotas and data terms vary.
- Android restricts background microphone access, cross-app control, notifications, calls, and screen capture. Implement only through supported APIs and explicit permissions.
- The chosen voice name is a target preference, not a confirmed installed/licensed voice.

## Next milestones
1. Build this starter in GitHub Actions and verify the APK artifact.
2. Add a proper chat UI and settings screen.
3. Add secure provider configuration (keys stored locally; never hard-coded in source).
4. Implement one free provider first, test it, then add the All AI orchestrator.
5. Add voice input/output and language selection.
