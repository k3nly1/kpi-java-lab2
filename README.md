# Лабораторна робота №2. Gradle та Java Collections Framework

Менеджер історії дій з обмеженням ємності на основі `java.util.Deque`.
Збірка на Gradle, залежності керуються через Version Catalog (`gradle/libs.versions.toml`).

## Варіант

Номер залікової книжки N = 10, V = N mod 3 = 10 mod 3 = **1**.

## Структура

`ua.kpi.comsys.collections.ActionHistoryManager`:

- `performAction` додає дію, при переповненні видаляється найстаріша
- `undo` повертає та видаляє найновішу дію
- `peekRecentAction` повертає найновішу дію без видалення
- `getHistory` повертає копію історії від найновішої до найстарішої
- `getHistorySize`, `clear`

## Збірка та запуск тестів

Потрібен JDK 21.

```
./gradlew build
./gradlew test
```
