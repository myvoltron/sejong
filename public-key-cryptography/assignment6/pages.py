import tkinter as tk
from tkinter import ttk, messagebox
from diffie_hellman import (
    get_random_modp_pair,
    generate_shared_secret,
    shift_encrypt,
    shift_decrypt,
)
import random


class DiffieHellmanApp(tk.Frame):
    def __init__(self, master):
        super().__init__(master)
        self.master = master
        self.create_widgets()

    def create_widgets(self):
        # Key size selection
        tk.Label(self, text="Select key size (bits):").pack(pady=5)
        self.key_size_var = tk.IntVar(value=512)
        key_sizes = [512, 1024, 2048, 3072]
        ttk.Combobox(
            self,
            textvariable=self.key_size_var,
            values=[str(k) for k in key_sizes],
            state="readonly",
        ).pack()

        # Plaintext input
        tk.Label(self, text="Enter your message (lowercase letters only):").pack(pady=5)
        self.plaintext_entry = tk.Entry(self, width=50)
        self.plaintext_entry.pack(pady=5)

        # Encrypt/Decrypt buttons
        tk.Button(self, text="Encrypt & Decrypt", command=self.encrypt_decrypt).pack(
            pady=10
        )

        # Results
        self.result_text = tk.Text(self, height=30, width=100)
        self.result_text.pack(pady=10)

    def encrypt_decrypt(self):
        bits = self.key_size_var.get()
        text = self.plaintext_entry.get().strip()

        if not text.isalpha() or not text.islower():
            messagebox.showerror(
                "Invalid input", "Only lowercase alphabetic strings allowed."
            )
            return

        try:
            p, g = get_random_modp_pair(bits)
        except Exception as e:
            messagebox.showerror(
                "Error", f"Could not find group for {bits} bits: {str(e)}"
            )
            return

        # Random private keys
        a = random.randint(2, p - 2)
        b = random.randint(2, p - 2)
        public_a, public_b, shared_key = generate_shared_secret(g, p, a, b)
        shift = shared_key % 26

        ciphertext = shift_encrypt(text, shift)
        decrypted = shift_decrypt(ciphertext, shift)

        # Display results
        self.result_text.delete("1.0", tk.END)
        self.result_text.insert(tk.END, f"Key Size: {bits} bits\n")
        self.result_text.insert(tk.END, f"Prime (p): {p}\n")
        self.result_text.insert(tk.END, f"Generator (g): {g}\n")
        self.result_text.insert(tk.END, f"Private Key A: {a}\n")
        self.result_text.insert(tk.END, f"Private Key B: {b}\n")
        self.result_text.insert(tk.END, f"Public Key A: {public_a}\n")
        self.result_text.insert(tk.END, f"Public Key B: {public_b}\n")
        self.result_text.insert(tk.END, f"Shared Key: {shared_key}\n")
        self.result_text.insert(tk.END, f"Shift Key (mod 26): {shift}\n\n")
        self.result_text.insert(tk.END, f"Plaintext: {text}\n")
        self.result_text.insert(tk.END, f"Ciphertext: {ciphertext}\n")
        self.result_text.insert(tk.END, f"Decrypted: {decrypted}\n\n")

        # Attacker view
        self.result_text.insert(tk.END, "[Attacker's View]\n")
        self.result_text.insert(
            tk.END,
            f"Given: p = {p}, g = {g}, A = {public_a}, B = {public_b}, Ciphertext = {ciphertext}\n",
        )
        self.result_text.insert(
            tk.END,
            "Trying brute-force guesses for private key (showing first 1000 attempts):\n",
        )

        for guess in range(1, 1001):
            test_shared = pow(public_a, guess, p)
            test_shift = test_shared % 26
            test_plain = shift_decrypt(ciphertext, test_shift)
            self.result_text.insert(
                tk.END,
                f"Guess {guess}: shared={test_shared}, shift={test_shift}, result={test_plain}\n",
            )

        self.result_text.insert(
            tk.END, "...Brute force attack is infeasible for large keys.\n"
        )
