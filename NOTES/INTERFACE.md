Bayangin **interface itu kayak “aturan main”**.

Contoh:

> “Semua pemain HARUS bisa jalan() dan lompat()”

Tapi:

* **gimana cara jalannya? → tiap objek beda**
* **gimana lompatnya? → terserah implementasi**

---

# **1. Sebelum Java 8**

Interface itu:

* HANYA boleh isi:

```java
void jalan();
void lompat();
```

 Tidak boleh ada isi method
 Jadi kelas yang pakai interface **WAJIB bikin sendiri isinya**

---

# **2. Setelah Java 8 (ini yang baru & penting)**

Sekarang interface boleh punya:

##  1. **Default Method**

Method yang **sudah ada isi defaultnya**

### Contoh gampang:

```java
interface MyInterface {
    default void sapa() {
        System.out.println("Halo!");
    }
}
```

Artinya:

* Class yang implement **tidak wajib bikin method ini**
* Bisa langsung dipakai

---

### Analoginya:

> Dosen kasih jawaban default
> Kalau mahasiswa mau pakai → silakan
> Kalau mau ubah → boleh

---

## 2. **Static Method**

Method milik interface, bukan milik objek

### Contoh:

```java
interface MyInterface {
    static void info() {
        System.out.println("Ini info");
    }
}
```

Cara pakainya:

```java
MyInterface.info();
```

BUKAN:

```java
obj.info();
```

---

# **Perbedaan penting (ini sering bikin salah)**

| Jenis Method    | Perlu di-override?       | Cara panggil   |
| --------------- | ------------------------ | -------------- |
| abstract method |  wajib                   | dari objek     |
| default method  |  tidak wajib             | dari objek     |
| static method   |  tidak bisa di-override  | dari interface |

---

#  **Contoh sederhana gabungan**

```java
interface MyInterface {

    // default method
    default void halo() {
        System.out.println("Halo dari default method");
    }

    // static method
    static void info() {
        System.out.println("Ini static method");
    }

    // abstract method
    void tampil();
}
```

```java
class Contoh implements MyInterface {

    // wajib karena abstract
    public void tampil() {
        System.out.println("Implementasi tampil()");
    }
}
```

```java
public class Main {
    public static void main(String[] args) {
        Contoh c = new Contoh();

        c.halo();        // dari default
        c.tampil();      // dari implementasi
        MyInterface.info(); // dari static
    }
}
```

---

# **3. Kenapa Java nambah default & static?**

Supaya:

* Bisa nambah method baru ke interface
* TANPA merusak class lama

### Masalah sebelum Java 8:

Kalau nambah method:

```java
void baru();
```

Semua class implement harus diubah → ribet

### Solusi:

```java
default void baru() { }
```

Class lama tetap aman

---

# **4. Ringkasan**

Interface sekarang bisa punya:

1. Abstract method → wajib diisi
2. Default method → sudah ada isi (opsional override)
3. Static method → dipanggil dari interface

Keyword:
- default → ada isi
- static → milik interface
```

---

#  **Kesimpulan singkat**

* Interface = aturan
* Default method = aturan + contoh jawaban
* Static method = tools milik interface
* Abstract method = PR yang wajib dikerjakan

---
