# SimpleNotes - Aplikasi Catatan Android

Aplikasi catatan sederhana berbasis Android yang dibangun menggunakan teknologi modern:

- **Bahasa Pemrograman:** Kotlin
- **UI Toolkit:** Jetpack Compose (Material 3)
- **Database Lokal:** Room Persistence Library
- **Arsitektur:** MVVM (Model-View-ViewModel)
- **Navigasi:** Navigation Compose
- **Prinsip:** Offline-first

## Struktur Proyek

```
app/
└─ src/main/java/com/example/simplenotes/
   ├─ MainActivity.kt
   ├─ AppNav.kt
   ├─ data/
   │  ├─ Note.kt (Room Entity)
   │  ├─ NoteDao.kt (Room DAO)
   │  └─ NoteDatabase.kt (Room Database)
   ├─ viewmodel/
   │  ├─ NoteViewModel.kt
   │  └─ NoteViewModelFactory.kt
   └─ ui/
      ├─ notes/
      │  ├─ NotesListScreen.kt
      │  └─ NoteItem.kt
      └─ edit/
         └─ AddEditNoteScreen.kt
```

## Persyaratan

- Minimum SDK: 29
- Target SDK: 34 (terbaru stabil)
- Java/JDK: 17

## CI/CD (GitHub Actions)

Proyek ini dilengkapi dengan GitHub Actions workflow (`.github/workflows/android.yml`) yang akan secara otomatis menjalankan perintah `./gradlew assembleDebug` pada setiap *push* dan *pull request* ke branch `main`. Ini memastikan bahwa kode selalu dapat di-*build* dan siap untuk diuji.
