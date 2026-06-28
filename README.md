# 🏦 Banking System Java

A console-based banking management system built in Java, demonstrating a clean three-layer architecture (Model → Service → View) with full object persistence using Java serialization.

Built as a recovery project for the **Programación Orientada a Objetos** module at IES Abastos (DAM, 2024–25).

---

## 📌 What it does

The system simulates a real bank with two account types, two card types, client management, transaction history, interest calculation, and a complete activity report. All data persists between sessions using binary serialization.

```
--- MENÚ PRINCIPAL ---
1.  Ver saldo actual
2.  Ingresar dinero
3.  Retirar dinero
4.  Transferencia
5.  Historial de transacciones
6.  Retirar con tarjeta
7.  Transferir con tarjeta
8.  Ver operaciones pendientes (Crédito)
9.  Aplicar operaciones pendientes
10. Aplicar interés (Cuenta Ahorro)
11. Ver informe de actividad
12. Guardar y Salir
```

---

## 🏗️ Architecture

```
Modelo (Model)
├── CuentaBancaria (abstract)  → implements Comparable, Serializable
│   ├── CuentaCorriente
│   └── CuentaAhorro
├── Tarjeta (abstract)         → implements Comparable, Serializable
│   ├── TarjetaDebito
│   └── TarjetaCredito
├── Cliente                    → implements Comparable, Serializable
├── Transaccion                → implements Serializable
└── TipoOperacion (enum)       → INGRESO, RETIRADA, TRASPASO

Servicio (Service)
└── Banco                      → manages TreeSet collections + serialization

Vista (View)
└── Menu                       → user interaction loop
```

### Key design decisions

- **`CuentaBancaria` abstract class** implements `Comparable<CuentaBancaria>` (sorted by IBAN) and `Serializable` (full persistence). Declares `aplicarInteres()` as abstract — each account type implements it differently.
- **`Tarjeta` abstract class** follows the same pattern: abstract `retirar()` and `traspasar()` force each card type to define its own behaviour.
- **`Banco` service** uses three `TreeSet<>` collections — one each for clients, accounts, and cards. `TreeSet` automatically deduplicates and keeps all entries sorted, preventing duplicate IBANs or card numbers.
- **Serialization** saves the entire bank state (`clientes`, `cuentas`, `tarjetas`) to `datos.dat` using `ObjectOutputStream`. On startup, `cargardatos()` restores it with `ObjectInputStream`. The `transient` keyword is used correctly on `DateTimeFormatter` (which is not serializable).
- **2D activity table** in `Banco.mostrartabla()` builds a `double[clients][3]` matrix — columns for deposits, withdrawals, and transfers — and prints it formatted with `printf`.
- **`Menu` (View layer)** is completely separate from business logic. It only calls methods on `Banco` and the model classes — it never modifies data directly.

---

## 🧠 Java concepts demonstrated

| Concept | Where |
|---|---|
| Abstract class | `CuentaBancaria`, `Tarjeta` |
| Inheritance | `CuentaCorriente`, `CuentaAhorro extends CuentaBancaria` |
| Abstract method | `aplicarInteres()`, `retirar()`, `traspasar()` |
| `Comparable<T>` | `CuentaBancaria`, `Cliente`, `Tarjeta` |
| `Serializable` | All model classes |
| `transient` keyword | `DateTimeFormatter` in `Transaccion` |
| `TreeSet<>` — sorted, no duplicates | `clientes`, `cuentas`, `tarjetas` in `Banco` |
| `ArrayList<>` — index access | `listaClientes` in `mostrartabla()` |
| Object serialization (`ObjectOutputStream`) | `Banco.guardardatos()` |
| Object deserialization (`ObjectInputStream`) | `Banco.cargardatos()` |
| 2D array | Activity report table in `Banco.mostrartabla()` |
| Enum | `TipoOperacion` (INGRESO, RETIRADA, TRASPASO) |
| `equals()` + `hashCode()` | `Cliente`, `CuentaBancaria`, `Tarjeta` |
| `compareTo()` | All model classes — enables `TreeSet` ordering |
| Exception handling | `retirar()`, `traspasar()` throw + Menu catches |
| `LocalDateTime` + `DateTimeFormatter` | `Transaccion` timestamps |
| Javadoc (`@author`, `@version`, `@param`, `@return`) | All classes |
| 3-layer architecture (Model / Service / View) | Package structure |

---

## 📂 Project structure

```
banking-system-java/
├── src/
│   └── Recuperacion/
│       ├── Modelo/
│       │   ├── CuentaBancaria.java      # Abstract base account
│       │   ├── CuentaCorriente.java     # Current account
│       │   ├── CuentaAhorro.java        # Savings account (with interest)
│       │   ├── Tarjeta.java             # Abstract base card
│       │   ├── TarjetaDebito.java       # Debit card
│       │   ├── TarjetaCredito.java      # Credit card (pending operations)
│       │   ├── Cliente.java             # Bank client
│       │   ├── Transaccion.java         # Transaction record
│       │   └── TipoOperacion.java       # Enum: INGRESO / RETIRADA / TRASPASO
│       ├── Servicio/
│       │   └── Banco.java               # Business logic + serialization
│       └── Vista/
│           └── Menu.java                # Console UI
└── datos.dat                            # Auto-generated on first save
```

---

## ▶️ How to run

**Requirements:** Java 8 or higher

```bash
# Clone the repo
git clone https://github.com/NiranjanSCodes/banking-system-java.git
cd banking-system-java

# Compile
javac -d out src/Recuperacion/Modelo/*.java src/Recuperacion/Servicio/*.java src/Recuperacion/Vista/*.java

# Run
java -cp out Recuperacion.App
```

> On first run, the system creates two clients (Ana and Juan), two accounts, and two cards as default data. On exit (option 12), all data is saved to `datos.dat` and automatically restored on the next run.

---

## 💡 How the activity report works

Option 11 generates a formatted table showing each client's total deposits, withdrawals, and transfers:

```
Cliente         Ingresos     Retiradas    Transferencias
Ana             1500.0       200.0        300.0
Juan            300.0        0.0          0.0
```

This is built using a 2D `double[][]` array indexed by client position in the `TreeSet`.

---

## 👨‍💻 Author

**Niranjan Sharma**
DAM Student · IES Abastos, Valencia, Spain
[GitHub](https://github.com/NiranjanSCodes) · [LinkedIn](https://www.linkedin.com/in/niranjan-sharma-b9bb282ba)

---

## 📄 Licence

This project was created for educational purposes as part of the DAM curriculum at IES Abastos.
