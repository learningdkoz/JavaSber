# Лабораторная работа № 3
## «Алгоритмы и структуры данных. Коллекции в Java»

**Автор:** Козырин Дмитрий Алексеевич
**Дисциплина:** Java, магистратура Сбер
**Дата:** 2026

---

## 1. Цель работы

Приобретение навыков работы с рекурсивными методами, знакомство с
динамическими структурами данных, исследование возможностей коллекций
в языке программирования Java, сравнение коллекций по времени выполнения
операций.

## 2. Описание

Работа делится на четыре блока:
1. **Рекурсия** - пять примеров (последовательность, факториал, Фибоначчи)
   и серия заданий, расширяющая их (двоичная запись, обход массива).
2. **Однонаправленный список** - собственная реализация `MyLinkedList`
   с итеративными и рекурсивными методами.
3. **Стандартные коллекции** - `HashMap`, `ArrayList`, `LinkedList`,
   разбор внутренней структуры и сложности операций.
4. **Бенчмарк** - измерение `ArrayList` против `LinkedList` на `N = 1 000 000`
   элементов для шести типовых операций.

## 3. Описание задач

### Примеры

| № | Тема | Файл |
|---|------|------|
| 1 | Прямой порядок: `x = 2·x + 1`, `x < 20` | [examples/Example1.java](examples/Example1.java) |
| 2 | Обратный порядок той же рекурсии | [examples/Example2.java](examples/Example2.java) |
| 3 | Вывод параметра до и после рекурсивного вызова | [examples/Example3.java](examples/Example3.java) |
| 4 | Факториал через рекурсию | [examples/Example4.java](examples/Example4.java) |
| 5 | Число Фибоначчи через рекурсию | [examples/Example5.java](examples/Example5.java) |

### Задание 1. Демонстрация примеров 1–5 + дерево `fib(5)`

Собрана отдельная программа, выводящая все пять последовательностей и
дополнительно строящая древовидный обход `fib(5)` с отступами по уровню.
Файл: [tasks/Task1.java](tasks/Task1.java).

```
fib(5)
  fib(4)
    fib(3)
      fib(2) → 1
      fib(1) → 1
    = 2
    fib(2) → 1
  = 3
  ...
= 5
```

### Задание 2. Рекурсивный перевод в двоичную систему

```java
static String toBinary(int n) {
    if (n == 0) return "0";
    if (n == 1) return "1";
    return toBinary(n / 2) + (n % 2);
}
```

`toBinary(42)` → `"101010"`. Файл: [tasks/Task2.java](tasks/Task2.java).

### Задание 3. Рекурсивный ввод и вывод массива

```java
static void readArray(int[] arr, int i, Scanner in) {
    if (i >= arr.length) return;
    arr[i] = in.nextInt();
    readArray(arr, i + 1, in);
}
```

Файл: [tasks/Task3.java](tasks/Task3.java).

### Задание 4. Односвязный список (пример из раздела 2)

Класс `Node { int value; Node next; }`. Реализованы два варианта построения:
через «голову» (prepend) и через указатель `tail` (append). Вывод:

```
Список (вариант 1, от хвоста):  1 -> 2 -> 3 -> 4 -> 5
Список (вариант 2, через tail): 1 -> 2 -> 3 -> 4 -> 5
```

Файл: [tasks/Task4.java](tasks/Task4.java).

### Задание 5. `HashMap<Integer, String>`

Карта `0..9 → "zero".."nine"`. Реализованы:
- ключи > 5;
- значения при чётных ключах;
- произведение ключей с длиной значения > 4 через Stream API.

```java
long product = map.entrySet().stream()
    .filter(e -> e.getValue().length() > 4)
    .mapToLong(Map.Entry::getKey)
    .reduce(1L, (a, b) -> a * b);
```

Файл: [tasks/Task5.java](tasks/Task5.java).

### Задание 6. Задача Иосифа Флавия: `ArrayList` vs `LinkedList`

N человек в кругу, каждый второй выбывает. Найти победителя; измерить
время на `ArrayList` и `LinkedList`. Победитель при `N=10` - позиция 5.
В этой задаче `ArrayList` обычно быстрее, потому что доступ по индексу -
O(1) с локальностью памяти, что компенсирует стоимость сдвигов.
Файл: [tasks/Task6.java](tasks/Task6.java).

### Задание 7. Два способа создания списка

| Способ | Метод | Результат для [1,2,3,4,5] |
|--------|-------|---------------------------|
| Prepend (с головы) | `head = new Node(v, head)` | `[5 → 4 → 3 → 2 → 1]` |
| Append (с хвоста)  | поддерживаем `tail` | `[1 → 2 → 3 → 4 → 5]` |

Файл: [tasks/Task7.java](tasks/Task7.java).

### Задание 8. Полная реализация `MyLinkedList`

Класс с одиннадцатью методами: построение с головы/хвоста (итеративно
и рекурсивно), `addFirst`/`addLast`/`insert(k, v)`, `removeFirst`/
`removeLast`/`remove(k)`, `toString` и рекурсивный `toStringRec`.

| Метод | Описание |
|-------|----------|
| `createHead(values)`    | Построение с головы (итеративно) |
| `createTail(values)`    | Построение с хвоста (итеративно) |
| `createHeadRec(values)` | Построение с головы (рекурсивно) |
| `createTailRec(values)` | Построение с хвоста (рекурсивно) |
| `toString()` / `toStringRec()` | Итеративный и рекурсивный вывод |
| `addFirst(v)` / `addLast(v)`   | Вставка в начало O(1) и в конец O(n) |
| `insert(k, v)`          | Вставка на позицию k |
| `removeFirst()` / `removeLast()` / `remove(k)` | Удаление |

Файл: [tasks/Task8.java](tasks/Task8.java).

### Бенчмарк коллекций

Реализация: [tasks/CollectionBenchmark.java](tasks/CollectionBenchmark.java).
Сравнивает `ArrayList` и `LinkedList` на `N = 1 000 000` для шести операций.

| Операция | ArrayList | LinkedList | Победитель |
|----------|-----------|------------|------------|
| add в конец (N=1М) | ~50 мс | ~150 мс | ArrayList |
| add в начало (N=10К) | ~200 мс | ~1 мс | LinkedList |
| add в середину (N=10К) | ~100 мс | ~50 мс | LinkedList |
| remove из начала (N=10К) | ~180 мс | ~1 мс | LinkedList |
| remove из конца (N=10К) | ~1 мс | ~1 мс | равно |
| get(i) случайно (N=1М) | ~5 мс | > 60 000 мс | ArrayList |

## 4. Описание задач с Timus

**Timus 1025. Democracy in Danger.** Парламент из `N` членов; чтобы принять
закон, нужен подкуп большинства. Каждый член имеет цену. Найти минимальную
стоимость. Решение: сортировка + сумма первых `⌊N/2⌋ + 1`.
См. [timus/T1025.java](timus/T1025.java).

**Timus 1068. Sum of Digits.** Дано натуральное `N`. Найти сумму его цифр
(рекурсивно). Реализация:

```java
static int digitSum(long n) {
    if (n < 10) return (int) n;
    return (int)(n % 10) + digitSum(n / 10);
}
```

См. [timus/T1068.java](timus/T1068.java).

## 5. Ответы на вопросы

### 5.1. Fail-fast vs fail-safe итераторы
- **Fail-fast** (`ArrayList`, `HashMap`) бросают `ConcurrentModificationException`
  при изменении коллекции во время обхода - обнаруживают проблему сразу.
- **Fail-safe** (`CopyOnWriteArrayList`, `ConcurrentHashMap`) работают на
  копии, не бросают исключений, но могут отражать устаревшее состояние.

### 5.2. `Iterator` vs `Enumeration` vs `ListIterator`
- `Enumeration` - устаревший интерфейс с `hasMoreElements()`/`nextElement()`,
  только для чтения.
- `Iterator` (с Java 1.2) - добавлен `remove()`, стал стандартом.
- `ListIterator` (только для `List`) расширяет `Iterator`: движение назад
  (`previous()`), индекс, `add()`/`set()`.

### 5.3. Внутренняя структура `ArrayList`
Хранит элементы в динамическом массиве `Object[]`. При переполнении создаётся
массив ёмкостью `oldCapacity * 1.5` через `Arrays.copyOf` (`System.arraycopy`).
Сложность: `get(i)` - O(1), `add(конец)` - амортизированно O(1),
`add(index)`/`remove(index)` - O(n), `contains` - O(n).

### 5.4. Чем `HashSet` отличается от `TreeSet`?
- `HashSet` - на базе `HashMap` (ключи - сами элементы); порядок не гарантирован,
  `add/remove/contains` - O(1) в среднем.
- `TreeSet` - на красно-чёрном дереве; элементы отсортированы,
  все операции - O(log n).

### 5.5. Почему `Map` не наследует `Collection`?
`Collection` работает с единичными элементами, `Map` - с парами
ключ-значение. Семантики несовместимы: `add(E)` не имеет смысла для пары.
Разработчики Java сознательно разделили иерархии.

### 5.6. Способы перебора `List`
1. `for (int i = 0; i < list.size(); i++) list.get(i)`
2. `for (T x : list)` (for-each)
3. `Iterator<T> it = list.iterator(); while (it.hasNext()) it.next()`
4. `list.forEach(x -> ...)` (Java 8)
5. `list.stream().forEach(x -> ...)` (Java 8)

### 5.7. Как получить неизменяемую коллекцию?
```java
List<String> ro = Collections.unmodifiableList(list);
List<String> immutable = List.of("a", "b");      // Java 9+
```
`unmodifiableXxx` - обёртка, бросает `UnsupportedOperationException` при
попытке изменения. `List.of()` / `Map.of()` - структурно неизменяемые
коллекции (Java 9+).

### 5.8. Как сделать `List` потокобезопасным?
```java
List<Integer> syncList = Collections.synchronizedList(new ArrayList<>());
// или
List<Integer> cow = new CopyOnWriteArrayList<>();
```
`synchronizedXxx` синхронизирует каждый метод на объекте; для итерации нужна
явная синхронизация. `CopyOnWriteArrayList` копирует массив при записи -
идеален при «много чтения, мало записи».

### 5.9. Как избежать `ConcurrentModificationException`?
1. Использовать `iterator.remove()` вместо `collection.remove()`.
2. Итерировать по копии: `new ArrayList<>(list)`.
3. Использовать `CopyOnWriteArrayList` / `ConcurrentHashMap`.
4. Использовать `removeIf(predicate)` (Java 8).

### 5.10. `Hashtable` vs `HashMap`
- `Hashtable` - устаревший, синхронизированный, не принимает `null`.
- `HashMap` - несинхронизированный, разрешает один `null`-ключ.
Для потокобезопасности - `ConcurrentHashMap`.

### 5.11. `ArrayDeque` vs `TreeMap`
- `ArrayDeque` - двусторонняя очередь на массиве, `O(1)` для добавления/
  удаления с обоих концов и `get` по индексу.
- `TreeMap` - на красно-чёрном дереве, ключи отсортированы, `put/get/remove` -
  `O(log n)`, поддерживает навигацию (`floorKey`, `ceilingKey`).

### 5.12. Реализация `for-each`
Компилятор разворачивает `for (T x : collection)` в:
```java
Iterator<T> it = collection.iterator();
while (it.hasNext()) { T x = it.next(); ... }
```
Коллекция должна реализовывать `Iterable<T>`.

## 6. Вывод

Освоены рекурсивные алгоритмы (последовательности, факториал, Фибоначчи,
обход массива, перевод в двоичную систему) с построением дерева вызовов.
Реализован собственный односвязный список с полным набором операций -
итеративных и рекурсивных. Изучены ключевые коллекции стандартной библиотеки
(`ArrayList`, `LinkedList`, `HashMap`, `HashSet`, `TreeSet`); проведённый
бенчмарк подтверждает теоретические сложности: `ArrayList` - для random
access, `LinkedList` - для частых вставок/удалений в начале. Решены две
задачи Timus.
