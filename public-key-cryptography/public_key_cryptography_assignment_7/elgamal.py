import random
import json
from typing import Tuple

MODP_GROUP_FILE = "modp_groups.json"


def load_modp_groups() -> dict:
    with open(MODP_GROUP_FILE, "r") as f:
        return json.load(f)


def get_random_modp_pair(bits: int) -> Tuple[int, int]:
    """
    Load MODP group (p, g) pairs from JSON file and return a random one for given key size.
    """
    all_groups = load_modp_groups()
    group = all_groups.get(str(bits))
    if not group:
        raise ValueError(f"No MODP group available for {bits} bits.")

    choice = random.choice(group)
    return int(choice["p"], 16), int(choice["g"], 16)


def modinv(a: int, m: int) -> int:
    # Extended Euclidean Algorithm for modular inverse
    m0, x0, x1 = m, 0, 1
    if m == 1:
        return 0
    while a > 1:
        q = a // m
        a, m = m, a % m
        x0, x1 = x1 - q * x0, x0
    return x1 + m0 if x1 < 0 else x1


def generate_elgamal_keys(p: int, g: int) -> Tuple[int, int]:
    x = random.randint(2, p - 2)  # private key
    e = pow(g, x, p)  # public key
    return x, e


def encrypt_elgamal(p: int, g: int, e: int, message: str) -> Tuple[int, int, int, int]:
    m = sum(ord(c) for c in message)  # 간단한 평문 숫자화
    while True:
        k = random.randint(2, p - 2)
        Y1 = pow(g, k, p)
        shared = pow(e, k, p)
        if shared != 0:
            break  # 유효한 공유키일 때만 탈출

    Y2 = (m * shared) % p
    return Y1, Y2, shared, m


def decrypt_elgamal(p: int, x: int, Y1: int, Y2: int) -> str:
    s = pow(Y1, x, p)
    s_inv = modinv(s, p)
    m = (Y2 * s_inv) % p
    m_bytes = m.to_bytes((m.bit_length() + 7) // 8, byteorder="big")
    try:
        return m_bytes.decode()
    except UnicodeDecodeError:
        return "It is not valid key!!"


def brute_force_elgamal(
    p: int, g: int, e: int, Y1: int, Y2: int, max_attempts: int = 1000
) -> Tuple[int, str]:
    for guess in range(1, max_attempts + 1):
        if pow(g, guess, p) == e:
            return guess, decrypt_elgamal(p, guess, Y1, Y2)
    return -1, "<key not found>"
