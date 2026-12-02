import tkinter as tk
from pages import ElgamalApp


def main():
    root = tk.Tk()
    root.title("ElGamal Encryption & Decryption Demo")
    root.geometry("800x600")

    app = ElgamalApp(root)
    app.pack(fill="both", expand=True)

    root.mainloop()


if __name__ == "__main__":
    main()

