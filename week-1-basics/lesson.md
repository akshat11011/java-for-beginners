# Week 1: Output, variables and input

**By the end, students can** print text, store values in variables, do arithmetic and read input from the keyboard.

## Plan

| Session | Time | What to do |
|---|---|---|
| 1 | 10 min | Activity: human robot (below) |
| 1 | 20 min | Run `Hello.java`, then change the messages |
| 1 | 20 min | Explain variables and types |
| 1 | 10 min | Exercise 1 |
| 2 | 10 min | Recap: what type would you use for an age, a price, a name? |
| 2 | 20 min | Run `Greeting.java` and explain `Scanner` |
| 2 | 20 min | Exercises 2 and 3 |
| 2 | 10 min | Quiz |

## Activity: human robot

One student is a robot. The class gives instructions to walk to the door, and the robot does exactly what is said.
The point: a computer follows instructions exactly and in order, and does not guess what you meant.

## Explanation

A Java program starts at `main`. `System.out.println` prints one line.

```java
System.out.println("Hello!");
```

A **variable** is a labelled box that holds a value. The **type** says what kind of value fits.

| Type | Holds | Example |
|---|---|---|
| `int` | whole numbers | `int age = 14;` |
| `double` | decimal numbers | `double price = 49.5;` |
| `String` | text | `String name = "Asha";` |
| `boolean` | true or false | `boolean isOpen = true;` |

Arithmetic uses `+ - * /` and `%` (the remainder). Dividing two `int` values drops the decimal part:
`7 / 2` is `3`, but `7 / 2.0` is `3.5`.

## Common mistakes

- Missing semicolon at the end of a line
- Writing `system` instead of `System` (Java cares about capital letters)
- Using `/` on two whole numbers and expecting a decimal
- Forgetting the quotes around text

## Homework

Exercise 4, and write a program that prints five facts about yourself using variables.
