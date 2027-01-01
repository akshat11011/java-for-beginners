# Week 7: Classes and objects

**By the end, students can** write a class with fields, a constructor and methods, and create objects from it.

## Plan

| Session | Time | What to do |
|---|---|---|
| 1 | 10 min | Activity: design a student card (below) |
| 1 | 25 min | Explain class, object and constructor, run `StudentDemo.java` |
| 1 | 25 min | Exercise 1 |
| 2 | 20 min | Explain `private` and methods that protect data, run `BankDemo.java` |
| 2 | 30 min | Exercises 2 and 3 |
| 2 | 10 min | Quiz |

## Activity: design a student card

Everyone draws the same blank ID card with spaces for name, class and marks, then fills in their own.
The blank design is the **class**. Each filled-in card is an **object**.

## Explanation

```java
class Student {
    String name;              // field: what it knows
    int marks;

    Student(String name, int marks) {   // constructor: runs when we use "new"
        this.name = name;
        this.marks = marks;
    }

    boolean hasPassed() {     // method: what it can do
        return marks >= 35;
    }
}

Student asha = new Student("Asha", 82);
System.out.println(asha.hasPassed());
```

`this.name` means the field of this object; plain `name` is the value passed in.

These methods have no `static`, because each object answers using its own data.

Marking a field `private` means only code inside the class can change it. A bank account can then refuse
a withdrawal that is too large. This idea is called **encapsulation**.

## Common mistakes

- Forgetting `new`
- Writing `name = name;` instead of `this.name = name;`
- Giving the constructor a return type such as `void`, which turns it into an ordinary method
- Calling an object's method on the class: `Student.hasPassed()`

## Homework

Exercise 4, and choose a final project for week 8.
