# Лабораторная работа № 4
## «Наследование. Обработка исключительных ситуаций»

**Автор:** Козырин Дмитрий Алексеевич
**Дисциплина:** Java, магистратура Сбер
**Дата:** 2026

---

## 1. Цель работы

Знакомство с иерархией классов исключений в Java и получение навыков
обработки ошибок, генерируемых во время выполнения программы.

## 2. Описание

Работа разделена на три части:
1. **Теоретическая** - иерархия `Throwable → Error/Exception → RuntimeException`,
   разделение на checked и unchecked исключения, синтаксис `try-catch-finally`,
   `throws`, `throw`.
2. **Практическая** - 14 примеров из методички, демонстрирующие нюансы
   перехвата, порядок `catch`-блоков, поведение `finally`, влияние `return`
   на `finally`.
3. **Самостоятельная** - три задания, в которых требуется выявить классы
   возможных ошибок и написать корректные обработчики.

## 3. Описание задач

### Примеры из методички (14 шт.)

| № | Что демонстрирует | Файл |
|---|--------------------|------|
| 1 | Перехват `RuntimeException` собственным `catch` | [examples/Example1.java](examples/Example1.java) |
| 2 | Перехват через `Exception` (предок ловит потомка) | [examples/Example2.java](examples/Example2.java) |
| 3 | Выбор `catch` по точному типу | [examples/Example3.java](examples/Example3.java) |
| 4 | Альтернативные `catch`-обработчики | [examples/Example4.java](examples/Example4.java) |
| 5 | Неперехваченное исключение пробрасывается дальше | [examples/Example5.java](examples/Example5.java) |
| 6 | **Не компилируется**: `Exception` стоит раньше `RuntimeException`. Приведён исправленный вариант | [examples/Example6.java](examples/Example6.java) |
| 7 | Выброс из `catch` не ловится своим же `catch` | [examples/Example7.java](examples/Example7.java) |
| 8 | `finally` выполняется и после исключения в `try` | [examples/Example8.java](examples/Example8.java) |
| 9 | `finally` выполняется после `return` | [examples/Example9.java](examples/Example9.java) |
| 10 | `return` в `finally` перебивает `return` в `try` | [examples/Example10.java](examples/Example10.java) |
| 11 | Классический `try-catch-finally` | [examples/Example11.java](examples/Example11.java) |
| 12 | `IllegalArgumentException` при неверных аргументах | [examples/Example12.java](examples/Example12.java) |
| 13 | `ArithmeticException` + `ArrayIndexOutOfBoundsException` | [examples/Example13.java](examples/Example13.java) |
| 14 | Проброс исключения через `throws` | [examples/Example14.java](examples/Example14.java) |

### Задание 1. Среднее положительных элементов массива

Возможные ошибки:
- ввод строки вместо числа → `NumberFormatException`;
- отсутствие положительных → `ArithmeticException` (деление на 0).

Реализация: парсинг построчно с `try-catch` для каждого токена; нечисловые
пропускаются с предупреждением. После сбора массива - отдельная проверка
наличия положительных. Финальный блок `finally` всегда печатает «Готово».
Файл: [tasks/Task1.java](tasks/Task1.java).

Пример работы:
```
Ввод:   3 -1 7 -4 abc 2
Вывод:  Пропуск нечислового токена: "abc"
        Положительных: 3, среднее = 4.0
        Готово.
```

### Задание 2. Вывод столбца матрицы по введённому индексу

Возможные ошибки:
- ввод строки вместо числа → `NumberFormatException`;
- индекс вне диапазона → `ArrayIndexOutOfBoundsException`.

Реализация перехватывает оба исключения с понятными сообщениями.
Файл: [tasks/Task2.java](tasks/Task2.java).

### Задание 3. Сумма элементов массива `byte`

Возможные ошибки:
- ввод строки вместо числа → `NumberFormatException`;
- выход значения или текущей суммы за `byte` (`-128..127`) →
  собственный `ArithmeticException` с сообщением.

При накоплении сумма проверяется на границы диапазона на каждом шаге.
Файл: [tasks/Task3.java](tasks/Task3.java).

## 4. Описание задач с Timus

**Timus 1409. Two Gangsters.** Капитаны A и B по очереди называют числа
1..N; первым ходит A. Игра кончается, когда остался один солдат на шаге `M`.
Найти сколько чисел назвал каждый. Решение:
`A = N − M`, `B = M − 1`.
См. [timus/T1409.java](timus/T1409.java).

**Timus 2001. Three Floors.** Дано три пары чисел (по 2 на строке) - счёт
по этажам. Вывести их в обратном порядке. Простая работа с
`BufferedReader`. См. [timus/T2001.java](timus/T2001.java).

## 5. Ответы на вопросы

### 5.1. Чем checked отличается от unchecked?
- **Checked** (`IOException`, `SQLException`, потомки `Exception` кроме
  `RuntimeException`) - компилятор требует обработку (`catch` или `throws`).
- **Unchecked** (`RuntimeException`, `Error` и их потомки) - компилятор
  не контролирует. Обрабатывать их следует только если можно реально
  восстановить программу.

### 5.2. Иерархия исключений
```
Throwable
├── Error                  (системные, неперехватываемые)
│   ├── OutOfMemoryError
│   └── StackOverflowError
└── Exception              (checked)
    ├── IOException
    ├── SQLException
    └── RuntimeException   (unchecked)
        ├── NullPointerException
        ├── ArithmeticException
        ├── ArrayIndexOutOfBoundsException
        └── IllegalArgumentException
```

### 5.3. Порядок `catch`-блоков
Catch-блоки должны идти **от частного к общему**: сначала потомки, потом
предки. Иначе блок с предком «затенит» все следующие - компилятор выдаст
ошибку «`unreachable code`».

### 5.4. Что выполнится: `try-finally` с `return`
`finally` выполняется **всегда** - после нормального завершения, после
исключения и после `return`. Если `finally` тоже содержит `return`,
он **перебивает** возврат из `try`. Лучшая практика - не возвращать
из `finally` (это считается анти-паттерном).

### 5.5. Когда использовать `throw` и `throws`?
- `throw new Exception()` - выбросить экземпляр в коде.
- `throws Exception` - объявить в сигнатуре метода: данный метод **может**
  выбросить такое исключение, обязанность обработки переходит к вызывающему
  (только для checked).

### 5.6. Что такое try-with-resources?
Конструкция Java 7+ для автоматического закрытия ресурсов, реализующих
`AutoCloseable`:
```java
try (BufferedReader br = new BufferedReader(...)) {
    ...
} // br.close() вызывается автоматически
```
Если внутри `try` и при `close()` оба бросили исключения, второе попадает
в `getSuppressed()` первого.

### 5.7. Можно ли перехватить `Error`?
Технически - да (`catch (Error e)`), но обычно **не следует**: `Error`
сигнализирует о фатальном состоянии JVM (нет памяти, переполнение стека).
Программе разумнее завершиться.

### 5.8. Что такое цепочка исключений (chained exceptions)?
Конструктор `Throwable(String, Throwable cause)` или метод `initCause()`
позволяет «обернуть» одно исключение другим, сохранив исходную причину.
В трассе видно весь стек: «caused by …».

### 5.9. Что выведет `try { return 1; } finally { return 2; }`?
`2`. `finally` всегда выполняется и его `return` перебивает.

### 5.10. Как создать собственное исключение?
```java
class MyException extends RuntimeException {
    public MyException(String msg) { super(msg); }
    public MyException(String msg, Throwable cause) { super(msg, cause); }
}
```
Если нужен checked - наследоваться от `Exception`. Если unchecked - от
`RuntimeException`.

## 6. Вывод

Изучена иерархия классов исключений Java, разделение на checked и
unchecked, синтаксические конструкции `try-catch-finally`, `throws`,
`throw`. Все 14 примеров из методички воспроизведены, в том числе
случаи, выдающие ошибку компиляции (Пример 6) - представлены с
комментариями и корректной альтернативой. Три самостоятельных задания
демонстрируют типовые ошибки ввода и арифметики и способы их обработки
с осмысленными сообщениями. Две задачи Timus решены.
