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
    g = int(input("Please input a primitive root (g): "))

    if not is_primitive_root(g, p):
        sys.exit("Please input another g value. It is not a primitive root.")

    print(f"the number {g} is primitive root! in modulo {p}")
    # Generate random secret keys a, b < p
    x_a = random.randint(1, p - 1)
    y_a = random.randint(1, p - 1)
    print(f"Randomly generated secret key x_a: {x_a}")
    print(f"Randomly generated secret key y_a: {y_a}")

    # Public values
    a = pow(g, x_a, p)
    b = pow(g, y_a, p)

    # Shared secret key
    s_key = pow(b, x_a, p)

    print(f"Generated shared key: {s_key} (mod {p})")

    plaintext = input("Please input a plaintext (lowercase only): ")
    ciphertext = shift_encrypt(plaintext, s_key)
    print("Encrypted ciphertext:", ciphertext)
