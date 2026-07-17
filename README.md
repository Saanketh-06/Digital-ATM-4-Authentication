# ATM Multi-Auth Simulator

A simulated ATM transaction flow where, instead of asking for just a PIN, the user chooses **how** to verify their identity — fingerprint, face recognition, secret PIN, or mobile OTP.

Two implementations are included:

| File | Description |
|---|---|
| `atm-simulator.html` | A visual kiosk-style frontend — physical ATM chassis, CRT-style screen, bezel function keys, numeric keypad, and cash dispenser animation. Pure HTML/CSS/JS, no dependencies. |
| `ATMTransaction.java` | A console-based version of the same flow, runnable with a plain JDK. |

## Features

- **Choice of authentication method** on every session: Fingerprint, Face Recognition, Secret PIN, or Mobile OTP
- Fingerprint / Face Recognition are simulated with a scan animation (no real sensor access from a browser or plain JVM), letting you confirm a match/no-match outcome
- Secret PIN entry with masked dot indicators
- Mobile OTP: a random 4-digit code is generated and delivered via a simulated SMS toast
- Lockout after 3 failed attempts across any method
- Post-auth transaction menu: Balance Inquiry, Deposit, Withdraw (validates ₹100 multiples and available balance, with a cash-dispensing animation), Mini Statement
- Frontend built around a "real ATM" metaphor — on-screen menu options are paired with physical-looking function keys beside the screen, the way an actual kiosk works

## Running it

**Frontend:**
Just open `atm-simulator.html` in any modern browser. No build step or server required.

**Java console version:**
```bash
javac ATMTransaction.java
java ATMTransaction
```

Demo PIN for both versions: `1234`

## Tech stack

- Frontend: vanilla HTML, CSS, JavaScript
- Console version: Java (JDK 8+)

## Live demo

If GitHub Pages is enabled on this repo (Settings → Pages → deploy from `main`), the frontend simulator will be reachable at:
`https://<your-username>.github.io/<repo-name>/atm-simulator.html`

## Disclaimer

This is a portfolio/demo project. Biometric and OTP verification are simulated for demonstration purposes — no real sensor, SMS gateway, or banking backend is involved.
