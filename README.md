# Лабораторна робота - Класи та об'єкти в Java

## Опис завдання

**Мета:** Створення класу з мінімум 5 полями, сортування масиву об'єктів та пошук ідентичного об'єкта.

### Варіант виконання
- **Номер залікової книжки:** 2
- **C11 = 2 % 11 = 2** → Клас: **Літак**

## Структура проекту

```
├── AircraftManager.java    # Головний клас з методом main
├── Aircraft.java          # Клас Aircraft (входить в AircraftManager.java)
└── README.md             # Документація проекту
```

## Клас Aircraft

### Поля класу
1. `String model` - модель літака
2. `int passengerCapacity` - пасажиромісткість
3. `double maxSpeed` - максимальна швидкість (км/год)
4. `int yearOfManufacture` - рік виробництва
5. `String airline` - авіакомпанія

### Основний функціонал
- Конструктори (за замовчуванням та з параметрами)
- Getter та Setter методи для всіх полів
- Реалізація інтерфейсу `Comparable<Aircraft>` для сортування
- Перевизначення методів `equals()`, `hashCode()` та `toString()`

## Алгоритм сортування

Сортування відбувається за двома критеріями:
1. **Першочерговий критерій:** пасажиромісткість (**за зростанням**)
2. **Вторинний критерій:** максимальна швидкість (**за спаданням**)

### Приклад сортування
**Початкові дані:**
```
capacity=189, speed=850.0
capacity=180, speed=840.0  
capacity=189, speed=860.0
capacity=100, speed=830.0
```

**Після сортування:**
```
capacity=100, speed=830.0  // найменша пасажиромісткість
capacity=180, speed=840.0  // середня пасажиромісткість  
capacity=189, speed=860.0  // однакова пасажиромісткість, більша швидкість
capacity=189, speed=850.0  // однакова пасажиромісткість, менша швидкість
```

## Функціональність програми

### Основні операції
1. **Створення масиву літаків** з тестовими даними
2. **Виведення початкового масиву** для демонстрації
3. **Сортування масиву** за заданими критеріями
4. **Виведення відсортованого масиву**
5. **Пошук ідентичного об'єкта** в масиві
6. **Демонстрація пошуку неіснуючого об'єкта**

### Методи класу AircraftManager
- `main(String[] args)` - головний виконавчий метод
- `createArray()` - створює масив з тестовими даними
- `printArray(Aircraft[])` - виводить масив у консоль
- `findIdenticalAircraft(Aircraft[], Aircraft)` - знаходить ідентичний об'єкт

## Встановлення та запуск

### Вимоги
- Java Development Kit (JDK) 8 або новіший
- Будь-яка Java IDE або командний рядок

### Компіляція та запуск
```bash
# Компіляція
javac AircraftManager.java

# Запуск
java AircraftManager
```

## Приклад виконання

```
=== Демонстрація роботи з класом Aircraft ===

1. Початковий масив літаків:
[0] Aircraft{model='Boeing 737', capacity=189, speed=850.0 km/h, year=2015, airline='Ukraine International'}
[1] Aircraft{model='Airbus A320', capacity=180, speed=840.0 km/h, year=2018, airline='Wizz Air'}
[2] Aircraft{model='Boeing 777', capacity=396, speed=905.0 km/h, year=2020, airline='Turkish Airlines'}
[3] Aircraft{model='Embraer E190', capacity=100, speed=830.0 km/h, year=2017, airline='LOT Polish Airlines'}
[4] Aircraft{model='Airbus A330', capacity=335, speed=880.0 km/h, year=2019, airline='Lufthansa'}
[5] Aircraft{model='Boeing 737', capacity=189, speed=860.0 km/h, year=2016, airline='Ryanair'}
[6] Aircraft{model='ATR 72', capacity=78, speed=510.0 km/h, year=2021, airline='SkyUp Airlines'}

2. Сортування масиву за пасажиромісткістю (зростання) та швидкістю (спадання):
[0] Aircraft{model='ATR 72', capacity=78, speed=510.0 km/h, year=2021, airline='SkyUp Airlines'}
[1] Aircraft{model='Embraer E190', capacity=100, speed=830.0 km/h, year=2017, airline='LOT Polish Airlines'}
[2] Aircraft{model='Airbus A320', capacity=180, speed=840.0 km/h, year=2018, airline='Wizz Air'}
[3] Aircraft{model='Boeing 737', capacity=189, speed=860.0 km/h, year=2016, airline='Ryanair'}
[4] Aircraft{model='Boeing 737', capacity=189, speed=850.0 km/h, year=2015, airline='Ukraine International'}
[5] Aircraft{model='Airbus A330', capacity=335, speed=880.0 km/h, year=2019, airline='Lufthansa'}
[6] Aircraft{model='Boeing 777', capacity=396, speed=905.0 km/h, year=2020, airline='Turkish Airlines'}

3. Пошук ідентичного об'єкта:
Шуканий об'єкт: Aircraft{model='Boeing 737', capacity=189, speed=850.0 km/h, year=2015, airline='Ukraine International'}
✓ Ідентичний об'єкт знайдено на позиції: 4
```

## Особливості реалізації

### Валідація даних
- Перевірка на null значення у конструкторах та setter методах
- Забезпечення неотричних значень для числових полів
- Обробка винятків при порівнянні з null об'єктами

### Методи порівняння
- `compareTo()` - для сортування за двома критеріями
- `equals()` - для знаходження ідентичних об'єктів
- `hashCode()` - для коректної роботи з колекціями


## Автор

**Студент групи:** ІМ-34
**ПІБ:** Буткевич Євгеній Олександрович  
**Номер залікової книжки:** 2  
**Варіант:** C11 = 2 (Клас літак)

