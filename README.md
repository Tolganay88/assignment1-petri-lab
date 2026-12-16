# Petri Lab: Grow Your First Colony

## 1. Description
This project is a Java console simulation of a microbial colony growing inside a Petri dish over discrete time steps (ticks). The `Microbe` class encapsulates individual organism state—such as name, species, energy, size, generation, and alive status—and models eating, metabolism, aging, and binary division. The `PetriDish` class manages a fixed-capacity array of microbes, handling feeding, dead cell cleanup, colony statistics, and turn-by-turn simulation updates while strictly validating all inputs.

## 2. How to Compile and Run
Open a terminal in the root folder of the project and run:

    javac -d out src/*.java
    java -cp out Main
    java -cp out PetriTests

## 3. Screenshots
### Main Simulation Output
![Main Output Part 1](docs/screenshots/main1.png)
![Main Output Part 2](docs/screenshots/main2.png)

### Unit Tests Output
![Tests Output](docs/screenshots/test.png)

## 4. Reflection Questions
1. **Why are there no setters for `species`, `energy`, and `generation`?**
   - `species` is declared `final` because a microbe's biological species is fixed when it is created and cannot change during its lifetime.
   - `energy` represents internal metabolic state and should only change through controlled biological actions (`eat()`, `live()`, and `divide()`), preventing external code from setting arbitrary or invalid energy values.
   - `generation` is a lineage counter automatically set to `1` for initial microbes or `generation + 1` upon division in `divide()`, so external code should not be able to alter evolutionary history.

2. **Why does `tick()` save `before = count`, even though a daughter (`energy <= 50`) could not divide in its first tick anyway?**
   - Saving `before = count` ensures that newly created daughter microbes appended to the end of the `slots` array are excluded from the current tick's loops and only begin living and dividing on the next tick. It also prevents unintended chain-reaction divisions within a single tick if division energy rules are ever changed in the future.

3. **One bug encountered and how it was fixed:**
   - When creating `Main`, I initially created a plain file without the `.java` extension, so `javac` could not recognize or compile it. Deleting the plain file and recreating it properly as a Java Class (`Main.java`) fixed the issue.

## 5. AI Use
Used Gemini to clarify Java syntax concepts (getters, setters, `@Override`, integer overflow prevention in `eat()`), review class logic against the specification, and organize test cases. All code was written, compiled, and tested manually in IntelliJ IDEA with IDE AI code completion disabled.
