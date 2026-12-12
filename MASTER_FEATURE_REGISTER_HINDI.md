# RAJ AI — Master Feature Register (10/10 लक्ष्य)

यह register आपकी अब तक बताई requirements को track करता है। `[DONE-FOUNDATION]` का अर्थ सीमित आधार मौजूद है, पूर्ण feature नहीं। `[PENDING]` का अर्थ अभी बनाना/जोड़ना/जाँचना बाकी है। कोई requirement हटाई नहीं गई है।

## A. Core AI brain
- [DONE-FOUNDATION] Java Android app scaffold, chat UI, configurable OpenAI-compatible endpoint.
- [PENDING] ALL-AI mode: configured providers को parallel query, timeout/retry, response compare/synthesis.
- [PENDING] Gemini native adapter, OpenAI-compatible providers, modular provider registry.
- [PENDING] Secure backend proxy, key vault, quotas, rate-limit and cost controls.
- [PENDING] Source citations, web research, fact-checking and honest uncertainty.
- [PENDING] Free-first provider selection; paid APIs केवल user approval के बाद.

## B. Language and voice
- [DONE-FOUNDATION] Hindi speech input/TTS foundation.
- [PENDING] English, Hindi, Rajasthani and Shekhawati recognition/response quality testing.
- [PENDING] Male/female voice selection and later voice-pack changes.
- [PENDING] Hey RAJ / Hey MYRA wake word, visible opt-in foreground listening, sleep/stop phrase.
- [PENDING] Offline speech packs, offline commands and optional on-device LLM.

## C. Avatar and personality
- [PENDING] Natural human 3D Muskaan avatar, animation, lip-sync and expressive gestures.
- [PENDING] User-controlled simulated affection, happiness, laughter, sadness, anger and playful jealousy.
- [PENDING] Camera-based expression estimation only with consent; never claim emotion detection is certain.

## D. Memory and identity
- [DONE-FOUNDATION] Local conversation history and clear-memory control.
- [PENDING] User-approved long-term memory, edit/export/delete controls and privacy dashboard.
- [PENDING] Face enrollment for consenting owner only, secure local storage and clear/delete option.
- [PENDING] Add named contacts/person profiles with consent; avoid covert identification.

## E. Phone and communication control
- [DONE-FOUNDATION] Basic local command router, Android settings shortcuts, camera launch.
- [DONE-FOUNDATION] Notification listener service foundation; user must enable Android access.
- [PENDING] Calls, contacts, SMS, WhatsApp intents/deep links and confirmation before any outward communication.
- [PENDING] Notification reading/replies only where Android and app APIs permit.
- [PENDING] Torch, alarms, reminders, calendar, battery status/widget and app launching.
- [PENDING] Background operation within Android foreground-service, notification and battery limits.

## F. Vision, screen and files
- [PENDING] CameraX live preview and vision model integration.
- [PENDING] Screen understanding/sharing through Android's explicit MediaProjection consent.
- [PENDING] File/document reading, PDF and office-file creation, code/project workspace.

## G. PC and connectivity
- [PENDING] Authenticated PC companion pairing; no silent/unsecured remote control.
- [PENDING] Secure sync, device pairing, reconnect and revocation.

## H. Image generation and tools
- [PENDING] Image generation provider adapter and user-visible controls.
- [PENDING] Electrician tools, plumbing guides, measurements/calculators and material lists.
- [PENDING] Maps/search integrations where provider/API access allows.

## I. Reliability, privacy and release quality
- [PENDING] Unit/instrumentation tests, crash handling, diagnostics with consent.
- [PENDING] Accessibility, localization, low-network handling, offline/online state clarity.
- [PENDING] Backup/export/delete, encrypted secrets, permission audit and privacy policy.
- [PENDING] Signed release, update channel, rollback and security review.
- [PENDING] Realme GT Neo 3 / Android 14 device QA, battery/thermal/network testing.
- [PENDING] Verify GitHub Actions workflow and produce installable APK only after successful build.

## Completion rule
A feature becomes DONE only after implementation, permission/security review, tests and device verification. Android restrictions or provider limitations must be documented, not hidden. The target is 10/10 quality; this package is a foundation and tracking baseline, not a claim that the target has already been reached.
