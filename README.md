# Vocab — Bank Exam English Prep

An offline-first Android application designed for **SBI PO/Clerk, IBPS PO/Clerk, and RRB PO/Clerk** exam preparation, combining high-frequency banking vocabulary with a mastery-gated **120 Grammar Rules** curriculum.

## Features
- **A–Z Banking Vocabulary:** Curated bank-exam words with difficulty levels (`Simple`, `Intermediate`, `Hard`), short meanings, synonyms, and pronunciation.
- **120 Grammar Rules:** Structured **Rule List → Lesson → Quiz → Checkpoint** flow:
  - **Lesson View:** Short heading, difficulty pill, concise rule explanation, `Example` card, and `Don't say` / `Say` comparison card.
  - **Mastery-Gated Quiz:** 5 option-selection (`choose`) questions per rule; wrong answers are re-queued until mastered.
  - **Checkpoints:** 10 mixed-question checkpoints unlocked after every 5 rules.
- **Offline Progress:** Local persistence via `localStorage` (`unlockedRule`, `doneRules`).

## Documentation
- [Design Specification](docs/Design.md)
- [Product Requirements Document (PRD)](docs/PRD.md)

## Project Structure
- `app/src/main/assets/app.html` — Core UI, vocabulary & 120 Rules engine
- `app/src/main/` — Android WebView wrapper & resources
- `docs/` — Design & PRD documentation
- `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties` — Gradle build configuration

## Build
```bash
./gradlew assembleDebug
```
