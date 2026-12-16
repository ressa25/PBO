# Pertemuan 5 Encapsulation (Konsep) dalam Java

Enkapsulasi adalah proses pembungkusan data dan method ke dalam satu kesatuan bernama class, atau sering disebut information hiding. Intinya, class yang kita buat diberi perlindungan dan batasan akses sehingga detail internalnya tidak bisa diubah sembarangan dari luar.

Untuk menerapkannya, atribut dideklarasikan sebagai private, lalu disediakan method public get dan set untuk membaca dan mengubah nilainya. Setter dipakai untuk mengubah nilai atribut, sedangkan getter dipakai untuk mengambil nilainya.

Ada tiga tingkat akses. Private hanya bisa diakses oleh class yang memilikinya, protected bisa diakses oleh class itu dan class turunannya, dan public bisa diakses oleh seluruh bagian program.

Manfaat enkapsulasi antara lain kontrol yang lebih baik terhadap atribut dan method, atribut bisa dibuat read-only atau write-only, kode lebih fleksibel untuk diubah, dan data lebih aman. Constructor, yaitu method khusus dengan nama sama seperti class dan tanpa tipe kembalian, dipakai untuk menginisialisasi objek.

## Kesimpulan

Enkapsulasi membungkus data dan method dalam satu class sekaligus menyembunyikan detail internalnya. Caranya dengan menjadikan atribut private dan menyediakan method get dan set yang public.

Hasilnya, data lebih aman dan terkontrol, kode lebih fleksibel untuk diubah, dan objek dapat dipakai tanpa perlu tahu cara kerja di dalamnya.
