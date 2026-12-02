import tkinter as tk
from pages import DiffieHellmanApp


def main():
    root = tk.Tk()
    root.title("Diffie-Hellman Key Exchange & Caesar Cipher Demo")
    root.geometry("800x600")

    app = DiffieHellmanApp(root)
    app.pack(fill="both", expand=True)

    root.mainloop()


if __name__ == "__main__":
    main()

