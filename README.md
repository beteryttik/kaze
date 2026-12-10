# Kaze Client 1.21.11 (Fabric)

Клиентский мод: 73 модуля (6 килл-эффектов как отдельные модули), 34 косметики,
меню в стиле карточек (MODS / SETTINGS / COSMETICS / CONFIGS), HUD-конструктор,
анимации интерфейса. Символ проекта — сакура.

## Сборка
1. Поставь JDK 21.
2. `gradle wrapper --gradle-version 8.10` (или скачай gradle) затем `gradle build`.
3. Готовый jar появится в `build/libs/kaze-client-1.0.0+1.21.11.jar`.
4. Версии yarn/fabric-api в gradle.properties сверь на fabricmc.net/develop.

## Фон главного меню
Положи свою картинку в `src/main/resources/assets/kaze/textures/gui/background.png`
(или в `config/kaze/background.png` после запуска — подхватится оттуда).
Стоковый placeholder уже в ассетах, свой арт с Pinterest вкладывать не стал —
проверь лицензию или сгенерируй свой в том же стиле.
