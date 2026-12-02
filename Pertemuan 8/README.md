Pertemuan 8 – Inheritance Basic dalam Java

Penjelasan dasar tentang pewarisan (inheritance) pada pemrograman berorientasi objek menggunakan Java, beserta studi kasus Employee.

Tujuan Pembelajaran
Memahami inheritance basic dan inheritance pada studi kasus.
Membuat dan mengimplementasikan inheritance ke dalam sebuah proyek Java (NetBeans).

Konsep Dasar

Inheritance (pewarisan) adalah fitur utama OOP yang memungkinkan pengembang membuat kelas baru dari kelas yang sudah ada. Kelas yang mewarisi dapat memakai kembali field dan method kelas asalnya, serta menambahkan field dan method baru miliknya sendiri.

Istilah	Nama lain	Penjelasan
Superclass	kelas induk, kelas dasar	Kelas yang fiturnya diwarisi.
Subclass	kelas anak, kelas turunan	Kelas yang mewarisi kelas lain.

Kesimpulan

Inheritance memungkinkan sebuah class (subclass) mewarisi field dan method dari class lain (superclass) memakai kata kunci extends. Dengan begitu kode dapat dipakai ulang, subclass bisa menambah fitur sendiri, dan method dapat ditimpa lewat overriding. Pada studi kasus Employee, data dan perilaku umum cukup ditulis sekali di superclass, sementara Manager dan Programmer hanya menulis bagian yang berbeda.
