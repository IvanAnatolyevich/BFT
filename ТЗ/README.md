# School Schedule API

REST API для управления школьными классами, преподавателями и расписанием.

## Технологии

- Java 11
- Spring Boot 2.7.18
- Spring Data JPA
- PostgreSQL
- Maven
- Docker Compose
- springdoc-openapi-ui (Swagger)

## Структура проекта

Основные пакеты:

- `entity` - JPA сущности (`Teacher`, `SchoolClass`, `Schedule`)
- `repository` - репозитории Spring Data
- `service` - бизнес-логика
- `controller` - REST контроллеры
- `dto` - DTO для ответов и ошибок
- `exception` - кастомные исключения и глобальный обработчик
- `config` - конфигурация OpenAPI и ModelMapper
- `util` - маппер DTO и инициализатор тестовых данных

## Запуск через Docker Compose + Maven

1. Поднять PostgreSQL:

```bash
docker-compose up -d
```

2. Запустить приложение:

```bash
mvn spring-boot:run
```

Приложение стартует на `http://localhost:8080`.

## Локальная сборка

```bash
mvn clean install
```

## Конфигурация

Параметры БД настраиваются через `src/main/resources/application.properties`:

- `DB_URL` (по умолчанию `jdbc:postgresql://localhost:5432/school_db`)
- `DB_USERNAME` (по умолчанию `school_user`)
- `DB_PASSWORD` (по умолчанию `school_password`)

При старте автоматически заполняются тестовые данные (учителя, классы, расписание на понедельник и среду).

## Swagger / OpenAPI

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api-docs`

## Эндпоинты

### 1) Получить преподавателей (с пагинацией)

`GET /api/teachers?page=0&size=10`

```bash
curl "http://localhost:8080/api/teachers?page=0&size=10"
```

### 2) Получить классы (с пагинацией)

`GET /api/classes?page=0&size=10`

```bash
curl "http://localhost:8080/api/classes?page=0&size=10"
```

### 3) Получить расписание класса на дату

`GET /api/classes/{id}/schedule?date=2024-01-15`

```bash
curl "http://localhost:8080/api/classes/1/schedule?date=2024-01-15"
```

Дата используется для вычисления дня недели (`DayOfWeek`) и выборки занятий соответствующего класса.

## Обработка ошибок

- `404 Not Found` - класс не найден
- `400 Bad Request` - неверный формат даты или невалидные параметры запроса
- `409 Conflict` - конфликт данных (например, нарушение ограничений БД)
- `500 Internal Server Error` - внутренняя ошибка сервера
