GOOSE MOD (gęś) - NeoForge 1.21.1
=================================

JAK ZROBIĆ PLIK .JAR (bez instalowania Javy i Gradle) - przez GitHub
1. Załóż darmowe konto na github.com i utwórz nowe repozytorium (New repository).
2. Rozpakuj ten zip. Wejdź do repozytorium -> "Add file" -> "Upload files".
3. Przeciągnij całą ZAWARTOŚĆ folderu goosemod (build.gradle, src, .github itd.).
   Uwaga: folder ".github" bywa ukryty (na Macu: Cmd+Shift+. pokazuje ukryte pliki).
   Jeśli się nie wgra: "Add file" -> "Create new file", wpisz nazwę
   .github/workflows/build.yml i wklej zawartość pliku build.yml z tego zip-a.
4. Kliknij "Commit changes". Wejdź w zakładkę "Actions" i poczekaj kilka minut
   (zielony znaczek = gotowe).
5. Otwórz ukończone uruchomienie (Build mod) i na dole, w sekcji "Artifacts",
   pobierz "goosemod-jar". W środku jest goosemod-1.0.0.jar.

JAK WYPRÓBOWAĆ
1. Zainstaluj NeoForge 1.21.1 (neoforged.net), uruchom grę raz.
2. Wrzuć goosemod-1.0.0.jar do folderu mods (Windows: %appdata%\.minecraft\mods).
3. Uruchom profil NeoForge 1.21.1.
4. Nowy świat -> tryb PRZETRWANIA (w kreatywnym gęś nie atakuje) lub kreatywny do podglądu.
   Gęś: /summon goosemod:goose  albo jajko przyzywające w kreatywnym ekwipunku.
5. Uderz gęś - ruszy za Tobą i zada 6 HP (3 serca). Bez uderzenia jest spokojna.

USTAWIENIA DO ZMIANY (plik GooseEntity.java, na górze)
BASE_SPEED, CALM_MULTIPLIER, ANGRY_MULTIPLIER, ATTACK_DAMAGE, MAX_HEALTH
