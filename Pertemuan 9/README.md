Pertemuan 9 – Inheritance Detail dalam Java

Penjelasan lanjutan tentang inheritance: lima tipe inheritance di Java beserta contoh programnya.

Tujuan Pembelajaran
Memahami inheritance detail dan penerapannya pada studi kasus.
Membuat dan mengimplementasikan inheritance ke dalam sebuah proyek Java (NetBeans).

Tipe Inheritance di Java
No	Tipe	Penjelasan	Didukung dengan class?
1	Single	Satu subclass diturunkan dari satu superclass.	Ya
2	Multilevel	Subclass menjadi superclass bagi class lain (berantai).	Ya
3	Hierarchical	Beberapa subclass diturunkan dari satu superclass.	Ya
4	Multiple	Satu subclass diturunkan dari beberapa superclass.	Tidak, harus lewat interface
5	Hybrid	Gabungan dua tipe inheritance atau lebih.	Ya (tanpa multiple)

Kesimpulan

Java mendukung lima tipe inheritance: single, multilevel, hierarchical, multiple, dan hybrid. Multiple inheritance tidak bisa dilakukan lewat class, tetapi dapat dicapai dengan interface. Hybrid inheritance menggabungkan beberapa tipe, misalnya multilevel dan hierarchical. Dalam semua tipe tersebut, subclass dapat memakai ulang kode superclass dan menimpa method-nya lewat overriding.
