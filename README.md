# Calculator JFX API

A calculator built from scratch in Java with a JavaFX interface. The math
engine (`Calculator.java`) is a standalone API with no JavaFX code; the UI
just calls it.

![Calculator](Screenshot.png)

## How it works

Evaluating an expression happens in three steps:

1. Tokenize: evaluate() walks through the expression one character at a time and splits it into numbers and operators.
Square roots, percents, π, and negative signs are applied to each number here. 2+3×4 becomes [2.0, +, 3.0, *, 4.0]

2. Convert to postfix: toPostFix() uses the shunting-yard algorithm with an operator stack to reorder the tokens so that order of operations is built in.
[2.0, +, 3.0, *, 4.0] becomes [2.0, 3.0, 4.0, *, +]

3. Evaluate postfix: evaluatePostFix() reads the postfix list with a number stack.
Numbers are pushed; each operator pops two numbers, applies itself, and pushes the result. 2 3 4 * + becomes 2 12 +, then 14

## Project structure

src/main/java/com/example/calculatorjfxapi/
├── Calculator.java        # the math engine (no JavaFX)
├── CalcController.java    # handles button clicks and updates the display
├── CalcApplication.java   # starts the JavaFX window
└── Launcher.java          # entry point
src/main/resources/com/example/calculatorjfxapi/
└── calc-view.fxml         # layout made in Scene Builder
src/test/java/com/example/calculatorjfxapi/
└── CalculatorTest.java    # JUnit 5 tests


## How to run

Requirements: JDK 21 or newer. JavaFX and JUnit are downloaded automatically by Maven.

IntelliJ: open the project and run CalcApplication, or use the Maven panel → Plugins → javafx → javafx:run.
Command line (Windows): mvnw.cmd javafx:run
Command line (Mac/Linux): ./mvnw javafx:run
Running the tests
IntelliJ: Maven panel → Lifecycle → test
Command line: mvnw.cmd test (Windows) or ./mvnw test (Mac/Linux)

The 12 tests cover precedence, exponent associativity, parentheses, negatives, square roots, percents, π, and the error cases.


## Known limitations

-(2+3) and √(9) apply the - or √ to the first number inside the parentheses instead of the whole group.
-2^2 gives 4 instead of −4, because the negative sign is attached to the number before the exponent runs.
No implicit multiplication: 2π and 2(3) need an explicit ×.


## [CHANGELOG.md](https://github.com/JRDiveotitan/Calculator-JFX-API/blob/4dd8e99a94a302864be508cd715d3b96f459aaa4/CHANGELOG.md)
