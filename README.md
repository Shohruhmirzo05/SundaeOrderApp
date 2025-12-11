# Sundae Order Application

## Student ID: 00019141

## Product Type: Sundae (Ice Cream Sundae)

## Description
A Java console-based application for ordering customized ice cream sundaes. The application demonstrates Object-Oriented Programming principles and implements three design patterns.

## OOP Principles Applied

1. **Encapsulation**: All classes use private fields with public getters/setters
2. **Inheritance**: `Sundae` extends `Product`; `SundaeDecorator` extends `Product`
3. **Abstraction**: Abstract `Product` class and `Customization` interface
4. **Polymorphism**: Different customization types (enums) implement the `Customization` interface

## Design Patterns Used

| Pattern | Type | Implementation |
|---------|------|----------------|
| **Singleton** | Creational | `Order` class ensures only one order exists at any time |
| **Decorator** | Structural | `CustomizationDecorator` wraps products to add customizations dynamically |
| **Observer** | Behavioral | `NotificationService` notifies users after each customization |

## Customization Options

1. **Base Flavor**: Vanilla ($3.00), Chocolate ($3.50), Strawberry ($3.50), Mix ($4.00)
2. **Sauce**: Chocolate (+$0.75), Caramel (+$0.75), Strawberry (+$0.75), None (Free)
3. **Topping**: Crushed Nuts (+$0.50), Rainbow Sprinkles (+$0.50), Fresh Fruit (+$0.75), Extra Scoop (+$1.50)
4. **Size**: Small (80% price), Medium (100% price), Large (+30% price)

## Extra Features

### Mutually Exclusive Customizations
- Small size cannot be ordered with Extra Scoop topping
- This prevents unrealistic combinations

### Undo Last Customization
- At each step, users can undo their previous choice
- Uses a Stack-based implementation for state management

## How to Run

### Compile
```bash
cd src
javac -d ../out models/*.java customizations/*.java observers/*.java patterns/*.java Main.java
```

### Run
```bash
cd ../out
java Main
```

## Project Structure
```
src/
├── Main.java                    # Entry point
├── models/
│   ├── Product.java            # Abstract product class
│   └── Sundae.java             # Concrete sundae product
├── patterns/
│   ├── Order.java              # Singleton order manager
│   ├── SundaeDecorator.java    # Abstract decorator
│   └── CustomizationDecorator.java # Concrete decorator
├── customizations/
│   ├── Customization.java      # Customization interface
│   ├── BaseFlavor.java         # Base flavor options
│   ├── Sauce.java              # Sauce options
│   ├── Topping.java            # Topping options
│   └── Size.java               # Size options
├── observers/
│   ├── OrderObserver.java      # Observer interface
│   ├── OrderSubject.java       # Subject interface
│   └── NotificationService.java # Console notification
└── resources/
    └── class_diagram_19141.png # UML class diagram
```

## Author
Student ID: 00019141

## Module
Object-Oriented Programming Coursework
