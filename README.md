# Petri Lab: Grow Your First Colony

## 1. What the Program Does
This program simulates a colony of microbes inside a Petri dish using two core classes, `Microbe` and `PetriDish`. Each `Microbe` protects its encapsulated state (`name`, `species`, `energy`, `size`, `generation`, `alive`) with validation rules during construction, feeding, metabolism, and division. `PetriDish` manages a fixed-capacity array of microbes, advances simulation ticks (`live()` and `divide()`), removes dead microbes with `removeDead()`, and prints colony reports. `Main` runs an 8-tick simulation showing division and death, while `PetriTests` verifies normal, boundary, and invalid cases.

## 2. How to Compile and Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests

4. In My Own Words
Why is there no setter for species, energy, and generation? species is final and should not change after a microbe is created; energy should only change through controlled methods (eat(), live(), and divide()) so invalid values or rule bypasses do not occur; generation is determined by division (generation + 1) rather than manual setting.

Why does tick() save before = count first? Saving before fixes the range (0 to before - 1) of microbes that were already in the dish at the start of the tick before any new daughters are appended, keeping live() and divide() clear and predictable.

One bug I met and how I fixed it: When handling large food amounts in eat(int food), adding energy + food directly can overflow int or exceed 100. I fixed it by checking food >= 100 - energy before adding and capping energy at 100 (replace this with a real bug you encountered if needed).

5. AI Use
Tool: Gemini

Purpose: Understanding assignment requirements, structuring code, preparing documentation, and checking submission steps.

Parts of code touched: src/Microbe.java, src/PetriDish.java, src/Main.java, src/PetriTests.java, README.md.

Prompts: Saved locally in case the instructor asks to review them.