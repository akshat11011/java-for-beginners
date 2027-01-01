# Week 2: Making decisions

**By the end, students can** use `if`, `else if`, `else` and `switch` to make a program choose what to do.

## Plan

| Session | Time | What to do |
|---|---|---|
| 1 | 10 min | Activity: stand up if (below) |
| 1 | 25 min | Explain comparisons and `if` / `else`, run `VotingAge.java` |
| 1 | 25 min | Exercises 1 and 2 |
| 2 | 10 min | Recap: predict the output of three `if` statements on the board |
| 2 | 20 min | Explain `&&`, `||` and `switch`, run `DayName.java` |
| 2 | 20 min | Exercise 3 |
| 2 | 10 min | Quiz |

## Activity: stand up if

Call out conditions: "Stand up if you are in Class 9 **and** you like cricket", then the same with **or**.
Discuss why more people stand for "or".

## Explanation

```java
if (marks >= 90) {
    System.out.println("Excellent");
} else if (marks >= 35) {
    System.out.println("Pass");
} else {
    System.out.println("Try again");
}
```

Java checks from top to bottom and runs only the **first** block that is true, so the order matters.

| Symbol | Meaning |
|---|---|
| `==` `!=` | equal, not equal |
| `<` `<=` `>` `>=` | less, less or equal, greater, greater or equal |
| `&&` | and: both must be true |
| `\|\|` | or: at least one must be true |
| `!` | not |

Use `switch` when you compare one value with a list of fixed choices.

## Common mistakes

- Using `=` (store) where `==` (compare) is needed
- Putting a semicolon straight after `if (...)`
- Checking `marks >= 35` before `marks >= 90`, so nobody gets "Excellent"
- Forgetting `break` in a `switch`

## Homework

Exercise 4, and draw a flowchart for deciding whether to carry an umbrella.
