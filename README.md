# Автотесты для Wikipedia Android-приложения

## 📋 Описание проекта
Автоматизированные тесты для мобильного приложения Wikipedia на Android с использованием Appium, Java и TestNG.

## 🚀 Предварительные требования

### Установленное ПО:

1. **Android Studio** с Android SDK
   - Рекомендуемая версия SDK: **API 30 (Android 11.0)**
   - Убедитесь, что установлены:
      - Android SDK Platform
      - Android SDK Build-Tools
      - Android Emulator
      - System Images для эмулятора

2. **Appium Server**
   - Версия: **2.x** (рекомендуется 2.0+)
   - Установка:
     ```bash
     npm install -g appium
     npm install -g appium-doctor
     ```

3. **Appium Drivers & Plugins**
   ```bash
   # Установка UiAutomator2 драйвера
   appium driver install uiautomator2
   
   # Установка плагинов
   appium plugin install images
   appium plugin install execute-driver

### Настройка эмулятора:
1. Создайте виртуальное устройство в Android Studio
2. Установите приложение Wikipedia:
   ```bash
   adb install wikipedia.apk

### Убедитесь, что Appium сервер запущен:

appium

### Запуск всех тестов:

mvn clean test

### Генерация отчета Allure:

mvn allure:serve

### В /screenshots/ есть скрины выполнения