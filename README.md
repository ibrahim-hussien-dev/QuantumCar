# Quantum Car 🚗

A car factory simulation built in Java, designed around the **Strategy** and **Factory** design patterns. Part of the Fawry N² Quantum Internship Challenge.

---

## Project Structure

```
src/
├── Engine.java               # Interface — contract for all engine types
├── GasolineEngine.java       # Gas engine implementation
├── ElectronicEngine.java     # Electric engine implementation
├── MixedHybridEngine.java    # Hybrid: delegates to Gas or Electric based on speed
├── Car.java                  # Car — holds a swappable engine, exposes 4 operations
├── CarFactory.java           # Factory — creates cars and replaces engines
└── Main.java                 # Entry point — demonstrates all car types
```

---

## How to Run

```bash
cd src
javac *.java
java Main
```

Requires Java 8 or above.

---

## Design

### Patterns Used

| Pattern | Where |
|---|---|
| Strategy | `Engine` interface — behavior is swapped at runtime via `Car.setEngine()` |
| Factory | `CarFactory` — centralizes object creation and engine replacement |

### Engine Behavior

| Engine | Class | Notes |
|---|---|---|
| Gas | `GasolineEngine` | Standard combustion, tracks internal speed |
| Electric | `ElectronicEngine` | Standard electric, tracks internal speed |
| Hybrid | `MixedHybridEngine` | Delegates to Electric below 50 km/h, Gas at 50+ |

The hybrid never runs both sub-engines at once — it switches cleanly based on current speed.

### Car Operations

| Operation | Behavior |
|---|---|
| `start()` | Starts the engine, sets speed to 0 |
| `stop()` | Stops the engine — only allowed when speed is 0 |
| `accelerate()` | +20 km/h per call, capped at 200 km/h |
| `brake()` | −20 km/h per call, floored at 0 km/h |

Every speed change notifies the installed engine step by step (`increase` / `decrease` called once per km/h), keeping the engine's internal state in sync with the car.

### Factory Operations

```java
// Create a new car with a specific engine
Car car = CarFactory.createCar("gas");       // "gas" | "electric" | "hybrid"

// Swap the engine on an existing car
CarFactory.replaceEngine(car, "hybrid");
```

---

## Sample Output

```
========== Gas Car ==========
Factory: Creating car with gas engine.
[Gasoline] Engine started.
Car started at 0 km/h.
Accelerated -> 20 km/h
...

========== Hybrid Car ==========
[Hybrid] Engine started in electric mode.
Accelerated -> 20 km/h    <- Electric
Accelerated -> 60 km/h    <- Gas kicks in after 50
Braked -> 40 km/h         <- Electric takes over again
...
```

---

## Notes

- Internal engine implementations are intentionally minimal — the focus is on structure, not simulation fidelity.
- The `Car` guards against invalid `stop()` calls when speed is non-zero.
- Adding a new engine type only requires implementing `Engine` and adding one case to `CarFactory`.
