# Spring Boot Warehouse (Склад)

REST API сервис для управления складским учетом на базе **Spring Boot**, построенный с использованием Maven / Gradle. Для сборки и запуска требуется **Java 17** или новее.

## ?? Запуск приложения локально

1. **Клонируйте репозиторий:**
   ```bash
   git clone https://github.com
   cd spring-boot-warehouse
   ```

2. **Запустите сервер через терминал:**
   * Если используется **Maven**:
     ```bash
     ./mvnw spring-boot:run
     ```
   * Если используется **Gradle**:
     ```bash
     ./gradlew bootRun
     ```

3. **Проверьте работу:**
   По умолчанию приложение доступно по адресу `http://localhost:8080` *(или укажите актуальный порт, если меняли его в `application.properties`)*.

## ?? Конфигурация базы данных

* **По умолчанию (H2):** Приложение использует встроенную базу данных в памяти (H2), которая автоматически заполняется тестовыми данными при старте. Консоль базы доступна по адресу `http://localhost:8080/h2-console` (URL вида `jdbc:h2:mem:<uuid>` выводится в лог при запуске).
* **MySQL / PostgreSQL:** Поддерживается переключение на внешние БД через профили Spring (`spring.profiles.active=mysql` или `spring.profiles.active=postgres`). Контейнеры можно поднять с помощью файла `docker-compose.yml`:
  ```bash
  docker compose up mysql
  # или
  docker compose up postgres
  ```

## ?? Основные эндпоинты (для тестирования в Postman)

| Метод | URL | Описание |
| :--- | :--- | :--- |
| `GET` | `/api/items` | Получить список всех товаров на складе |
| `GET` | `/api/items/{id}` | Получить данные о товаре по ID |
| `POST` | `/api/items` | Добавить новый товар на склад |
| `PUT` | `/api/items/{id}` | Обновить остатки или параметры товара |
| `DELETE` | `/api/items/{id}` | Удалить товар со склада |

## ?? Сборка Docker-образа
При наличии запущенного Docker-демона можно собрать образ приложения стандартным плагином Spring Boot:
```bash
./mvnw spring-boot:build-image
```