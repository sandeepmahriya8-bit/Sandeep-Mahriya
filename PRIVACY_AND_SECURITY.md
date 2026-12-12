# Privacy and Security
- Microphone, camera, notification access, calls and screen capture require explicit Android permissions/consent.
- Do not upload face images or sensitive notifications without a clear user action.
- API key in this prototype is stored in app-private preferences, but a rooted/compromised device can expose it. Production: backend proxy + key rotation.
- Never enable hidden recording or covert monitoring.
- Give users controls to stop listening, revoke access, clear memory, and delete data.
