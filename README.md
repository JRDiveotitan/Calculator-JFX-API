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


## Changelog

Initial Launch 10/27/2026:
Calculator API is basic can perform basic task such as addition, subtraction, multiplication, and division expressions


Update 11/1/2026:
Added exponents (power button "^") to the calculator.


Update 11/9/2026:
Added square roots to the calculator.
Bug found with negative numbers


Update 11/17/2026:
Added the ability to input negative numbers.
They work properly with all current signs.


Update 11/19/2026:
Added Percents and PI to the calculator
Note: As of right now, you have to do 5 * PI instead of 5PI


Update 11/27/2026:
Changed visuals of the calculator to be more distinguishable and appealing


Update 12/11/2026:
Updated the result to appear as a integer if no decimal needed.
Also adjust the flow of inputting expressions. If an expression was just evaluated:
onDigitClick will make the display blank first
or
if onOperatorClick the display will show the previous result and the new operator.


Update 12/17/2026:
Bug Fix:
Bug found where clicking Enter again after a result (display showing `2+3 = 5`) caused an Error.
 -Fixed by returning early in `onEqualsClick` when `justEvaluated` is true.

Changes: moving away from left to right evaluating and moving to Order of Operations (PEMDAS)
Before: 2+3x4 = 20
Now: 2+3x4 = 14

Removed from evaluate():
 -double result = 0;
 -char op = '+';
 -result = apply(result, op, value);
 -op = ch;

Added to evaluate(): now builds a tokens list and returns evaluatePostFix(toPostFix(tokens))
 -List<String> tokens = new ArrayList<>();
 -tokens.add(String.valueOf(value));
 -boolean isOperator = !Character.isDigit(ch) && ch != 'π' && ch != '%';
 -if (isOperator) {
    tokens.add(String.valueOf(ch);
  }

Added Helpers:
 -isOperator(String token) - determines if the token is a number or an operation
 -precedence(String op) - determines how strong the operator is to determine priority
 -shouldPop(String top, String current) - determines which operator to use first by calling precedence()

Important Methods:
 -toPostFix(List<String> tokens) - takes the expression in "inFix" form and turns it into "postFix" form
    example: 2+3x4 becomes 2 3 4 x +

 -evaluatePostFix(List<String> postFix) - takes the postFix form and evaluates it
    example: 2 3 4 x +
    The numbers will get put into a stack as such top -> 4, 3, 2 <- bottom
    When it reaches an operator (x) it will take the operator, pop the 2 latest numbers, and perform the operation
    So 3 x 4 = 12, then after, 12 will be put back onto the stack as such top -> 12, 2 <- bottom
    Then, 2 + 12 = 14, 14 will be put onto the stack, then, as the last number, will be popped off and returned


Update 12/19/2026:
Changes: added parentheses support
Before: no way to group operations
Now: (2+3)x4 = 20, 2x(3+4) = 14

Added buttons:
 -( and ) - both use onDigitClick, so pressing ( after a result starts a new expression

Added to evaluate():
 -boolean afterClose - true when the last token added was a )
 -if (ch == '(') - adds ( as its own token
 -sign check now includes !afterClose so (2+3)-1 is subtraction, not a negative
 -finish block only adds a number if number has digits
     Why? - after a ), the next operator has no number in front of it
     example: in (2+3)x4, the 3 is used at the ), so number is empty when x arrives
 -still throws "Missing number" for cases like 5++3

Added to toPostFix():
 -( is always pushed onto the stack
 -) pops operators into the output until it reaches (, then throws the ( away
 -precedence of ( is 0, so normal operators never pop it
 -error if a ) has no matching ( or a ( is never closed
     example: (2+3)x4
     tokens:  ( 2 + 3 ) x 4
     postFix: 2 3 + 4 x
     Then: 2 + 3 = 5, then 5 x 4 = 20

Known limitations:
 --(2+3) and √(9) apply the - or √ to the first number inside the
  parentheses instead of the whole group


Update 12/20/2026:
Added CalculatorTest with 12 JUnit 5 tests
Added maven-surefire-plugin 3.2.5 so Maven runs JUnit 5 tests
Changed module-info.java to opens com.example.calculatorjfxapi; so JUnit can access the test classes
Removed debug print statements