import tkinter as tk
from pages import RSAApp


def main():
    root = tk.Tk()
    root.title("RSA Encryption Demo")
    root.geometry("900x600")
    app = RSAApp(root)
    app.mainloop()


if __name__ == "__main__":
    main()
