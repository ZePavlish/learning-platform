# Learning Platform 🎓

**Учебная платформа на Spring Boot с курсами, модулями, уроками, заданиями и тестами**

---

## Требования

- **JDK 17+**
- **Maven 3.9+**
- **H2 Database**

---

## Запуск

```mvn spring-boot:run ```

# Доступ после запуска

Главная страница: http://localhost:8080

H2 Console (база данных): http://localhost:8080/h2-console

REST API: http://localhost:8080/api/...

Тестовые endpoints: http://localhost:8080/api/simple/...

---

# REST API

## Пользователи

- GET /api/users - получить всех пользователей

- POST /api/users - создать пользователя

- GET /api/users/{id} - получить пользователя по ID

## Курсы

- GET /api/courses - получить все курсы

- POST /api/courses - создать курс

- GET /api/courses/{id} - получить курс по ID

## Записи на курсы

- POST /api/courses/{courseId}/enroll/{studentId} - записать студента на курс

- GET /api/enrollments/student/{studentId} - получить записи студента

---

# Тестирование

Используется H2 in-memory database для тестов:

```mvn test```

# Технологии

- Spring Boot 3

- Spring Data JPA

- Hibernate

- H2 Database
