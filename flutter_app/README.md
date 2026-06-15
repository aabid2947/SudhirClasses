# Sudhir Classes — Flutter UI/UX Revamp (Demo)

A ground-up **UI/UX redesign** of the existing native-Android *Sudhir Classes*
coaching-management app, rebuilt in **Flutter**. This is a **front-end demo**: the
full feature set is represented with a modern interface and realistic mock data —
there are **no live API calls**. The original app's backend
(`sudhirclasses.tejitsolutions.com`) can be wired into the service layer in a
follow-up.

## What changed

| | Legacy app | This revamp |
|---|---|---|
| Stack | Native Android (Java, SDK 30) | Flutter (Material 3) |
| Theme | Magenta `#ad1457`, action bars | Indigo/violet system, soft cards, gradients |
| Navigation | ~50 activities, stacked screens | Role shells + bottom nav + clean inner screens |
| Charts | MPAndroidChart | fl_chart |

## Roles & features (parity with the original)

**Student** — dashboard with quick stats, next class, and a feature grid:
Attendance (donut + monthly grid), Test Marks (bar chart + breakdown), Homework
(pending/completed tabs), Fees & Installments, Subjects, Timetable, Question
Papers, Exam Schedule, Calendar (events), Discussion Forum, About Institute,
Notifications, and Profile (change password, contact, logout).

**Faculty** — dashboard with teaching stats and tools: Mark Attendance
(interactive present/absent roster), My Timetable, Homework & Remarks
(submissions + assign), Broadcast.

**Admin** — dashboard with KPIs and a fee-collection trend chart, Masters
(batches, boards, classes, mediums, subjects, fees, counsellors, holidays),
Enquiries (with status pipeline), and Manage (data management, communication,
reports).

Login is a role picker — choose Student / Faculty / Admin to enter the matching
experience.

## Assumptions made (since this is description/feature-driven)

- Mock content (names, marks, fees, dates) is illustrative, centered on June 2026.
- Role is chosen at login rather than derived from a backend `checkLogin.php` call.
- Actions that would hit the backend (pay, download, submit) show a demo toast.

## Building

The APK is built in **CI only**. Push to the `demo/flutter-revamp` branch and the
`build-flutter-apk` GitHub Actions workflow produces an `arm64-v8a` release APK as
a downloadable artifact (`sudhir-revamp-apk`). The `android/` wrapper is generated
in CI via `flutter create`, so it is not committed.

Local checks only:

```bash
flutter pub get
flutter analyze
```
