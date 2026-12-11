# Pertemuan 11 — Exception Handling di Java

Kumpulan jawaban latihan soal tentang `try`, `catch`, `finally`, `throw`, dan `throws` pada Java.

## Daftar Isi

1. [Soal 1 — Tebak Output](#soal-1--tebak-output-try-catch-finally)
2. [Soal 2 — Identifikasi Jenis Exception](#soal-2--identifikasi-jenis-exception)
3. [Soal 3 — Cari dan Perbaiki Bug](#soal-3--cari-dan-perbaiki-bug-debugging)
4. [Soal 4 — Penggunaan throw dan throws](#soal-4--penggunaan-throw-dan-throws)
5. [Soal 5 — Praktik Ngoding](#soal-5--praktik-ngoding-multi-catch--loop--finally)

---

## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

### Deskripsi Soal

Tuliskan output lengkap yang muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris `"B"` ikut tercetak atau tidak beserta alasannya.

### Source Code

```java
package Pertemuan11;

public class Soal1 {
    public static void main(String[] args) {

        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        }
        finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Output

```
A
C
D
E
```

### Penjelasan

Baris `"B"` **tidak ikut tercetak**.

1. `System.out.println("A")` dijalankan lebih dulu, sehingga `A` tercetak.
2. Array `angka` hanya memiliki 3 elemen dengan indeks valid 0 sampai 2. Saat `angka[3]` diakses, Java melempar `ArrayIndexOutOfBoundsException`.
3. Begitu exception dilempar, eksekusi di dalam blok `try` langsung berhenti dan berpindah ke blok `catch`. Karena itu `System.out.println("B")` yang berada setelah baris error tidak pernah dieksekusi.
4. Blok `catch` menangani exception tersebut dan mencetak `C`.
5. Blok `finally` selalu dijalankan, baik terjadi exception maupun tidak, sehingga `D` tercetak.
6. Karena exception sudah ditangani, program tidak berhenti dan melanjutkan ke baris setelah blok `try-catch-finally`, yaitu mencetak `E`.

---

## Soal 2 — Identifikasi Jenis Exception

### Deskripsi Soal

Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut.

### Jawaban

| No | Potongan Kode | Exception yang Muncul |
|----|---------------|-----------------------|
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` |
| 2 | `String nama = null; System.out.println(nama.length());` | `NullPointerException` |
| 3 | `int nilai = Integer.parseInt("sepuluh");` | `NumberFormatException` |
| 4 | `int[] data = {1, 2}; System.out.println(data[5]);` | `ArrayIndexOutOfBoundsException` |

### Penjelasan

1. **`ArithmeticException`**
   Pembagian bilangan bulat dengan nol tidak diperbolehkan di Java. Pesan error: `/ by zero`.

2. **`NullPointerException`**
   Variabel `nama` bernilai `null` (tidak menunjuk ke objek apa pun), sehingga memanggil method `length()` padanya menyebabkan error.

3. **`NumberFormatException`**
   String `"sepuluh"` tidak bisa dikonversi menjadi angka, karena `Integer.parseInt()` hanya menerima string berisi digit (misalnya `"10"`).

4. **`ArrayIndexOutOfBoundsException`**
   Array `data` hanya memiliki indeks 0 dan 1, sedangkan kode mengakses indeks 5 yang berada di luar batas array.

### Catatan

Keempatnya termasuk *unchecked exception* karena merupakan turunan dari `RuntimeException`, sehingga compiler tidak mewajibkan penggunaan `try-catch` atau `throws`.

---

## Soal 3 — Cari dan Perbaiki Bug (Debugging)

### Deskripsi Soal

Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.

### Kode Awal (Bermasalah)

```java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```

### Bug yang Ditemukan

**Bug 1: Urutan `catch` salah (compile error)**

Blok `catch (Exception e)` ditulis sebelum `catch (InputMismatchException e)`. Karena `InputMismatchException` adalah turunan dari `Exception`, semua exception sudah tertangkap oleh blok pertama sehingga blok kedua tidak akan pernah tercapai. Compiler menolaknya dengan error *"exception InputMismatchException has already been caught"*.

Aturannya: `catch` yang lebih spesifik harus berada di atas, dan yang lebih umum (`Exception`) di bawah.

**Bug 2: Input salah tidak dibuang dari buffer (infinite loop)**

Saat pengguna mengetik teks seperti `abc`, `sc.nextInt()` melempar `InputMismatchException`, tetapi token `abc` tidak ikut dibaca dan tetap tersimpan di buffer `Scanner`. Pada putaran `while` berikutnya, `nextInt()` membaca token yang sama lagi, melempar exception lagi, dan seterusnya sehingga program terjebak dalam loop tak berujung.

Solusinya: di dalam blok `catch`, panggil `sc.next()` untuk membuang input yang salah.

### Source Code Perbaikan

```java
package Pertemuan11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {   // spesifik dulu
                System.out.println("Harus berupa angka!");
                sc.next();                          // buang input salah dari buffer

            } catch (Exception e) {                 // umum belakangan
                System.out.println("Terjadi error lain.");
            }
        }
        sc.close();
    }
}
```

### Output

```
Masukkan umur: Sepuluh
Harus berupa angka!
Masukkan umur: dua puluh
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

### Penjelasan Perbaikan

| Bug | Penyebab | Perbaikan |
|-----|----------|-----------|
| Urutan `catch` salah | `Exception` (umum) ditulis sebelum `InputMismatchException` (spesifik) | Tukar urutan: `InputMismatchException` di atas, `Exception` di bawah |
| Infinite loop | Input salah tetap tertinggal di buffer `Scanner` | Tambahkan `sc.next()` di dalam `catch` untuk membuang input salah |

---

## Soal 4 — Penggunaan `throw` dan `throws`

### Deskripsi Soal

Membuat method `public static void tarikSaldo(int saldo, int jumlah) throws Exception` dengan ketentuan:

- Jika `jumlah <= 0`, lempar exception dengan pesan `"Jumlah penarikan harus lebih dari 0"`.
- Jika `jumlah > saldo`, lempar exception dengan pesan `"Saldo tidak mencukupi"`.
- Jika valid, tampilkan `"Penarikan berhasil. Sisa saldo: " + (saldo - jumlah)`.

Method tersebut dipanggil dari `main()` di dalam blok `try-catch`, lalu pesan error ditampilkan menggunakan `e.getMessage()`.

### Source Code

```java
package Pertemuan11;
import java.util.Scanner;

public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan saldo: ");
        int saldo = sc.nextInt();

        System.out.print("Masukkan jumlah penarikan: ");
        int jumlah = sc.nextInt();

        try {
            tarikSaldo(saldo, jumlah);

        } catch (Exception e) {
            System.out.println("Penarikan gagal: " + e.getMessage());
        }

        sc.close();
    }
}
```

### Output

**Kasus 1: Saldo tidak mencukupi (gagal)**

```
Masukkan saldo: 50000
Masukkan jumlah penarikan: 100000
Penarikan gagal: Saldo tidak mencukupi
```

**Kasus 2: Jumlah tidak valid (gagal)**

```
Masukkan saldo: 50000
Masukkan jumlah penarikan: 0
Penarikan gagal: Jumlah penarikan harus lebih dari 0
```

**Kasus 3: Penarikan valid (berhasil)**

```
Masukkan saldo: 50000
Masukkan jumlah penarikan: 20000
Penarikan berhasil. Sisa saldo: 30000
```

### Penjelasan

- **`throw`** digunakan di dalam method `tarikSaldo` untuk melempar objek exception secara langsung (`throw new Exception("...")`). Begitu `throw` dieksekusi, method berhenti saat itu juga, sehingga baris `"Penarikan berhasil..."` tidak dijalankan pada kasus gagal.
- **`throws`** ditulis pada deklarasi method (`throws Exception`) sebagai pemberitahuan bahwa method ini berpotensi melempar exception. Karena `Exception` adalah *checked exception*, compiler mewajibkan pemanggil (`main`) untuk menanganinya dengan `try-catch` atau meneruskannya dengan `throws`.
- Method `tarikSaldo` memiliki dua validasi:
  1. Jika `jumlah <= 0`, lempar exception `"Jumlah penarikan harus lebih dari 0"`.
  2. Jika `jumlah > saldo`, lempar exception `"Saldo tidak mencukupi"`.
- Pada `main()`, pemanggilan `tarikSaldo` dibungkus `try-catch`, dan pesan error diambil dengan `e.getMessage()`.

---

## Soal 5 — Praktik Ngoding (Multi-catch + Loop + `finally`)

### Deskripsi Soal

Membuat program Java yang meminta user memasukkan dua bilangan bulat `a` dan `b` melalui `Scanner`, lalu menampilkan hasil pembagian `a / b`, dengan ketentuan:

1. Menangani input bukan angka (`InputMismatchException`).
2. Menangani `b` bernilai `0` (`ArithmeticException`).
3. Menggunakan `while (true)` agar user mengulang input sampai pembagian berhasil.
4. Menggunakan blok `finally` untuk mencetak `"--- Proses pengecekan selesai ---"` pada setiap percobaan.

### Source Code

```java
package Pertemuan11;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Error: Bilangan tidak boleh dibagi dengan 0.");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

### Output

```
Masukkan bilangan a: Sepuluh
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Error: Bilangan tidak boleh dibagi dengan 0.
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

### Penjelasan

- **`while (true)`** membuat program terus meminta input. Satu-satunya jalan keluar adalah `break`, yang hanya dijalankan jika pembagian berhasil.
- **`InputMismatchException`** dilempar oleh `nextInt()` jika input bukan bilangan bulat. Di dalam `catch`, `sc.nextLine()` dipanggil untuk membuang input yang salah dari buffer. Tanpa itu, token yang sama akan terbaca terus dan program terjebak infinite loop.
- **`ArithmeticException`** dilempar saat `a / b` dengan `b == 0` pada pembagian `int`.
- **`finally`** selalu dijalankan pada setiap percobaan, baik berhasil, terkena exception, maupun saat `break`. Karena itu pesan `"--- Proses pengecekan selesai ---"` juga muncul pada percobaan yang berhasil.
