# Информационно-справочная система национального архива

Учебный проект на Java 17, Spring Boot, PostgreSQL и Thymeleaf для работы с делами, документами и карточками национального архива.

## Возможности
- Регистрация и авторизация по email/паролю (BCrypt).
- Роли: **ADMIN** (полный доступ и управление пользователями), **ARCHIVIST** (CRUD для дел, документов и карточек), **USER** (просмотр и поиск).
- Поиск и сортировка списков дел, документов и карточек, пагинация.
- Связь документ ↔ карточка ↔ дело с запретом удаления дела, если в нём есть карточки.
- Глобальная обработка ошибок и валидация форм.
- Базовый строгий UI на Bootstrap с фрагментами layout.
- Тестовые данные: 10 пользователей, 20 дел, 40 документов, 40 карточек (см. `schema.sql` и `data.sql`).

## Запуск
1. Поднимите PostgreSQL и создайте базу/пользователя:
   ```sql
   CREATE DATABASE archive_navigator;
   CREATE USER archive_user WITH ENCRYPTED PASSWORD 'archive_password';
   GRANT ALL PRIVILEGES ON DATABASE archive_navigator TO archive_user;
   ```
2. Убедитесь, что настройки подключения соответствуют `src/main/resources/application.yml`.
3. Запустите приложение:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Приложение доступно на `http://localhost:8080`. Администратор создаётся автоматически из свойств `app.admin.*`.

## Тесты
```bash
./mvnw test
```

## Структура
- `schema.sql` и `data.sql` — определение схемы и наполнение тестовыми данными.
- `entity`, `repository`, `service`, `controller`, `security`, `dto`, `mapper` — основные слои приложения.
- `templates` — Thymeleaf (layout + страницы), `static/css` — базовые стили.
