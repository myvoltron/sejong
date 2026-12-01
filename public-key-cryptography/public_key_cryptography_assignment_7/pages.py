import tkinter as tk
from tkinter import ttk, messagebox
from elgamal import (
    get_random_modp_pair,
    generate_elgamal_keys,
    encrypt_elgamal,
    decrypt_elgamal,
)


class ElgamalApp(tk.Frame):
    def __init__(self, master):
        super().__init__(master)
        self.master = master
        self.create_widgets()

    def create_widgets(self):
        tk.Label(self, text="Select key size (bits):").pack(pady=5)
        self.key_size_var = tk.IntVar(value=512)
        key_sizes = [512, 1024, 2048, 3072, 4096]
        ttk.Combobox(
            self,
            textvariable=self.key_size_var,
            values=[str(k) for k in key_sizes],
            state="readonly",
        ).pack()

        tk.Label(self, text="Enter your message (lowercase letters only):").pack(pady=5)
        self.message_entry = tk.Entry(self, width=50)
        self.message_entry.pack(pady=5)

        tk.Button(self, text="Encrypt & Decrypt", command=self.encrypt_decrypt).pack(
            pady=10
        )

        self.result_text = tk.Text(self, height=30, width=100)
        self.result_text.pack(pady=10)

    def encrypt_decrypt(self):
        bits = self.key_size_var.get()
        message = self.message_entry.get().strip()

        if not message.isalpha() or not message.islower():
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

        x, e = generate_elgamal_keys(p, g)
        Y1, Y2, k, m = encrypt_elgamal(p, g, e, message)
        decrypted = decrypt_elgamal(p, x, Y1, Y2)

        self.result_text.delete("1.0", tk.END)
        self.result_text.insert(tk.END, f"Key Size: {bits} bits\n")
        self.result_text.insert(tk.END, f"Prime (p): {p}\n")
        self.result_text.insert(tk.END, f"Generator (g): {g}\n")
        self.result_text.insert(tk.END, f"Private Key (x): {x}\n")
        self.result_text.insert(tk.END, f"Public Key (e): {e}\n")
        self.result_text.insert(tk.END, f"Message as integer (m): {m}\n")
        self.result_text.insert(tk.END, f"Y1: {Y1}\n")
        self.result_text.insert(tk.END, f"Y2: {Y2}\n")
        self.result_text.insert(tk.END, f"Decrypted: {decrypted}\n\n")

        self.result_text.insert(tk.END, "[Attacker's View]\n")
        self.result_text.insert(
            tk.END, f"Given: p = {p}, g = {g}, e = {e}, Y1 = {Y1}, Y2 = {Y2}\n\n"
        )
        self.result_text.insert(
            tk.END,
            "Trying brute-force guesses for private key (showing first 1000 attempts):\n",
        )

        for guess in range(1, 1001):
            test_e = pow(g, guess, p)
            if test_e == e:
                guessed_message = decrypt_elgamal(p, guess, Y1, Y2)
                self.result_text.insert(
                    tk.END,
                    f"Correct guess! Private key x = {guess}\nRecovered message: {guessed_message}\n",
                )
                break
            else:
                try_guess = decrypt_elgamal(p, guess, Y1, Y2)
                self.result_text.insert(
                    tk.END, f"Guess {guess}: x = {guess}, result = {try_guess}\n"
                )

        self.result_text.insert(
            tk.END, "...Brute force attack is infeasible for large keys.\n"
        )

