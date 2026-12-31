# EthioCampus Academy — Android Source V8

V8 is based on the user's latest V7 Android Studio project and preserves its package name, existing app shell, catalogue, local profile, quiz tools, PDF picker, GitHub Actions APK workflow, and navy-blue/gold identity.

## Wisdom Tower resource integration
The recovered APK assets are included under `app/src/main/assets/wisdom/`:
- `notes/`: recovered HTML interfaces for rich notes, quiz, flashcards, tutor, competition, exam and review, plus richtext JS/CSS and KaTeX.
- `data/`: university, department, course-catalogue and free-resource JSON snapshots.
- `university_logos/`, `brand/`, `images/`, `fonts/`, `backgrounds/`, and `offline.html`.

The EthioCampus home screen now has an **Advanced Study Studio** section linking to these recovered interfaces. Android Back navigation was added to the WebView.

## Important integration limits
This is a rebuilt EthioCampus project using recovered resources and original EthioCampus UI, not the original Wisdom Tower source project. The APK did not contain original Kotlin source, backend services, secrets, or server configuration. Some recovered HTML pages are data-driven and expect payloads / an Android JavaScript bridge. The AI tutor requires a secure backend/API; no API key is embedded. Therefore the recovered files are preserved and linked, but features that require missing course/exam payloads, bridge callbacks or backend endpoints are not claimed to be fully operational yet. Local EthioCampus quiz, flashcard, notes, PDF, catalogue and profile functions remain in the existing app.

## Build
1. Upload the extracted ZIP contents to the existing GitHub repository (or a new branch first).
2. Open **Actions** → **Build Android APK** → **Run workflow**.
3. Download the `EthioCampusAcademy-debug-apk` artifact after a successful run.

Package: `com.ethiocampus.academy`  
Version: `1.4` / versionCode `5` (preserved from V7)  
Footer: Minas Mulusew · @lifesoftechnology
