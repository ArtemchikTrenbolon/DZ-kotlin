# Решение проблемы с Java

## Проблема
Ошибка `Unsupported class file major version 65` означает, что у вас установлена Java 21, но Gradle 8.0 не поддерживает эту версию.

## Решения

### Вариант 1: Установить Java 17 (Рекомендуется)
1. Скачайте Java 17 с официального сайта Oracle или используйте OpenJDK
2. Установите Java 17
3. В Android Studio перейдите в File → Project Structure → SDK Location
4. Установите путь к Java 17 в поле "Gradle JDK"

### Вариант 2: Использовать Java 8 (Уже настроено в проекте)
Проект уже настроен на использование Java 8, что должно решить проблему совместимости.

### Вариант 3: Обновить Gradle (Уже сделано)
Мы обновили Gradle до версии 8.2, которая поддерживает более новые версии Java.

## Проверка версии Java
Выполните в командной строке:
```bash
java -version
```

Должно показать версию Java 8, 11, 17 или 21.

## Настройка в Android Studio
1. File → Settings → Build, Execution, Deployment → Build Tools → Gradle
2. В поле "Gradle JDK" выберите Java 17 или Java 8
3. Нажмите "Apply" и "OK"
4. Синхронизируйте проект (Sync Now)

## Альтернативное решение
Если проблемы продолжаются, попробуйте:
1. Очистить кэш Gradle: File → Invalidate Caches and Restart
2. Удалить папку `.gradle` в домашней директории
3. Перезапустить Android Studio
