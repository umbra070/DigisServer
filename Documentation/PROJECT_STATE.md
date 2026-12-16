# DigisServer — текущее состояние проекта

## Назначение
DigisServer — серверное приложение на Spring Boot для чтения объектов из Active Directory (LDAP), сохранения их в локальную БД и выдачи данных через REST API.

Текущая реализация покрывает:
- пользователей AD (`AdUser` / `UserEntity` / `ad_users`);
- компьютеры AD (`AdComputer` / `ComputerEntity` / `ad_computers`);
- ручную синхронизацию (full/delta) пользователей и компьютеров;
- поиск пользователей и компьютеров в AD и в локальной БД через REST.

Модели/репозитории для контактов, групп и принтеров присутствуют в `ad-connector`, но отдельные REST/DB-сервисы и таблицы для них в текущем состоянии не реализованы.

## Стек
- Java 17
- Spring Boot 3.2.0 (Web, Validation, Data JPA, LDAP)
- PostgreSQL (основная БД)
- H2 (тесты)
- Flyway (миграции БД)
- Maven (multi-module)
- Lombok
- springdoc-openapi (зависимость подключена)

## Структура модулей
- `ad-connector` — модели AD, LDAP-репозитории/маппинг, чтение из AD (`AdReader`), утилиты преобразования бинарных атрибутов.
- `persistence-core` — JPA-сущности и Spring Data репозитории.
- `business-logic` — DTO, мапперы, сервисы чтения из AD/БД, сервисы синхронизации.
- `rest-api` — REST-контроллеры, DTO запросов, обработчик ошибок, конфигурация приложения, Flyway-миграции.

## Ключевая модель данных (важно)
Бинарные атрибуты Active Directory хранятся как `byte[]` в моделях/сущностях/БД и преобразуются в человекочитаемые строки только на уровне REST DTO.

### Пользователь
`byte[]` (AD/Entity/DB): `objectGuid` (`object_guid`), `objectSid` (`object_sid`), `msExchArchiveGUID`, `msExchMailboxGuid`, `msExchBlockedSendersHash`, `msExchSafeRecipientsHash`, `msExchSafeSenderHash`, `msExchSafeSendersHash`.

### Компьютер
`byte[]` (AD/Entity/DB): `objectGUID` (`object_guid`), `objectSid` (`object_sid`).

### Правила преобразования в DTO
Преобразование выполняется в `UserMapper` / `ComputerMapper` через `AdBinaryUtils.toText(...)`:
- `objectGUID/objectGuid` -> GUID строка вида `xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx` (AD mixed-endian порядок байт).
- `objectSid` -> строка SID вида `S-1-5-...`.
- Прочие бинарные атрибуты -> Base64 (если значение непустое).

Обратное преобразование строковых идентификаторов из запросов в `byte[]` для поиска в БД выполняется через:
- `ObjectGuidUtils.toBytes(String)` (валидация формата GUID);
- `SidUtils.parse(String)` (валидация формата SID).

## Архитектура потока данных
### Поиск
1. REST-контроллер принимает DTO запроса (`@PostMapping` + `@RequestBody` + `@Valid`).
2. Сервис обращается к AD (`AdReader`) или к JPA-репозиторию.
3. `UserMapper`/`ComputerMapper` преобразует модель/сущность в DTO.
4. Контроллер возвращает `200 OK` с DTO/списком DTO или `404 Not Found`.

### Синхронизация
1. `UserSyncService` / `ComputerSyncService` читает объекты из AD через `AdReader`.
2. Маппер преобразует AD-модель в JPA-сущность (`toEntity`), выставляет `syncedAt`.
3. Сущность сохраняется через Spring Data repository.
4. Состояние синхронизации хранится в `sync_state` (`entity_type`, `last_usn`, `last_sync_at`).
5. Delta-sync использует `uSNChanged > lastUsn` и дополнительно обрабатывает удалённые объекты из контейнера `Deleted Objects` (помечает `isDeleted=true`).

## REST API (текущее состояние)
Базовые префиксы:
- `/api/users`
- `/api/computers`
- `/api/sync`

### Пользователи (`UserController`)
- `POST /api/users/search/ad/guid` — поиск пользователя в AD по `objectGuid`.
- `POST /api/users/search/db/guid` — поиск пользователя в БД по `objectGuid`.
- `POST /api/users/search/ad/sid` — поиск пользователя в AD по `objectSid`.
- `POST /api/users/search/db/sid` — поиск пользователя в БД по `objectSid`.
- `POST /api/users/search/ad/phone` — поиск пользователей в AD по добавочному номеру (`telephoneNumber`), возвращает список.
- `POST /api/users/search/db/phone` — поиск пользователей в БД по добавочному номеру, возвращает список.
- `POST /api/users/search/ad/mail` — поиск пользователя в AD по `mail`.
- `POST /api/users/search/db/mail` — поиск пользователя в БД по `mail`.
- `POST /api/users/search/ad/samaccount` — поиск пользователя в AD по `sAMAccountName`.
- `POST /api/users/search/db/samaccount` — поиск пользователя в БД по `sAMAccountName`.

### Компьютеры (`ComputerController`)
- `POST /api/computers/search/ad/cn` — поиск компьютера в AD по `cn`.
- `POST /api/computers/search/db/cn` — поиск компьютера в БД по `cn`.
- `POST /api/computers/search/ad/object_sid` — поиск компьютера в AD по `objectSid`.
- `POST /api/computers/search/db/object_sid` — поиск компьютера в БД по `objectSid`.
- `POST /api/computers/search/ad/object_guid` — поиск компьютера в AD по `objectGUID`.
- `POST /api/computers/search/db/object_guid` — поиск компьютера в БД по `objectGUID`.

### Синхронизация (`SyncController`)
- `POST /api/sync/users/full` — полная синхронизация пользователей.
- `POST /api/sync/users/delta` — дельта-синхронизация пользователей.
- `POST /api/sync/user/manual/update/from_ad/object_guid` — обновить пользователя в БД данными из AD.
- `POST /api/sync/user/manual/add/from_ad/object_guid` — добавить пользователя из AD в БД.
- `POST /api/sync/computers/full` — полная синхронизация компьютеров.
- `POST /api/sync/computer/delta` — дельта-синхронизация компьютеров (существующий путь в коде).
- `POST /api/sync/Computer/manual/update/from_ad/object_guid` — обновить компьютер в БД данными из AD (существующий путь в коде).
- `POST /api/sync/computer/manual/add/from_ad/object_guid` — добавить компьютер из AD в БД.

### Контракты запросов (DTO)
- `GuidDto`: `{ "objectGuid": "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx" }`
- `SidDto`: `{ "objectSid": "S-1-5-..." }`
- `CnDto`: `{ "cn": "PC-NAME" }`
- `MailDto`: `{ "mail": "user@example.com" }`
- `UsernameDto`: `{ "username": "samaccount" }`
- `ExtensionPhoneNumberDto`: `{ "phoneNumber": "1234" }`

Все поля в DTO запросов обязательны (`@NotBlank`), контроллеры используют `@Valid`.

### Ответы и ошибки
- `200 OK` — найден объект/список или выполнена операция синхронизации.
- `404 Not Found` — объект не найден (для search-эндпоинтов).
- `400 Bad Request` — сейчас обрабатывается только `IllegalArgumentException` (`RestExceptionHandler`), например невалидный GUID/SID.

Примечание: ошибки валидации `@Valid` (`MethodArgumentNotValidException`) и `RuntimeException` из сервисов синхронизации пока не нормализуются в единый формат `ProblemDetail`.

## Конфигурация
Файл: `rest-api/src/main/resources/application.properties`.

Основные параметры:
- LDAP: `spring.ldap.urls`, `spring.ldap.base`, `spring.ldap.username`, `spring.ldap.password`
- Бинарные LDAP-атрибуты: `spring.ldap.base-environment.java.naming.ldap.attributes.binary=...` (включает GUID/SID и Exchange hash/GUID поля)
- PostgreSQL: `spring.datasource.url`, `spring.datasource.username`, `spring.datasource.password`
- JPA: `spring.jpa.hibernate.ddl-auto=validate`, `spring.jpa.open-in-view=false`
- Flyway: `spring.flyway.enabled=true`, `spring.flyway.locations=classpath:db/migration/common,classpath:db/migration/postgresql`

Тестовый профиль (`rest-api/src/test/resources/application.properties`) использует H2 и `classpath:db/migration/common,classpath:db/migration/h2`.

## Миграции БД
### Общие
- `common/V1__init_schema.sql` — базовые таблицы (`sync_state`, `ad_users`).

### PostgreSQL
- `V2__lowercase_mail_index.sql` — индекс по lower(mail).
- `V3__add_missing_ad_user_columns.sql` — добавление недостающих колонок в `ad_users` (идемпотентно).
- `V4__change_column_type.sql` — подготовка пользовательских hash-колонок (очистка значений, перевод в `BYTEA` через `USING NULL` для конкретных полей).
- `V5__binary_columns_to_bytea.sql` — перевод бинарных колонок пользователей в `BYTEA`.
- `V6__create_ad_computers_table.sql` — создание `ad_computers` (исходная версия, сохранена без изменения checksum).
- `V7__change_column_type_to_bytea_in_ad_computers.sql` — перевод `object_guid/object_sid` в `BYTEA` (через `USING NULL`).
- `V8__add_missing_is_deleted_column.sql` — добавление `is_deleted`.
- `V9__align_ad_computers_columns.sql` — выравнивание ограничений (`is_deleted` default/not null, `synced_at` not null).

### H2 (для тестов)
- `V2`-`V5` — эквиваленты пользовательских миграций для H2.
- `V6`-`V9` — эквиваленты миграций компьютеров для H2 (с учётом синтаксиса H2: `VARBINARY`, `... ARRAY`).

## Сборка и тесты
Из корня проекта (Windows, пример с JDK 17):

```powershell
$env:JAVA_HOME='C:\Users\dima\.jdks\ms-17.0.21.0.2'
.\mvnw.cmd -B -ntp clean test
.\mvnw.cmd -B -ntp -q -DskipTests package
```

## Известные ограничения / технические заметки
- В `SyncController` есть несогласованность нейминга путей (`/computers/full` vs `/computer/delta`, регистр `Computer` в одном пути) — оставлено как текущее API-поведение.
- `UserSyncService`/`ComputerSyncService` используют `RuntimeException` для кейса "не найдено".
- `RestExceptionHandler` обрабатывает только `IllegalArgumentException`; валидационные ошибки и not-found из sync-сервисов не маппятся централизованно.
- Для компьютеров нет отдельных unit/integration тестов маппера/сервисов/контроллеров (есть общий контекстный тест).
- `AdReader` содержит большой набор методов чтения для разных AD-объектов; для части сущностей (группы/контакты/принтеры) в БД/REST слоях пока нет полного сквозного контура.
- В среде Windows консольный вывод может искажать кириллицу (отображение), но исходники/миграции должны оставаться в UTF-8.

## Документация API
- Подробная статическая спецификация: `Documentation/openapi.yaml`
- При запущенном приложении (если включён springdoc) также доступны стандартные endpoints springdoc/swagger-ui.
