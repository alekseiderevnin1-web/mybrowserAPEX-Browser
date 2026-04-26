#  Apex Browser — Master Development Specification

> **Инструкция**: Используй этот файл как контекст для AI-кодеров (Cursor/Copilot) или как ТЗ для разработки. Строго следуй принципам "Dark Loft" и архитектуре.

---

## 🎯 1. Project Overview

**Apex Browser** — нативный браузер для Android в эстетике **тёмного лофта**.
Это инструментальный продукт: быстрый, приватный, без визуального шума и навязчивых сервисов. Интерфейс знаком пользователю (плитки, табы, меню), но визуальный язык полностью переосмыслен: строгий, матовый, функциональный.

**Ключевые принципы:**
-  **Dark Loft Style**: Атмосфера индустриального минимализма. Нет глянца, градиентов и "пластиковых" эффектов.
- 🔒 **Privacy First**: Локальное хранение данных, прозрачные разрешения, 0 обязательной телеметрии.
-  **Performance**: Быстрый холодный старт (<0.8s), экономия ОЗУ, стабильность на бюджетных устройствах.
- 🧠 **Smart Module**: Опциональный ИИ-чат (DeepSeek) через честную OAuth-интеграцию.
- 🛠 **Tool, Not Portal**: Браузер не удерживает внимание лентами, а даёт доступ к контенту.

---

## 🎨 2. Design System: Dark Loft

### Философия визуала
- **Честность материалов**: Интерфейс ощущается как инструмент. Формы простые, границы чёткие.
- **Функциональный минимализм**: Декор отсутствует. Разделение зон идёт через отступы и контраст, а не через линии.
- **Тактильность**: Анимации короткие (150-200ms), механические. Тактильная отдача (Haptic) на важные действия.

### Цветовая палитра
```yaml
# Base
bg-primary: "#0F0F0F"      # Глубокий матовый чёрный
bg-secondary: "#1A1A1A"    # Панели, карточки
surface: "#141414"         # Ввод, активные поля

# Text
text-primary: "#E6E6E6"    # Основной контент
text-secondary: "#888888"  # Подписи, плейсхолдеры

# Accents (Использовать точечно!)
accent: "#C9A961"          # Латунь/Медь (активные состояния, курсор)
error: "#B85450"           # Ржавчина (ошибки)
success: "#6B8E23"         # Патина (успех/безопасность)
```

### Типографика
- **Заголовки**: `Inter SemiBold`, геометричный, трекинг -0.5.
- **Основной**: `Inter Regular`, высота строки 1.4.
- **Технический**: `JetBrains Mono` (URL, код, логи ИИ).

### UI Правила- Скругления: `12dp` (карточки), `8dp` (кнопки), `0dp` (технические панели).
- Иконки: Линейные, толщина 1.5px, стиль "чертёж".
- Состояния: Hover/Press через изменение `alpha` или лёгкий `scale`, без смены цвета фона.

---

## ⚙️ 3. Core Features (MVP)

### 🌐 Browser Engine
- Движок: `Android WebView` (старт) или `GeckoView` (масштабирование).
- Навигация: Назад/Вперёд/Обновить, индикатор загрузки (тонкая линия).
- Адресная строка: Омнибокс с поддержкой команд (`/tr`, `/save`, `?help`).

###  Tab Management
- Сетка превью (2x2/3x2).
- Группировка табов (цветные рамки).
- Автосохранение сессий (локально).
- Жесты: Свайп для закрытия, долгий тап для меню.

### 📖 Reader Mode
- Автоматическое определение контента.
- Настройки: Шрифт, размер, интервал, тема (Светлая/Тёмная/Сепия).
- Экспорт: PDF/TXT.

### 🔒 Privacy & Security
- Встроенный блокировщик (EasyList + локальные правила).
- Управление куки: Стандарт/Строгий/Инкогнито/Ручной.
- Очистка данных: По времени, по домену, при выходе.
- HTTPS индикатор: Цветовая семантика (Зелёный/Серый/Красный).

---

##  4. AI Module: "CORE"

### Интеграция
- Провайдер: **DeepSeek** (честное указание в UI).
- Авторизация: OAuth 2.0 через WebView/Custom Tabs (Google Login).
- Хранение: `EncryptedSharedPreferences` для токена.
- Запросы: Прямые с устройства (No proxy, No server).

### Интерфейс Чата
- Стиль: Терминал/Консоль.
- Фон: `#0F0F0F`, текст моноширинный.
- Вывод: Потоковый (Streaming/SSE), курсор-блок `_`.
- Команды: `/sum` (кратко), `/translate`, `/explain`, `/code`.
- Контекст: Возможность "скормить" текущую страницу ИИ.

### Настройки AI
- Переключатель: Вкл/Выкл.
- Статус: Подключено/Ошибка/Оффлайн.- Кнопка: "Выйти из аккаунта", "Очистить историю чата".

---

## 🛠 5. Tech Stack & Architecture

### Stack
- **Language**: Kotlin (1.9+).
- **UI**: Jetpack Compose (Material 3 adapted).
- **Architecture**: MVVM + Clean Architecture.
- **Async**: Coroutines + Flow.
- **DI**: Hilt or Koin.
- **Storage**: Room (History/Bookmarks), DataStore (Settings), EncryptedSharedPreferences (Tokens).
- **Network**: OkHttp + Retrofit (for AI API).

### Modules
```text
:app           # Entry point, DI setup
:core          # Domain models, use cases, utils
:browser-engine# WebView wrapper, ad-blocking logic
:ui            # Compose components, theme, navigation
:ai-module     # DeepSeek integration, chat UI, auth flow
:data          # Room, DataStore repositories
```

---

##  6. Development Roadmap

### Phase 1: Foundation (Weeks 1-2)
- [ ] Setup Project Structure & DI.
- [ ] Implement Dark Loft Theme & Typography.
- [ ] Basic WebView Activity (Navigation, URL bar).
- [ ] Tab Manager (Local list, basic UI).

### Phase 2: Core Features (Weeks 3-4)
- [ ] Ad-blocking logic (`shouldInterceptRequest`).
- [ ] Reader Mode implementation.
- [ ] Bookmarks & History (Room DB).
- [ ] Settings Screen (Privacy, Appearance).

### Phase 3: AI & Polish (Weeks 5-6)
- [ ] DeepSeek OAuth Flow.
- [ ] AI Chat UI (Terminal style, Streaming).
- [ ] Context injection (Page text to AI).
- [ ] Haptics, Animations, Edge-to-Edge display.

### Phase 4: Testing & Release (Week 7)
- [ ] Memory profiling, LeakCanary fix.
- [ ] Beta testing (Internal Track).- [ ] Privacy Policy, Store Listing.

---

## 🤖 7. How to Use with AI Agents

**Для Cursor/Copilot:**
1. Открой этот файл в чате как контекст (`@apex_browser_spec.md`).
2. Используй промпты вида:
   > "Implement the Tab Switcher screen using Compose LazyVerticalGrid. Follow Dark Loft design rules: bg-secondary cards, 1px borders, accent close button. Use MVVM."
3. Для AI модуля:
   > "Create the OAuth flow for DeepSeek using Custom Tabs. Store token in EncryptedSharedPreferences. Handle token refresh automatically."

**Правила кода:**
- Никаких `TODO` в продакшн-коде без тикета.
- Все строки в `strings.xml`.
- Ресурсы именовать по префиксу: `ic_apex_...`, `color_apex_...`.
- Комментарии только для сложной логики, не для очевидного.

---

## 📎 Appendix: Assets

- **Icons**: Use generated variants (Peak, Monogram A, Browser-Peak hybrid).
- **Adaptive Icon**: Foreground = Monogram A, Background = `#0F0F0F`.
- **Splash Screen**: Static logo, no animation delay.
