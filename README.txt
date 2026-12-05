Najprosciej (Windows): dwuklik na ZBUDUJ.bat - sam pobierze JDK i Gradle, zbuduje moda i skopiuje do .minecraft\mods.

Wariant A (bez instalowania czegokolwiek): wrzuc caly folder na GitHub (nowe repo), zakladka Actions -> build -> Run workflow.
  Po kilku minutach pobierz artefakt hx-client-jar (w nim hx-client-0.1.0.jar; pomin plik -sources).
Wariant B (lokalnie, JDK 21): gradle wrapper --gradle-version 9.2.1 ; ./gradlew build ; wynik w build/libs/
Do folderu mods: ten jar + Fabric API 0.141.5+1.21.11 + Fabric Loader 0.18.2 lub nowszy.
Komendy w grze: /hx list, /hx toggle <modul>
