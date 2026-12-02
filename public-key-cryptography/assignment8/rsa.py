import random
from typing import Tuple


# --- Helper functions ---
def gcd(a: int, b: int) -> int:
    while b:
        a, b = b, a % b
    return a


def modinv(a: int, m: int) -> int:
    # Extended Euclidean Algorithm
    m0, x0, x1 = m, 0, 1
    while a > 1:
        q = a // m
        a, m = m, a % m
        x0, x1 = x1 - q * x0, x0
    return x1 + m0 if x1 < 0 else x1


def is_prime(n: int, k: int = 5) -> bool:
    if n < 2:
        return False
    if n in (2, 3):
        return True
    if n % 2 == 0:
        return False

    # Miller-Rabin
    r, s = 0, n - 1
    while s % 2 == 0:
        r += 1
        s //= 2

    for _ in range(k):
        a = random.randrange(2, n - 1)
        x = pow(a, s, n)
        if x in (1, n - 1):
            continue
        for _ in range(r - 1):
            x = pow(x, 2, n)
            if x == n - 1:
                break
        else:
            return False
    return True


def generate_large_prime(bits: int) -> int:
    while True:
        candidate = random.getrandbits(bits)
        candidate |= (1 << bits - 1) | 1  # ensure high and low bits set
        if is_prime(candidate):
            return candidate


# --- RSA Key Generation ---
def generate_rsa_keys(bits: int) -> Tuple[int, int, int, int, int]:
    p = generate_large_prime(bits // 2)
    q = generate_large_prime(bits // 2)
    n = p * q
    phi = (p - 1) * (q - 1)
    e = 65537
    while gcd(e, phi) != 1:
        e = random.randrange(3, phi, 2)
    d = modinv(e, phi)
    return p, q, n, e, d


# --- RSA Encrypt/Decrypt ---
def rsa_encrypt(message: str, e: int, n: int) -> int:
    m = int.from_bytes(message.encode("utf-8"), byteorder="big")
    return pow(m, e, n)


def rsa_decrypt(cipher: int, d: int, n: int) -> str:
    m = pow(cipher, d, n)
    return m.to_bytes((m.bit_length() + 7) // 8, byteorder="big").decode(
        "utf-8", errors="replace"
    )
