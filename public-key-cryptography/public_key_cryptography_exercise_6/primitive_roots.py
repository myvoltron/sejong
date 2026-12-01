def is_primitive_root(b: int, m: int) -> bool:
    results = set()
    for i in range(1, m):
        val = pow(b, i, m)
        if val in results:
            return False
        results.add(val)
    return len(results) == m - 1


def list_primitive_roots(m: int) -> list:
    roots = [b for b in range(1, m) if is_primitive_root(b, m)]
    return roots


def mod_table_with_primitive_root_check(m: int):
    print(f"\nTable of b^i mod {m} (1 ≤ b < {m}, 1 ≤ i < {m})")
    print("Primitive roots will be marked with *\n")

    # Header row
    header = ["b^i"] + [str(i) for i in range(1, m)]
    print("\t".join(header))

    for b in range(1, m):
        row = [f"{b}*" if is_primitive_root(b, m) else str(b)]
        for i in range(1, m):
            row.append(str(pow(b, i, m)))
        print("\t".join(row))


if __name__ == "__main__":
    m = int(input("Please input a prime number: "))
    if m < 3:
        print("Please enter a prime number greater than 2.")
    else:
        mod_table_with_primitive_root_check(m)
        roots = list_primitive_roots(m)
        print(f"Primitive roots modulo {m}: {roots}")
