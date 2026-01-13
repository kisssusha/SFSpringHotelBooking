# Hotel Booking Platform

Микросервисная платформа для управления отелями и бронированиями, реализованная на **Spring Boot** и **Spring Cloud** с акцентом на отказоустойчивость, безопасность и корректную работу при параллельных запросах.

Проект построен в виде **многомодульного Gradle‑проекта** и демонстрирует практическое применение микросервисной архитектуры.

---

## Общая архитектура

Система состоит из нескольких независимых сервисов, взаимодействующих через HTTP и Service Discovery.

### Сервисы

|Сервис|Порт|Назначение|
|---|---|---|
|**Eureka Server**|8761|Service Discovery и регистрация сервисов|
|**API Gateway**|8080|Единая точка входа и маршрутизация|
|**Hotel Service**|8081|Управление отелями и номерами|
|**Booking Service**|8082|Пользователи и бронирования|
|**Common Library**|—|Общие DTO, enum’ы и контрактные модели|

---

## Основные возможности

### Пользователь (ROLE_USER)

- Регистрация и авторизация
- Аутентификация на основе **JWT**
- Просмотр списка отелей и доступных номеров
- Создание бронирований
- Автоматический подбор свободного номера
- Просмотр истории бронирований
- Отмена бронирований

### Администратор (ROLE_ADMIN)

- Управление отелями и номерами (CRUD)
- Управление пользователями
- Контроль доступности номеров
- Просмотр статистики использования номеров (`timesBooked`)

---

## Технические решения

### Безопасность

- **Spring Security**
- Stateless‑аутентификация
- JWT‑фильтр с `OncePerRequestFilter`
- Разграничение доступа по ролям
- Swagger и H2 Console открыты явно через security‑конфигурацию

---

### Взаимодействие сервисов

- Сервисы регистрируются в **Eureka**
- Вызовы между сервисами реализованы через REST
- Используется явное подтверждение доступности номера

---

### Надёжность и согласованность данных

- **Идемпотентность** операций подтверждения и освобождения номера
- **Retry‑механизм** с повторными попытками
- **Компенсационные действия** при ошибках
- Корректная обработка частичных сбоев
- Защита от race‑condition при параллельных бронированиях

---

### Работа с БД

- Каждому сервису соответствует**собственная БД**
- Используется**H2 (in‑memory)**для локального запуска

---

### Документация API

- **Springdoc OpenAPI 3**

---

## Swagger UI

После запуска сервисов:
Hotel Service http://localhost:8081/swagger-ui/index.html
Booking Service http://localhost:8082/swagger-ui/index.html

---

## H2 Console

Hotel Service http://localhost:8081/h2-console
Booking Service http://localhost:8082/h2-console

---

## Структура проекта

```
hotel-booking-system/ 
├── build.gradle.kts              # Root Gradle config 
├── settings.gradle.kts           # Модули проекта 
├── eureka-server/ 
├── api-gateway/ 
├── hotel-service/ 
├── booking-service/ 
├── build-logic/ 
└── booking-common/
```

---

## Сборка и запуск (Gradle)

### Требования

- Java 21+
- Gradle Wrapper
---

### Сборка всего проекта

`./gradlew clean build`

---

### Запуск сервисов

Рекомендуемый порядок:

`./gradlew :eureka-server:bootRun
./gradlew :hotel-service:bootRun 
./gradlew :booking-service:bootRun 
./gradlew :api-gateway:bootRun
`

---

## Основные REST‑эндпоинты

### Аутентификация

- `POST /api/user/register`
- `POST /api/user/auth`

---

### Бронирования (USER)

- `POST /api/booking`
- `GET /api/bookings`
- `GET /api/booking/{id}`
- `DELETE /api/booking/{id}`

---

### Отели и номера

- `GET /api/hotels`
- `GET /api/rooms`
- `GET /api/rooms/recommend`

---

### Администрирование (ADMIN)

- `POST /api/hotels`
- `POST /api/rooms`
- `GET /api/user`
- `POST /api/user/{id}`
- `DELETE /api/user/{id}`


---

### Внутренние сервисные операции

- `POST /api/rooms/{id}/confirm-availability`
- `POST /api/rooms/{id}/release`

---

## Тестирование

Проект содержит интеграционные и конкурентные тесты, покрывающие:

- сценарии бронирований,
- параллельные запросы,
- идемпотентность,
- retry и компенсации,
- проверки ролей и безопасности,
- негативные сценарии.

### Запуск тестов

`./gradlew test`

Тесты отдельных сервисов:

`./gradlew :booking-service:test ./gradlew :hotel-service:test`