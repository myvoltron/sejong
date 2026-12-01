import tkinter as tk
from tkinter import ttk, messagebox
from rsa import generate_rsa_keys, rsa_encrypt, rsa_decrypt


class RSAApp(tk.Frame):
    def __init__(self, master):
        super().__init__(master)
        self.master = master
        self.pack(fill="both", expand=True)
        self.create_widgets()

    def create_widgets(self):
        tk.Label(self, text="Select RSA Key Size (bits):").pack(pady=5)
        self.key_size_var = tk.IntVar(value=512)
        key_sizes = [512, 1024, 2048, 3072]
        ttk.Combobox(
            self,
            textvariable=self.key_size_var,
            values=[str(k) for k in key_sizes],
            state="readonly",
        ).pack()

        tk.Label(self, text="Enter plaintext:").pack(pady=5)
        self.message_entry = tk.Entry(self, width=50)
        self.message_entry.pack(pady=5)

        tk.Button(self, text="Encrypt & Decrypt", command=self.encrypt_decrypt).pack(
            pady=10
        )

        self.result_text = tk.Text(self, height=25, width=100)
        self.result_text.pack(pady=10)

    def encrypt_decrypt(self):
        bits = self.key_size_var.get()
        message = self.message_entry.get().strip()

        if not message:
            messagebox.showerror("Invalid Input", "Please enter a message.")
            return

        self.result_text.delete("1.0", tk.END)

        p, q, n, e, d = generate_rsa_keys(bits)
        cipher = rsa_encrypt(message, e, n)
        recovered = rsa_decrypt(cipher, d, n)

        self.result_text.insert(tk.END, f"RSA Key Size: {bits} bits\n")
        self.result_text.insert(tk.END, f"Prime p: {p}\n")
        self.result_text.insert(tk.END, f"Prime q: {q}\n")
        self.result_text.insert(tk.END, f"Modulus n: {n}\n")
        self.result_text.insert(tk.END, f"Public Exponent e: {e}\n")
        self.result_text.insert(tk.END, f"Private Exponent d: {d}\n\n")

        self.result_text.insert(tk.END, f"Original Message: {message}\n")
        self.result_text.insert(tk.END, f"Ciphertext (int): {cipher}\n")
        self.result_text.insert(tk.END, f"Decrypted Message: {recovered}\n")
