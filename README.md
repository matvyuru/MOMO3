# Библиотека — RESTful веб-сервис

Практическая работа №3. REST API на Spring Boot с поддержкой JSON и XML.

## Технологии

- Spring Boot 3.3.5, Spring MVC, Spring Data JPA, Hibernate
- PostgreSQL
- Jackson XML (`jackson-dataformat-xml`)
- XSLT для отображения XML в браузере

## Задание 1. Выбор технологии

Сравнение JAX-RS и Spring REST:

| Критерий | JAX-RS | Spring REST |
|---|---|---|
| Среда выполнения | Нужен сервер приложений (GlassFish) | Встроенный Tomcat |
| Конфигурация | Вручную | Автоконфигурация Spring Boot |
| XML/JSON | Отдельные провайдеры | Достаточно `jackson-dataformat-xml` |
| Повторное использование | Нельзя переиспользовать проект MOMO2 | Расширение существующего Spring-проекта |

**Выбран Spring REST.** Обоснование: во-первых, Spring REST — это полноценный фреймворк, а JAX-RS — только спецификация, требующая реализации (Jersey/RESTEasy); во-вторых, Spring REST нативно поддерживает DI и бесшовно интегрируется с Spring Data/Security, тогда как JAX-RS требует дополнительной настройки; в-третьих, проект MOMO2 уже на Spring Boot, и Spring REST позволяет расширить его без переписывания сущностей, репозиториев и сервиса.

## REST API

Формат выбирается через `Accept` или `?format=json|xml`.

| Метод | Путь | Описание |
|---|---|---|
| GET | `/api/authors` | Список авторов |
| GET | `/api/authors/{id}` | Автор по ID |
| POST | `/api/authors` | Создать автора |
| PUT | `/api/authors/{id}` | Обновить автора |
| DELETE | `/api/authors/{id}` | Удалить автора |
| GET | `/api/authors/xml` | XML-список с XSL |
| GET | `/api/authors/{id}/xml` | XML-автор с XSL |
| GET | `/api/books` | Список книг |
| GET | `/api/books/{id}` | Книга по ID |
| POST | `/api/books` | Создать книгу |
| PUT | `/api/books/{id}` | Обновить книгу |
| DELETE | `/api/books/{id}` | Удалить книгу |
| GET | `/api/books/xml` | XML-список книг с XSL |
| GET | `/api/books/{id}/xml` | XML-книга с XSL |
| GET | `/api/books/author/{authorId}/xml` | Книги автора с XSL |

## XSL и стили

XSL-шаблоны: `src/main/resources/static/xsl/` (`authors.xsl`, `author.xsl`, `books.xsl`, `book.xsl`).  
CSS: `src/main/resources/static/css/style.css`.

XML-эндпоинты `/xml` добавляют инструкцию `<?xml-stylesheet?>` в начало ответа, поэтому браузер отображает HTML-страницы с навигацией между сущностями.

## Запуск

```bash
mvn spring-boot:run
Приложение: http://localhost:8082/

Примеры для браузера:

http://localhost:8082/api/authors/xml

http://localhost:8082/api/books/xml
