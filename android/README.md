# HukaScout Android companion

This is a browser-based launcher, not a native port of the Python engine. It opens the existing responsive dashboard on a separately running trusted host. No mail, model or server credentials are included. The launcher does not persist dashboard URLs or request Android network permissions. Authentication stays in the browser and upstream dashboard. Keep the browser and device secure.

## Start the original engine on Linux/macOS

Follow [upstream Codex setup](../docs/codex.md) and [upstream README](../README.md). In the checkout:
```sh
python3 -m venv .venv
. .venv/bin/activate
python -m pip install -e '.[dev]'
python -m pytest -q
sellbird dashboard
```
Do not start outbound campaigns during the smoke test. The default dashboard address is loopback. For a remote phone, use a private authenticated tunnel or trusted HTTPS reverse proxy configured by the host owner, preserving the upstream dashboard token authentication. Do not expose the default port or share the private token URL publicly. A phone's localhost refers to the phone, not the server.

For Codex use the exact upstream supported CLI version (0.159.3) with your own ChatGPT sign-in. Never place tokens or real prospect data in this public repository.

## Build

JDK 17, Android SDK platform 35, Gradle 8.9:
```sh
cd android
gradle --no-daemon :app:assembleDebug
```
Output: `app/build/outputs/apk/debug/app-debug.apk`. Debug builds are for testing only; a production release requires a separately managed signing key. No private key belongs in Git.

CI: run the HukaScout Android build workflow manually if Actions is enabled on this fork. Download the test artifact and install it on your own device. Check URL validation, dashboard login, responsive navigation, and human approval gates. Do not treat a successful compilation as runtime acceptance.

License: AGPL-3.0-only. This companion is maintained by HUKARY Team. Upstream engine copyright and notices are in the repository's LICENSE and NOTICE.
