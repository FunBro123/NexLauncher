# Security Policy
NexLauncher is an independent community project.

## Reporting
Do not publish access tokens, passwords, private keys, session cookies, or personal data in issues or logs. Report suspected vulnerabilities privately to the repository owner through GitHub.

## Requirements
- Never collect Microsoft passwords.
- Use supported official authentication flows and respect game ownership checks.
- Store session tokens in platform-provided secure storage.
- Verify download origins and integrity metadata before using downloaded artifacts.
- Do not execute untrusted files silently.
- Redact secrets and personal paths from diagnostic logs.

The current Preview does not implement account authentication, game downloads, or game launching.
