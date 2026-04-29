
1. Kelas Abstract (Abstract Class)

##  Konsep Inti

* `abstract class` = kelas yang **tidak bisa dibuat objeknya**
* Digunakan sebagai **template / blueprint umum**
* Bisa punya:

  * method **abstract (tanpa isi)**
  * method **biasa (punya isi)**

---

## Karakteristik

* Tidak bisa:

  ```java
  Employee e = new Employee();
  ```

* Harus diturunkan:

  ```java
  class SalariedEmployee extends Employee
  ```

* Subclass **WAJIB override** method abstract

---

## Tujuan Penggunaan

* Menghindari duplikasi kode
* Menyediakan struktur umum
* Memaksa subclass mengikuti aturan tertentu

---

## Contoh Struktur

```java
abstract class Employee {
    abstract double hitungGaji(); // tanpa isi
}
```

```java
class SalariedEmployee extends Employee {
    double hitungGaji() {
        return 5000000;
    }
}
```

---

## Catatan Penting

* Abstract class **boleh punya atribut**
* Abstract class **boleh punya constructor**
* Bisa mix:

  * method abstract
  * method non-abstract

---

# **2. Interface**

## Konsep Inti

* Interface = **kontrak perilaku**
* Hanya berisi:

  * method tanpa isi
  * konstanta

---

## Karakteristik Utama

* Semua method:

  ```java
  public abstract (implicit)
  ```
* Semua atribut:

  ```java
  public static final
  ```
* Tidak punya constructor ❌

---

## Fungsi

* Menentukan **apa yang bisa dilakukan object**
* Bukan bagaimana caranya

---

## Contoh

```java
interface Payable {
    double getPaymentAmount();
}
```

```java
class Invoice implements Payable {
    public double getPaymentAmount() {
        return 100000;
    }
}
```

---

# **3. Perbedaan Abstract Class vs Interface**

| Aspek       | Abstract Class | Interface                                       |
| ----------- | -------------- | ----------------------------------------------- |
| Object      |  tidak bisa    | tidak bisa                                    |
| Method      | bisa ada isi   | tidak ada isi (default Java 8 ada pengecualian) |
| Atribut     | bebas          | konstanta                                       |
| Constructor | ada            | tidak ada                                     |
| Inheritance | 1 saja         | bisa banyak                                     |

---

# **4. Inheritance vs Interface**

## Abstract Class → "IS-A"

```java
class Manager extends Employee
```

## Interface → "CAN-DO"

```java
class Invoice implements Payable
```

---

# **5. Multiple Inheritance (Kelebihan Interface)**

Java TIDAK bisa:

```java
class A extends B, C 
```

Tapi bisa:

```java
class A implements B, C 
```

---

#  **6. UML Insight (Yang sering keluar di soal)**

* Abstract class → *italic*
* Interface → <<interface>>
* Implementasi → panah putus-putus (realization)

---

# **7. Hubungan dengan OOP Pillars**

| Pilar OOP     | Implementasi               |
| ------------- | -------------------------- |
| Abstraction   | abstract class & interface |
| Encapsulation | modifier (private, public) |
| Inheritance   | extends                    |
| Polymorphism  | override & implement       |

---

# **8. Kapan Pakai Apa? (Praktis)**

## Gunakan Abstract Class jika:

* Ada **shared code**
* Ada **default behavior**
* Struktur objek mirip

## Gunakan Interface jika:

* Hanya butuh **kontrak**
* Ingin **flexibility tinggi**
* Butuh multiple inheritance

---

# **9. Kesalahan Umum Mahasiswa**

*  Menganggap interface punya constructor
*  Tidak override method interface
*  Menggunakan abstract class tapi tidak ada abstract method
*  Salah bedakan `extends` vs `implements`

---

# **10. Ringkasan**


Abstract Class:
- Tidak bisa diinstansiasi
- Bisa punya method isi & kosong
- Digunakan untuk inheritance

Interface:
- Hanya kontrak
- Semua method abstract
- Bisa multiple inheritance

Keyword:
- extends → class ke class
- implements → class ke interface
```

---
