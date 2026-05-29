# Лабораторная работа № 8
## «Работа с XML, JSON, HTML и Excel»

**Автор:** Козырин Дмитрий Алексеевич
**Дисциплина:** Java, магистратура Сбер
**Дата:** 2026

---

## 1. Цель работы

Получить навыки парсинга и генерации структурированных данных в форматах
XML, JSON, HTML и Excel с использованием стандартных и сторонних библиотек
Java.

## 2. Описание

В работе рассматриваются четыре распространённых формата обмена данными:

- **XML** - иерархический, строгий, с поддержкой схем (XSD). Парсинг через
  стандартный `javax.xml.parsers` (JAXP) и DOM-модель.
- **JSON** - лёгкий, читаемый, основанный на синтаксисе JavaScript. Парсинг
  через библиотеку `org.json.simple`.
- **HTML** - формат веб-страниц. Парсинг через `Jsoup` с CSS-селекторами.
- **Excel (XLSX)** - табличный формат Microsoft Office. Работа через
  Apache POI и модель `XSSFWorkbook`.

Доменная модель - «Список книг» (вариант 1 из методички). Для каждого
формата реализованы: создание, чтение, поиск, добавление и удаление по
критерию. Решены две задачи Timus.

## 3. Описание задач

### Примеры

| Формат | Создание | Чтение |
|--------|----------|--------|
| XML | [examples/XmlCreate.java](examples/XmlCreate.java) | [examples/XmlRead.java](examples/XmlRead.java) |
| JSON | [examples/JsonCreate.java](examples/JsonCreate.java) | [examples/JsonRead.java](examples/JsonRead.java) |
| HTML | [examples/HtmlLinks.java](examples/HtmlLinks.java) (ссылки) | [examples/HtmlNews.java](examples/HtmlNews.java) (новости) |
| Excel | [examples/ExcelCreate.java](examples/ExcelCreate.java) | [examples/ExcelRead.java](examples/ExcelRead.java) |

Для HTML вместо сетевого запроса парсится встроенный HTML - это убирает
зависимость от внешних сайтов. Для подключения к URL достаточно заменить
`Jsoup.parse(html)` на `Jsoup.connect(url).get()`.

### Доработка XML-парсера (вариант 1 - список книг)

**XmlAddBook.** Добавляет новую `<book>` в существующий `library.xml`.
Три строки на `stdin`: `title`, `author`, `year`. По умолчанию -
«Сильмариллион / Дж. Р. Р. Толкин / 1977». Используется `DocumentBuilder`
для парсинга, `createElement` + `appendChild` для добавления, `Transformer`
для сохранения. См. [tasks/XmlAddBook.java](tasks/XmlAddBook.java).

**XmlSearchBook.** Поиск книг по автору или году через Stream API над
`NodeList`. См. [tasks/XmlSearchBook.java](tasks/XmlSearchBook.java).

```java
List<Element> found = nodes.stream()
    .filter(n -> n.getNodeType() == Node.ELEMENT_NODE)
    .map(n -> (Element) n)
    .filter(e -> text(e, "author").equalsIgnoreCase(query)
              || text(e, "year").equals(query))
    .collect(Collectors.toList());
```

**XmlDeleteBook.** Удаление книги по названию через
`parent.removeChild(bookElement)`.
См. [tasks/XmlDeleteBook.java](tasks/XmlDeleteBook.java).

### Доработка JSON-парсера

**JsonAddBook.** Загружает `library.json`, добавляет в массив `books`
новый `JSONObject`, сохраняет файл.
См. [tasks/JsonAddBook.java](tasks/JsonAddBook.java).

**JsonSearchBook.** Поиск по автору через `JSONArray.stream().filter`:

```java
raw.stream()
   .filter(b -> b instanceof JSONObject)
   .map(b -> (JSONObject) b)
   .filter(b -> author.equalsIgnoreCase(String.valueOf(b.get("author"))))
   .forEach(b -> System.out.println("• " + b.get("title") + " (" + b.get("year") + ")"));
```

См. [tasks/JsonSearchBook.java](tasks/JsonSearchBook.java).

**JsonDeleteBook.** Удаление через `Iterator.remove()` - корректный способ
изменять коллекцию во время обхода.
См. [tasks/JsonDeleteBook.java](tasks/JsonDeleteBook.java).

### Доработка HTML-парсера

**HtmlSaveNews.** Парсит блок новостей и сохраняет результат в файл
`news.txt`. Реализован цикл повторных попыток (до 3 раз) с понятным
сообщением об ошибке.
См. [tasks/HtmlSaveNews.java](tasks/HtmlSaveNews.java).

### Доработка Excel-парсера

**ExcelSafeRead.** Структурированная обработка ошибок:
- если файла нет - создать демонстрационный;
- если запрошенного листа нет - вывести список доступных;
- если файл повреждён - рекомендация по исправлению.
См. [tasks/ExcelSafeRead.java](tasks/ExcelSafeRead.java).

## 4. Описание задач с Timus

**Timus 1601. Anti-CAPS.** Дан текст. Строки, состоящие из заглавных
букв, привести к нижнему регистру; остальное оставить как есть.
Реализована построчная обработка с проверкой по регулярному выражению.
См. [timus/T1601.java](timus/T1601.java).

**Timus 2056. Scholarship.** Студент сдал 5 экзаменов, оценки в первой
строке через пробел. Правила:
- все 5 = отлично → `Lyalya`;
- есть 3 или ниже → `None`;
- иначе → `Studentik`.
См. [timus/T2056.java](timus/T2056.java).

## 5. Ответы на вопросы

### 5.1. DOM vs SAX vs StAX
- **DOM** строит **всё** дерево в памяти. Удобно для случайного доступа
  и модификации; плохо для больших файлов.
- **SAX** - событийный (push) парсер: вызывает обработчик при каждом
  открытии/закрытии тега. Малый расход памяти, но сложнее код.
- **StAX** - потоковый (pull) парсер: программа сама запрашивает
  следующее событие. Компромисс между удобством и памятью.

### 5.2. Чем JSON удобнее XML?
- Меньше синтаксического «шума» (нет закрывающих тегов).
- Прямое соответствие типам JS (объект, массив, число, строка, bool, null).
- Меньше размер по сравнению с XML той же структуры.
- Проще читать человеку.
Минусы JSON: нет схем «из коробки» (есть JSON Schema, но не так
стандартна, как XSD), нет комментариев, нет namespaces.

### 5.3. Какие библиотеки JSON есть в Java?
- **`org.json.simple`** - минимальная, без типобезопасности.
- **Jackson** - де-факто стандарт, очень быстрая, мощная (`ObjectMapper`,
  трансформации, аннотации).
- **Gson (Google)** - простая, удобный API через `Gson().fromJson`.
- **`javax.json`** (JSR 374) - стандартный JSON-P в Java EE.

### 5.4. Почему JSoup называется так?
Аналог `BeautifulSoup` (Python) - терпимо парсит «битый» HTML, как это
делает браузер. Поддерживает CSS-селекторы (`a[href]`, `div.news > .item`),
обход DOM, манипуляцию, sanitization.

### 5.5. CSS-селекторы JSoup
- `tag` - все элементы тега;
- `#id` - по id;
- `.class` - по классу;
- `tag[attr]` - с атрибутом;
- `tag[attr=value]` - точное соответствие атрибута;
- `a > b` - прямой потомок;
- `a b` - потомок любого уровня;
- `:first-child`, `:nth-of-type(n)` - позиционные.

### 5.6. HSSF vs XSSF в Apache POI
- **HSSF** - старый формат `.xls` (Excel 97–2003), бинарный.
- **XSSF** - формат `.xlsx` (Excel 2007+), на ZIP + XML.
- **SXSSF** - streaming-вариант XSSF: для записи больших файлов с
  ограничением памяти; хранит только последние N строк в памяти.

### 5.7. Что такое XPath?
Язык запросов к XML-документу. Позволяет находить узлы по пути:
- `//book` - все `<book>`;
- `//book[author='Лев Толстой']` - с фильтром;
- `/library/book[1]/title/text()` - текст конкретного узла.
В Java - `javax.xml.xpath.XPath`.

### 5.8. Что такое `JAXB`?
Java Architecture for XML Binding - генерация Java-классов из XSD и
обратно (objects ↔ XML). С Java 9 вынесена из стандартной библиотеки в
отдельный модуль `jakarta.xml.bind`.

### 5.9. Чем `Jsoup.parse(html)` отличается от `Jsoup.connect(url).get()`?
- `parse(html)` - парсит готовую строку HTML, без сети. Полезно для
  тестов и парсинга сохранённых страниц.
- `connect(url).get()` - выполняет HTTP-запрос (можно настроить User-Agent,
  cookies, таймаут), парсит ответ. Бросает `IOException` при сетевых
  ошибках.

### 5.10. Чем `XSSFWorkbook` отличается от `Workbook`?
`Workbook` - интерфейс. `XSSFWorkbook` - реализация для `.xlsx`,
`HSSFWorkbook` - для `.xls`, `SXSSFWorkbook` - streaming для `.xlsx`.
Метод `WorkbookFactory.create(file)` сам определяет формат и возвращает
нужную реализацию.

## 6. Вывод

Освоены четыре распространённых формата обмена данными в Java:
- **XML** - через стандартный DOM-парсер `javax.xml.parsers`;
- **JSON** - через лёгкую библиотеку `org.json.simple`;
- **HTML** - через Jsoup и CSS-селекторы;
- **Excel** - через Apache POI и модель `XSSFWorkbook`.

Для доменной модели «Список книг» (вариант 1) реализованы операции
create / read / search / add / delete. HTML-парсер дополнен ретраями и
сохранением результата, Excel-парсер - структурированной обработкой
ошибок. Две задачи Timus решены.

---

## Веб-окружение

Все восемь лабораторных работ объединены в единый веб-стенд на Spring Boot 3.
Запуск:

```bash
docker compose up --build
# открыть http://localhost:8080
```

Каждое задание выполняется на сервере по нажатию кнопки в браузере;
stdin/stdout проксируются через REST API (`GET /api/tasks`, `POST /api/run`).
Каждая лабораторная имеет встроенный отчёт, доступный по кнопке
«отчёт ↗» на карточке.
