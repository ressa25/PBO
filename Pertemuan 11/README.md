# Soal 1: Tebak Output (`try`, `catch`, `finally`)

## Jawaban

```
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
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

### Apakah `"B"` tercetak?

**Tidak.** Array `angka` berisi 3 elemen, sehingga indeks yang valid hanya `0`, `1`, dan `2`. Akses `angka[3]` melempar `ArrayIndexOutOfBoundsException`. Eksekusi blok `try` langsung berhenti di baris tersebut dan berpindah ke `catch`, sehingga `System.out.println("B")` dilewati.

## Alur Program

| Langkah | Yang terjadi | Output |
|:-------:|--------------|:------:|
| 1 | Masuk blok `try`, baris pertama dijalankan | `A` |
| 2 | `angka[3]` melempar exception sebelum sempat mencetak | - |
| 3 | Blok `catch` cocok dengan jenis exception | `C` |
| 4 | Blok `finally` dijalankan | `D` |
| 5 | Exception sudah ditangani, program berlanjut | `E` |


# Soal 2: Identifikasi Jenis Exception

## Jawaban

### 1. Pembagian dengan nol

```java
int hasil = 15 / 0;
```

**Exception:** `java.lang.ArithmeticException`

Pembagian bilangan bulat (`int`) dengan nol tidak diperbolehkan.

### 2. Memanggil method pada `null`

```java
String nama = null;
System.out.println(nama.length());
```

**Exception:** `java.lang.NullPointerException`

Variabel `nama` tidak menunjuk ke objek mana pun, sehingga `length()` tidak bisa dipanggil.

### 3. Konversi teks yang bukan angka

```java
int nilai = Integer.parseInt("sepuluh");
```

**Exception:** `java.lang.NumberFormatException`

`parseInt` hanya menerima teks berformat angka, misalnya `"10"`.

### 4. Indeks array di luar batas

```java
int[] data = {1, 2};
System.out.println(data[5]);
```

**Exception:** `java.lang.ArrayIndexOutOfBoundsException`

Array `data` hanya memiliki indeks `0` dan `1`.

## Ringkasan

| No | Penyebab | Class Exception |
|:--:|----------|-----------------|
| 1 | Pembagian `int` dengan nol | `ArithmeticException` |
| 2 | Akses method pada `null` | `NullPointerException` |
| 3 | Format angka tidak valid | `NumberFormatException` |
| 4 | Indeks array di luar batas | `ArrayIndexOutOfBoundsException` |


# Soal 3: Cari dan Perbaiki Bug (Debugging)

## Jawaban

### Kesalahan 1: Urutan `catch` terbalik

`InputMismatchException` adalah turunan dari `Exception`. Karena `catch (Exception e)` ditulis lebih dulu, blok `catch (InputMismatchException e)` tidak akan pernah tercapai, sehingga terjadi **compile error**.

**Perbaikan:** tulis exception yang lebih spesifik terlebih dahulu, baru yang umum.

### Kesalahan 2: Input yang salah tidak dibuang dari `Scanner`

Saat pengguna mengetik misalnya `abc`, `nextInt()` melempar exception tanpa mengambil `abc` dari buffer. Pada perulangan berikutnya input yang sama dibaca lagi, sehingga terjadi **infinite loop**.

**Perbaikan:** panggil `sc.nextLine()` di dalam `catch` untuk membuang input tersebut.

## Kode Perbaikan

```java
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
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // buang input yang salah
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                break; // pengaman agar tidak berulang tanpa henti
            }
        }

        sc.close();
    }
}
```

## Hasil

```
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```


# Soal 4: Penggunaan `throw` dan `throws`

## Jawaban

```java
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
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

## Output

```
Saldo tidak mencukupi
```

## Penjelasan

- `throw` digunakan di dalam method untuk melempar exception.
- `throws` ditulis pada deklarasi method untuk menandakan bahwa method tersebut dapat melempar exception, sehingga pemanggilnya wajib menangani atau meneruskannya


# Soal 5: Praktik Ngoding (Multi-catch + Loop + `finally`)

## Jawaban

```java
import java.util.InputMismatchException;
import java.util.Scanner;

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
                System.out.println("Hasil: " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine(); // buang input yang salah
            } catch (ArithmeticException e) {
                System.out.println("Bilangan b tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

## Hasil

```
Masukkan bilangan a: abc
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Bilangan b tidak boleh 0!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil: 5
--- Proses pengecekan selesai ---
```

## Penjelasan

- Setiap jenis exception ditangani oleh blok `catch` tersendiri agar pesannya sesuai.
- `sc.nextLine()` mencegah input yang salah terbaca berulang kali.
- `finally` tetap dijalankan pada percobaan yang berhasil, sebelum keluar dari loop akibat `break`.
- Hasil pembagian `int` dibulatkan ke arah nol, misalnya `7 / 2` menghasilkan `3`.
