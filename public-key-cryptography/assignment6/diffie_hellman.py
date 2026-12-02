import json
import random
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


def gcd(a: int, b: int) -> int:
    while b:
        a, b = b, a % b
    return a


def generate_shared_secret(
    g: int, p: int, private_key_a: int, private_key_b: int
) -> Tuple[int, int, int]:
    public_key_a = pow(g, private_key_a, p)
    public_key_b = pow(g, private_key_b, p)
    shared_key = pow(public_key_b, private_key_a, p)
    return public_key_a, public_key_b, shared_key


def shift_encrypt(text: str, key: int) -> str:
    result = ""
    for char in text:
        if char.isalpha() and char.islower():
            shifted = (ord(char) - ord("a") + key) % 26
            result += chr(ord("a") + shifted)
        else:
            result += char
    return result


def shift_decrypt(ciphertext: str, key: int) -> str:
    return shift_encrypt(ciphertext, -key)


def brute_force_attempt(
    g: int, p: int, public_a: int, public_b: int, ciphertext: str
) -> Tuple[int, str]:
    for guess in range(1, p):
        if pow(g, guess, p) == public_b:
            shared_key = pow(public_a, guess, p)
            shift = shared_key % 26
            plaintext = shift_decrypt(ciphertext, shift)
            return guess, plaintext
    return -1, ""

