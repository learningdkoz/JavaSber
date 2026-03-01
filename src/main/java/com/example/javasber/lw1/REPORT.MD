## 5) Ответы на вопросы

### 5.1. Область видимости `teenyBit`
Код **не скомпилируется**: переменная `teenyBit` объявлена внутри блока, а используется вне его.  
Ошибка: `cannot find symbol teenyBit`.

**Исправление:** объявить `teenyBit` до `if` (или хотя бы до блока, где происходит печать).

***

### 5.2. Два куска кода: где ошибки

#### Кусок 1
```java
short bird = 'd';          // Ошибка: char -> short без явного приведения
char mammal = (short)83;   // ОК: short приводится к char (хотя каст лишний)
char mammal = 83;          // ОК
```

**Итог:**  
Ошибка в строке `short bird = 'd';`, нужно:
```java
short bird = (short) 'd';
```

#### Кусок 2
```java
short reptile = 65535;     // Ошибка: не влезает в short (max 32767)
char fish = (short)-1;     // ОК: (short)-1 = -1, при присваивании в char станет 65535
char fish = -1;            // Ошибка: -1 нельзя в char без приведения
```

**Итог:**  
Ошибки:
- `short reptile = 65535;`
- `char fish = -1;`

***

### 5.3. Почему не компилируется `long max = 3123456789;`
Литерал `3123456789` трактуется как `int` по умолчанию, но значение превышает максимум `int`.

**Исправление:**
```java
long max = 3123456789L;
```

***

### 5.4. Что компилируется: `null`
```java
int value = null;              // НЕ компилируется: примитив не может быть null
List<Integer> heights = new ArrayList<>();
heights.add(null);             // Компилируется: Integer — ссылочный тип
String s = null;               // Компилируется: ссылочный тип
```

***

### 5.5. Значения по умолчанию (поля класса)
Верно:
- **B:** `boolean` → `false`
- **E:** `long` → `0L`
- **F:** `long` → `0` (то же самое, просто другой синтаксис)

Неверно: **A, C, D, G.**

***

### 5.6. Значения по умолчанию (локальные переменные)
У локальных переменных **нет значений по умолчанию** — их нужно инициализировать перед использованием.  
Верно: **G (ничего из вышеперечисленного).**

***

### 5.7. Значения по умолчанию (переменные экземпляра)
Верно:
- **C:** `double` → `0.0`
- **E:** `String` → `null`

Остальные неверны.

***

### 5.8. Ошибки со `length`
```java
short numPets = 5L;          // Ошибка (long -> short без кастинга)
int numGrains = 2.0;         // Ошибка (double -> int нельзя)
String name = "Scruffy";     // ОК
int d = numPets.length();    // Ошибка (у примитива нет методов)
int e = numGrains.length;    // Ошибка (у примитива нет поля length)
int f = name.length();       // ОК
```

***

### 5.9. Корректные имена переменных
**Корректные:**
- `A _`
- `_helloWorld$`
- `Public` (с заглавной буквы — не ключевое слово)
- `_Q2_`

**Некорректные:**
- `true` — ключевое слово
- `java.lang` — точка запрещена
- `1980_s` — начинается с цифры

***

### 5.10. Что выведется: `true/false`
```java
String firstString = "new";
String secondString = "new";

System.out.println(firstString == secondString);          // true (оба из пула)
System.out.println(firstString.equals(secondString));     // true

String thirdString = new String("new");

System.out.println(thirdString.equals(secondString));     // true
System.out.println(thirdString == secondString);          // false (разные объекты)
System.out.println(thirdString.intern() == firstString);  // true (intern -> пул)
System.out.println(thirdString.equals(secondString));     // true
```

***

### 5.11. Массивы: ошибки и циклы

#### Ошибки в объявлении
```java
int[] intArray = {3, 4, 5};
float[] floatArray = float[] {7.2f, 1.8f, 9.3};  // Ошибка
char[] charArray = new char[2];
```

**Причины:**
- `float[] floatArray = float[] {...}` — так нельзя, нужно `new float[]`.
- `9.3` — это `double`, нужно `9.3f`.

**Исправление:**
```java
float[] floatArray = new float[] {7.2f, 1.8f, 9.3f};
```

#### Циклы
```java
for (int i = 0; i < intArray.length; i++) {
    System.out.println(intArray[i]);
}

for (float x : floatArray) {
    System.out.println(x);
}
```

***

### 5.12. GC: доступен ли `one` для удаления
```java
one = new String("a");
two = new String("b");
one = two;
String three = one;
one = null;
```

Объект `"a"` становится **достижимым для GC** после строки `one = two;`, потому что на него больше нет ссылок.  
Объект `"b"` **не удаляется**, так как на него ссылаются `two` и `three`.


