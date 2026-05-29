# Лабораторная работа № 7
## «Система ввода/вывода в Java. Работа с файлами»

**Автор:** Козырин Дмитрий Алексеевич
**Дисциплина:** Java, магистратура Сбер
**Дата:** 2026

---

## 1. Цель работы

Получить навыки работы с каталогами и файлами операционной системы, а
также с классами ввода/вывода стандартной библиотеки Java - байтовыми и
символьными потоками, буферизацией и сериализацией.

## 2. Описание

Java I/O разделяет потоки на **байтовые** (`InputStream`/`OutputStream`)
и **символьные** (`Reader`/`Writer`); первые работают с произвольными
данными, вторые - с текстом в указанной кодировке. Между ними действуют
адаптеры `InputStreamReader`/`OutputStreamWriter`. Буферизованные
обёртки (`BufferedReader`/`BufferedWriter`) сокращают число системных
вызовов и значительно ускоряют построчное чтение/запись. `PrintWriter`
добавляет удобный `print/println/printf`. Сериализация через
`ObjectOutputStream`/`ObjectInputStream` сохраняет состояние объекта
в бинарном виде.

В работе воспроизведены семь примеров методички (по одной идиоме каждый),
выполнены шесть самостоятельных заданий (счётчик строк, копия, размер,
поиск слова, запись текста, сериализация `Book`) и решены две задачи
Timus.

## 3. Описание задач

### Примеры

| № | Тема | Файл |
|---|------|------|
| 1.1 | Работа с `File`: создание/удаление папки и файла | [examples/Example1.java](examples/Example1.java) |
| 1.2 | Байтовый ввод/вывод (`FileInputStream`/`FileOutputStream`) | [examples/Example2.java](examples/Example2.java) |
| 1.3 | Символьный ввод/вывод (`FileReader`/`FileWriter`) | [examples/Example3.java](examples/Example3.java) |
| 1.4 | Буферизация (`BufferedReader`/`BufferedWriter`) | [examples/Example4.java](examples/Example4.java) |
| 1.5 | Адаптеры + UTF-8 + перевод в верхний регистр | [examples/Example5.java](examples/Example5.java) |
| 1.6 | `PrintWriter` для удобной записи | [examples/Example6.java](examples/Example6.java) |
| 1.7 | Сериализация `Person` | [examples/Example7.java](examples/Example7.java) |

Все примеры пишут и удаляют файлы в общем рабочем каталоге
[util/WorkDir.java](util/WorkDir.java). Каталог настраивается через
системное свойство `javasber.workdir` (в Docker - `/tmp/javasber`).

### Задание 3. Подсчёт строк в файле

Читает построчно через `BufferedReader.readLine()`. Если на `stdin`
передан путь - используется он; иначе создаётся демонстрационный
`sample.txt`. Файл: [tasks/Task3.java](tasks/Task3.java).

### Задание 4. Копирование файла

Чтение/запись через буферизованные потоки байтов с буфером 8 КБ:

```java
try (var in  = new BufferedInputStream(new FileInputStream(src));
     var out = new BufferedOutputStream(new FileOutputStream(dst))) {
    byte[] buf = new byte[8192];
    int n;
    while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
}
```

Файл: [tasks/Task4.java](tasks/Task4.java).

### Задание 5. Размер файла в байтах

Через `File.length()`. При отсутствии пути на `stdin` создаётся файл
размером 4242 байта для демонстрации.
Файл: [tasks/Task5.java](tasks/Task5.java).

### Задание 6. Поиск строк со словом

`grep`-подобная программа: построчное чтение + `line.contains(word)`,
печать номера строки. Имя файла и слово принимаются из `stdin`; при
отсутствии - демо-данные с поиском «Java».
Файл: [tasks/Task6.java](tasks/Task6.java).

### Задание 7. Запись текста с подсчётом символов

Чтение текста до EOF, запись в файл, печать длины записанного.
Файл: [tasks/Task7.java](tasks/Task7.java).

### Задание 8. Сериализация / десериализация `Book`

```java
class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    String title, author; int year; double price;
}
// запись:
try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))) {
    oos.writeObject(book);
}
// чтение:
try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
    Book b = (Book) ois.readObject();
}
```

Файл: [tasks/Task8.java](tasks/Task8.java).

## 4. Описание задач с Timus

**Timus 1545. Hieroglyphs.** Дано `N` слов и две буквы. Вывести только те
слова, которые начинаются с одной из этих букв. Простая работа с
`BufferedReader` и фильтрация. См. [timus/T1545.java](timus/T1545.java).

**Timus 1880. Psych Up's Eigenvalues.** Даны три множества чисел.
Подсчитать количество элементов, входящих во **все три**. Решение -
`HashSet` + пересечение.
См. [timus/T1880.java](timus/T1880.java).

## 5. Ответы на вопросы

### 5.1. Байтовые vs символьные потоки
- Байтовые (`InputStream`/`OutputStream`) работают с любыми данными:
  изображения, аудио, бинарные форматы.
- Символьные (`Reader`/`Writer`) работают с **текстом** в выбранной
  кодировке - обработка multi-byte символов происходит корректно.

### 5.2. Что такое try-with-resources?
Конструкция, автоматически закрывающая `AutoCloseable` после `try`:
```java
try (var r = new BufferedReader(new FileReader(f))) { ... }
```
Закрытие гарантировано даже при исключении. Можно объявить несколько
ресурсов через `;` - закроются в обратном порядке.

### 5.3. Зачем нужна буферизация?
Без буферизации каждое `read()` / `write()` - это системный вызов (медленно).
Буферизованная обёртка собирает данные в массив (по умолчанию 8 КБ) и
обращается к ОС реже. Ускорение в 10–100 раз для построчного ввода.

### 5.4. Что такое `Serializable`?
Маркерный интерфейс (без методов). Сообщает, что объект может быть
записан в бинарный поток через `ObjectOutputStream`. Все поля сохраняются,
кроме `transient` и `static`. Рекомендуется явно объявлять
`private static final long serialVersionUID` - иначе при изменении класса
десериализация ломается.

### 5.5. Зачем нужен `serialVersionUID`?
Идентификатор версии класса. Если у сохранённого объекта `serialVersionUID`
не совпадает с текущим классом, при десериализации - `InvalidClassException`.
Явное объявление защищает от случайного «слома совместимости» компилятором.

### 5.6. Чем `Path`/`Files` лучше `File`?
`java.nio.file.Path` (Java 7+) - современный API:
- лучше работает с символическими ссылками,
- поддерживает атрибуты файловой системы (POSIX, ACL),
- утилитный класс `Files` имеет операции `readAllLines`, `copy`, `walk`,
  `newBufferedReader` и т. д.
`java.io.File` остаётся для совместимости.

### 5.7. Как читать большой файл, не держа всё в памяти?
- `Files.lines(path)` - поток строк, ленивый.
- `BufferedReader.readLine()` в цикле.
- Для байтов - `Files.newInputStream` + буфер фиксированного размера.
Никогда не использовать `Files.readAllBytes` или `Files.readAllLines`
на файлах в гигабайты.

### 5.8. Что такое кодировка и почему важно её указывать?
Кодировка определяет соответствие между байтами и символами. UTF-8 - де-факто
стандарт. Если читать UTF-8 файл как `cp1251`, кириллица сломается.
В Java следует явно указывать `StandardCharsets.UTF_8` при создании
`InputStreamReader`/`OutputStreamWriter`.

### 5.9. Чем `PrintWriter` отличается от `BufferedWriter`?
- `PrintWriter` добавляет удобные `print/println/printf`, **не бросает**
  `IOException` (нужно проверять `checkError()`).
- `BufferedWriter` - буферизация + `newLine()`; используется в сочетании
  с другими `Writer`-ами.
Идиома: `new PrintWriter(new BufferedWriter(new FileWriter(f, UTF_8)))`.

### 5.10. Что такое NIO?
`java.nio` (New I/O, Java 1.4+) - буферизованный, неблокирующий I/O.
Ключевые сущности: `ByteBuffer`, `Channel` (`FileChannel`, `SocketChannel`),
`Selector` (один поток обслуживает много каналов). `NIO.2` (Java 7) -
`Path`/`Files` + асинхронные каналы (`AsynchronousFileChannel`).

## 6. Вывод

Изучены классы и идиомы Java I/O. Освоено три уровня абстракции:
байтовые потоки → символьные потоки → буферизованные/удобные обёртки.
Применено `try-with-resources` для надёжного закрытия ресурсов.
Реализована сериализация и десериализация прикладного объекта `Book`.
Семь примеров и шесть заданий протестированы через веб-стенд; временные
файлы автоматически удаляются. Две задачи Timus решены.
