# Week 3: Loops

**By the end, students can** repeat code with `for` and `while`, and use a loop inside a loop to draw patterns.

## Plan

| Session | Time | What to do |
|---|---|---|
| 1 | 10 min | Activity: clap counter (below) |
| 1 | 25 min | Explain `for`, run `Countdown.java` |
| 1 | 25 min | Exercises 1 and 2 |
| 2 | 20 min | Explain `while`, run `GuessNumber.java` |
| 2 | 20 min | Nested loops: exercise 3, traced on the board first |
| 2 | 10 min | Students share their own patterns |
| 2 | 10 min | Quiz |

## Activity: clap counter

Write on the board: start at 1, stop after 5, add 1 each time. The class claps and counts.
Change one of the three parts and repeat. These are the three parts of a `for` loop.

## Explanation

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

| Part | Meaning |
|---|---|
| `int i = 1` | where to start |
| `i <= 5` | keep going while this is true |
| `i++` | what to do after each round |

Use `for` when you know how many times to repeat. Use `while` when you repeat **until something happens**,
such as the player guessing correctly.

In a nested loop, the inner loop finishes completely for every single step of the outer loop.

## Common mistakes

- An endless loop, because the value in the condition never changes (press Ctrl + C to stop it)
- Using `<` instead of `<=` and missing the last number
- Putting a semicolon after `for (...)`, so the loop does nothing
- Setting a total back to 0 inside the loop

## Homework

Exercise 4, and design one star pattern of your own.
