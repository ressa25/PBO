# Pertemuan 6 Implementasi Encapsulation dalam Studi Kasus

Pertemuan ini menerapkan konsep enkapsulasi pada program Java yang menghitung luas segitiga, luas persegi panjang, dan luas lingkaran. Setiap bangun datar dibuat sebagai class terpisah, lalu dipakai oleh class Main.

Langkah menerapkan enkapsulasi pada setiap class adalah mendeklarasikan atribut sebagai private, menyediakan constructor untuk menginisialisasi atribut, menyediakan method public getter dan setter untuk membaca dan mengubah atribut, serta menyediakan method public untuk perilaku class seperti menghitung luas.

Class LuasSegitiga memiliki atribut alas dan tinggi, class PersegiPanjang memiliki atribut panjang dan lebar, dan class LuasLingkaran memiliki atribut jariJari. Class Main tidak bisa mengakses atribut tersebut secara langsung, sehingga semua akses harus lewat constructor, getter, dan setter.

## Kesimpulan

Dengan menjadikan atribut private dan mengaksesnya lewat constructor, getter, dan setter, setiap class melindungi datanya sendiri sekaligus memberi cara yang terkontrol untuk memakainya.

Pada studi kasus bangun datar, tiap bangun menjadi class terpisah yang rapi, mudah diubah tanpa memengaruhi bagian lain, dan dipakai dari Main tanpa perlu tahu isi perhitungannya.
