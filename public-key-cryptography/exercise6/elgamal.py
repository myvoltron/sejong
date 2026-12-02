import random
import sys


def is_primitive_root(b: int, m: int) -> bool:
    results = set()
    for i in range(1, m):
        val = pow(b, i, m)
        if val in results:
            return False
        results.add(val)
    return len(results) == m - 1


def shift_encrypt(text: str, key: int) -> str:
    """
    Encrypts a lowercase alphabetic string using shift (Caesar) cipher.
    Only shifts letters a–z, leaves other characters unchanged.
    """
    result = ""
    for char in text:
        if char.isalpha() and char.islower():
            shifted = (ord(char) - ord("a") + key) % 26
            result += chr(ord("a") + shifted)
        else:
            result += char
    return result


if __name__ == "__main__":
    p = int(input("Please input a prime number (p): "))
    h = random.randint(1, p - 1)
    print(f"Randomly generated h value: {h}")
    d = random.randint(1, p - 1)
    print(f"Randomly generated d value: {d}")

    e = pow(h, d, p)
    print(f"Generated e value: {e}")

    m = int(input("Please input a plaintext as number: "))

    k = random.randint(1, p - 1)
    y_1 = pow(h, k, p)
    y_2 = (m * e**k) % p

    print(f"Randomly generated k value: {k}")
    print(f"Generated Y1: {y_1}")
    print(f"Generated Y2 by message of {m}: {y_2}")

    plaintext = y_2 * 
