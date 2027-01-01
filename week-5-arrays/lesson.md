# Week 5: Arrays

**By the end, students can** store many values in one array, loop through them, and find a total, a maximum or a particular value.

## Plan

| Session | Time | What to do |
|---|---|---|
| 1 | 10 min | Activity: numbered chairs (below) |
| 1 | 25 min | Explain arrays and indexes, run `Fruits.java` |
| 1 | 25 min | Exercise 1 |
| 2 | 20 min | Run `HighestMarks.java` and trace it on the board |
| 2 | 30 min | Exercises 2 and 3 |
| 2 | 10 min | Quiz |

## Activity: numbered chairs

Five students sit in a row holding number cards, and the chairs are labelled 0 to 4.
Ask "Who is at index 2?" and "What is the last index?" Then find the highest card by walking along the row
and remembering only the best so far.

## Explanation

```java
int[] marks = {72, 88, 95, 60};
System.out.println(marks[0]);      // 72, the first value
System.out.println(marks.length);  // 4
```

Indexes start at **0**, so the last index is `length - 1`.

```java
for (int i = 0; i < marks.length; i++) {
    System.out.println(marks[i]);
}
```

When you do not need the index, the shorter form reads well: `for (int mark : marks)`.

`new int[5]` makes an array of five zeros that you can fill later. An array's size cannot change.

## Common mistakes

- Using `i <= marks.length`, which causes `ArrayIndexOutOfBoundsException`
- Mixing up the index (position) with the value stored there
- Starting a maximum at 0, which fails when every number is negative; start with the first value

## Homework

Exercise 4. To see searching and sorting move step by step, explore the AlgoVisual website.
