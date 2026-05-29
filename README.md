# JavaSber · лабораторный стенд

Веб-окружение для запуска лабораторных работ № 1–8 магистратуры Сбер.
Каждое задание (пример из методички, задание для самостоятельной работы,
задача с Timus) — это отдельный Java-класс с `main(...)`, запускается
по нажатию кнопки в браузере; stdin/stdout прокидываются через REST.

## Стек

- Java 17, Spring Boot 3.3
- Apache POI · Jsoup · json-simple
- vanilla HTML/CSS/JS (без фреймворков)
- Docker, docker-compose

## Запуск

### Docker (рекомендуется)

```bash
docker compose up --build
```

Откройте http://localhost:8080

### Локально

```bash
mvn -DskipTests package
java -jar target/javasber.jar
```

## API

| Метод | Путь          | Описание                                      |
|-------|---------------|-----------------------------------------------|
| GET   | `/api/tasks`  | Список лабораторных и заданий                 |
| POST  | `/api/run`    | Запустить задание. Body: `{id, stdin}`        |

## Структура

```
src/main/java/com/example/javasber/
  lw1..lw8/
    examples/   — примеры из методички
    tasks/      — задания для самостоятельной работы
    timus/      — две задачи с acm.timus.ru на каждую ЛР
  web/          — Spring Boot, REST, registry, runner
src/main/resources/
  static/       — index.html, styles.css, app.js
```

Покрытие:
- **ЛР 1** Hello-задачи, ввод/вывод
- **ЛР 2** массивы, условные конструкции
- **ЛР 3** коллекции, рекурсия, бенчмарк
- **ЛР 4** наследование, иерархия исключений
- **ЛР 5** Stream API, λ-выражения
- **ЛР 6** многопоточность
- **ЛР 7** файловый ввод/вывод, сериализация
- **ЛР 8** XML, JSON, HTML (Jsoup), Excel (POI)

## Особенности

- Запуск `main()` происходит в одном потоке-исполнителе через
  reflection с подменой `System.in`/`System.out`/`System.err` и
  глобальной синхронизацией.
- Таймаут одного запуска — 15 сек (`javasber.run-timeout-ms`).
- Файлы создаются в `/tmp/javasber` (контейнер) или `./.workdir` (локально),
  настройка через `javasber.workdir` / `JAVASBER_WORKDIR`.
- Сетевые задания (HTML-парсер) парсят встроенный пример HTML для
  воспроизводимости без интернета.
