# Bitwise Operations Truth Tables

## 1. AND (&)

Returns `1` only if both bits are `1`.

| A | B | A & B |
|---|---|-------|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

Example:
```text
1101
1011
----
1001
```

---

## 2. OR (|)

Returns `1` if at least one bit is `1`.

| A | B | A \| B |
|---|---|--------|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 1 |

Example:
```text
1101
1011
----
1111
```

---

## 3. XOR (^)

Returns `1` only if bits are different.

| A | B | A ^ B |
|---|---|-------|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Example:
```text
1101
1011
----
0110
```

Useful properties:

```text
x ^ 0 = x
x ^ x = 0
x ^ y ^ y = x
```

---

## 4. NOT (~)

Flips every bit.

| A | ~A |
|---|----|
| 0 | 1 |
| 1 | 0 |

Example (8-bit):

```text
00001101
~~~~~~~~
11110010
```

Java uses 32-bit two's complement:

```java
~5
```

```text
5  = 00000000 00000000 00000000 00000101
~5 = 11111111 11111111 11111111 11111010
```

Result:

```java
~5 == -6
```

---

# Shift Operators

## 5. Left Shift (<<)

Moves bits left and fills right side with `0`s.

```text
5 << 1

00000101
00001010
```

Result:

```text
5 << 1 = 10
```

Rule:

```text
x << n ≈ x × 2ⁿ
```

---

## 6. Signed Right Shift (>>)

Moves bits right and preserves sign bit.

Positive number:

```text
8 >> 1

00001000
00000100
```

Result:

```text
8 >> 1 = 4
```

Negative number:

```text
-8 >> 1 = -4
```

Rule:

```text
x >> n ≈ x / 2ⁿ
```

---

## 7. Unsigned Right Shift (>>>)

Moves bits right and fills left side with `0`s.

Example:

```java
-8 >>> 1
```

Before:

```text
11111111 11111111 11111111 11111000
```

After:

```text
01111111 11111111 11111111 11111100
```

Produces a large positive value.

---

# Quick Summary

| Operator | Name | Meaning |
|-----------|--------|----------|
| `&` | AND | Both bits must be 1 |
| `|` | OR | At least one bit is 1 |
| `^` | XOR | Bits are different |
| `~` | NOT | Flip bits |
| `<<` | Left Shift | Shift left, fill 0 |
| `>>` | Signed Right Shift | Shift right, keep sign |
| `>>>` | Unsigned Right Shift | Shift right, fill 0 |

---

# Common Interview Tricks

## Check Even/Odd

```java
(n & 1) == 0
```

| n | n & 1 | Result |
|---|------|---------|
| 4 | 0 | Even |
| 5 | 1 | Odd |

---

## Swap Without Temp Variable

```java
a = a ^ b;
b = a ^ b;
a = a ^ b;
```

---

## Multiply by 2

```java
n << 1
```

---

## Divide by 2

```java
n >> 1
```

---

## Turn Off Rightmost Set Bit

```java
n & (n - 1)
```

Example:

```text
n     = 101100
n - 1 = 101011
----------------
        101000
```

---

## Check Power of Two

```java
(n > 0) && ((n & (n - 1)) == 0)
```

Examples:

```text
8  -> true
16 -> true
12 -> false
```