# Security Policy

These are educational examples, not production-hardened services.

## Reporting a vulnerability
Do not publish exploitable details, credentials, API keys, personal data, or attack payloads in a public issue. Use GitHub's private vulnerability reporting feature for this repository when available. Otherwise open a minimal issue asking for a private channel without including exploit details.

## Safe use of the labs
- Never commit provider keys, database passwords, OAuth client secrets, signing keys, or production data.
- Rotate any credential accidentally committed; removing it from the latest commit is not sufficient.
- Keep Actuator and administrative endpoints private.
- Add authentication, authorization, rate limits, request-size limits, timeouts, and audit controls before exposing an application.
- Treat prompts, retrieved documents, model output, and tool arguments as untrusted input.
- Use least-privilege identities for database, broker, cloud, and AI tool access.
