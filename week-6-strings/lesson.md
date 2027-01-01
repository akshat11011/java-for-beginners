# Week 6: Strings

**By the end, students can** look at text letter by letter, compare it correctly and build new text.

## Plan

| Session | Time | What to do |
|---|---|---|
| 1 | 10 min | Activity: secret code (below) |
| 1 | 25 min | Explain common String methods, run `StringTools.java` |
| 1 | 25 min | Exercise 1 |
| 2 | 20 min | Run `SecretCode.java` and decode a message |
| 2 | 30 min | Exercises 2 and 3 |
| 2 | 10 min | Quiz |

## Activity: secret code

Students shift each letter of their name by one (A becomes B, B becomes C) and swap papers to decode.
In session 2, the program does the same thing.

## Explanation

A String is a row of characters with indexes starting at 0, much like an array.

| Code | Result for `String s = "Java";` |
|---|---|
| `s.length()` | `4` |
| `s.charAt(0)` | `'J'` |
| `s.toUpperCase()` | `"JAVA"` |
| `s.substring(0, 2)` | `"Ja"` (index 2 is not included) |
| `s.contains("av")` | `true` |
| `s.equals("java")` | `false` (capitals matter) |
| `s.equalsIgnoreCase("java")` | `true` |

Compare text with `equals`, not `==`. `==` asks whether two variables point to the same object, not
whether the letters match.

Strings never change. `s.toUpperCase()` makes a **new** String, so save it: `s = s.toUpperCase();`

## Common mistakes

- Comparing with `==`
- Writing `length` without brackets for a String (arrays have `length`, Strings have `length()`)
- Mixing `'a'` (one character) with `"a"` (text)

## Homework

Exercise 4, and find three words that are palindromes.
