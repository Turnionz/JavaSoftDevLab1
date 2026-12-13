# Лабораторна робота №1 — Data-Oriented Programming у Java

**Дисципліна:** Технології розробки на платформі Java (КПІ ім. Ігоря Сікорського)  
**Виконав:** Антон Зайцев, група ІО-46  
**Пакет:** `ua.kpi.comsys.dop`

---

## 1. Опис проєкту

Проєкт демонструє принципи **Data-Oriented Programming (DOP)** у сучасній Java (Java 21): відокремлення незмінних даних від бізнес-логіки їх обробки.

* **Модель даних (`OrderStatus`)** реалізована як `sealed interface`, що обмежує можливі стани замовлення чотирма незмінними (`immutable`) типами `record`:
  * `Pending()` — замовлення очікує на обробку;
  * `Paid(String paymentID, BigDecimal amount)` — оплачене замовлення з перевіркою непорожнього `paymentID` та додатного `amount > 0`;
  * `Shipped(String trackingCode, LocalDate dispatchDate)` — відправлене замовлення з перевіркою `trackingCode` та `dispatchDate != null`;
  * `Cancelled(String reason)` — скасоване замовлення з перевіркою непорожньої причини `reason`.
* **Сервіс обробки (`OrderProcessor`)** містить метод `process(OrderStatus status)`, який перевіряє аргумент на `null` та виконує вичерпне зіставлення зі зразком (`switch` expression із pattern matching без гілки `default`), повертаючи форматований рядок через **Text Blocks (`"""`)**.

---

## 2. Розрахунок варіанта

Згідно з методичними вказівками, варіант визначається за формулою:

$$V = N \bmod 3$$

де $N = 4602$ — номер залікової книжки (шифр студента групи ІО-46):

$$V = 4602 \bmod 3 = 0$$

**Обраний варіант:** **V = 0 — Система управління замовленнями**.

---

## 3. Структура проєкту

```text
├── pom.xml
├── README.md
└── src
    ├── main/java/ua/kpi/comsys/dop
    │   ├── OrderStatus.java
    │   ├── Pending.java
    │   ├── Paid.java
    │   ├── Shipped.java
    │   ├── Cancelled.java
    │   └── OrderProcessor.java
    └── test/java/ua/kpi/comsys/dop
        ├── OrderStatusValidationTest.java
        └── OrderProcessorTest.java
```

---

## 4. Інструкція із запуску тестів

### Вимоги
* **JDK 21** або новіша версія
* **Apache Maven 3.9+**

### Запуск юніт-тестів (JUnit 5)

```bash
mvn test
```

Для повної перезбірки та прогону всіх перевірок:

```bash
mvn clean test
```
