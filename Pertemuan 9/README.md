# Pertemuan 9 Inheritance Detail dalam Java

Java mendukung lima tipe inheritance. Single inheritance adalah satu subclass diturunkan dari satu superclass. Multilevel inheritance adalah subclass yang menjadi superclass bagi class lain sehingga membentuk rantai pewarisan.

Hierarchical inheritance adalah beberapa subclass diturunkan dari satu superclass. Multiple inheritance adalah satu subclass diturunkan dari beberapa superclass. Java tidak mendukung multiple inheritance lewat class, tetapi bisa dicapai menggunakan interface, misalnya class yang memperluas satu class sekaligus mengimplementasikan sebuah interface.

Hybrid inheritance adalah gabungan dua tipe inheritance atau lebih. Contohnya Tata Surya sebagai superclass dari Bumi dan Mars, lalu Bulan sebagai subclass dari Bumi. Hybrid tidak harus memakai multiple inheritance, cukup menggabungkan multilevel dan hierarchical.

Jika method yang sama ada di superclass dan subclass, method di subclass akan menggantikan method di superclass. Konsep ini disebut method overriding.

## Kesimpulan

Java mendukung lima tipe inheritance: single, multilevel, hierarchical, multiple, dan hybrid. Multiple inheritance tidak bisa dilakukan lewat class, tetapi dapat dicapai dengan interface. Hybrid inheritance menggabungkan beberapa tipe, misalnya multilevel dan hierarchical.

Dalam semua tipe tersebut, subclass dapat memakai ulang kode superclass dan menimpa method-nya lewat overriding.
