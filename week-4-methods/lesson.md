# Week 4: Methods

**By the end, students can** write their own methods, pass values in and return a result.

## Plan

| Session | Time | What to do |
|---|---|---|
| 1 | 10 min | Activity: the juice machine (below) |
| 1 | 25 min | Explain methods and parameters, run `Cheer.java` |
| 1 | 25 min | Exercise 1 |
| 2 | 20 min | Explain `return`, run `Discount.java` |
| 2 | 30 min | Exercises 2 and 3 |
| 2 | 10 min | Quiz |

## Activity: the juice machine

Draw a machine. Put in an orange and out comes orange juice; put in a mango and out comes mango juice.
What goes in is the **parameter**, what comes out is the **return value**, and we can use the machine as often as we like.

## Explanation

```java
static int add(int a, int b) {
    return a + b;
}
```

| Part | Meaning |
|---|---|
| `int` | the type of the answer |
| `add` | the method's name |
| `int a, int b` | the values it needs |
| `return` | sends the answer back and ends the method |

Use `void` when a method does something but sends nothing back. We write `static` so that `main` can call
the method directly; week 7 explains the other kind.

Why bother? You write the code once, use it many times, and fix mistakes in one place.

## Common mistakes

- Writing a method but never calling it
- Ignoring the returned value: `add(2, 3);` prints nothing by itself
- Writing one method inside another
- Printing the answer when the method should return it

## Homework

Exercise 4, and rewrite one week 3 solution so that it uses a method.
