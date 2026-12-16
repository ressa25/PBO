# Pertemuan 10 Polymorphism dalam Java

Polimorfisme berarti banyak bentuk. Kata ini berasal dari poly yang artinya banyak dan morph yang artinya bentuk. Polimorfisme terjadi ketika ada banyak class yang saling berhubungan melalui inheritance. Inheritance memungkinkan kita mewarisi atribut dan method dari class lain, lalu polimorfisme memakai method tersebut untuk melakukan tugas yang berbeda, sehingga satu tindakan bisa dilakukan dengan cara berbeda.

Polimorfisme adalah kemampuan kode yang sama untuk dipakai pada jenis objek yang berbeda, dan setiap objek memiliki perilaku yang berbeda. Dalam konsep OOP ini, sebuah class memiliki banyak bentuk method yang berbeda meskipun namanya sama. Contohnya, System.out.println dapat mencetak objek bertipe apa pun, dan setiap objek akan mencetaknya ke console dengan caranya masing-masing.

Sebagai contoh, superclass Animal memiliki method animalSound(). Subclass Animal bisa berupa Kucing dan Harimau, dan masing-masing memiliki implementasi suara sendiri, yaitu kucing mengeong dan harimau mengaum. Subclass dapat menentukan perilaku uniknya sendiri sambil berbagi sebagian fungsionalitas yang sama dari superclass.

Polimorfisme dan inheritance adalah dua konsep yang berbeda meskipun saling terkait. Polimorfisme melibatkan penggunaan nama atau antarmuka yang sama untuk tindakan atau operasi yang berbeda, sedangkan inheritance mendefinisikan class baru berdasarkan class yang sudah ada dan mewarisi atribut serta method-nya. Inheritance berguna untuk penggunaan kembali kode, yaitu memakai ulang atribut dan method class yang ada saat membuat class baru.

## Kelebihan Polymorphism

Polimorfisme meningkatkan penggunaan ulang kode dengan memungkinkan objek dari class yang berbeda diperlakukan sebagai objek dari class umum. Kode juga menjadi lebih mudah dibaca dan dipelihara karena jumlah kode yang perlu ditulis dan dirawat berkurang.

Polimorfisme mendukung pengikatan dinamis, yaitu method yang tepat dipanggil saat runtime berdasarkan class objek sebenarnya. Selain itu, objek dapat diperlakukan sebagai satu tipe tunggal sehingga lebih mudah menulis kode generik yang dapat menangani objek dengan tipe berbeda.

## Kekurangan Polymorphism

Polimorfisme dapat membuat perilaku suatu objek lebih sulit dipahami, terutama jika kodenya rumit. Perilaku polimorfik juga dapat menimbulkan masalah kinerja karena mungkin memerlukan perhitungan tambahan pada waktu proses.

## Kesimpulan

Polimorfisme adalah konsep OOP yang memungkinkan satu nama method memiliki banyak bentuk perilaku, tergantung pada objek yang memanggilnya. Konsep ini bergantung pada inheritance, karena subclass menimpa method superclass dengan implementasinya sendiri.

Dengan polimorfisme, kode menjadi lebih mudah dipakai ulang, dibaca, dan dipelihara, dengan catatan perilaku objek bisa lebih sulit dilacak dan ada tambahan beban pada waktu proses.
