# Pertemuan 8 Inheritance Basic dalam Java

Inheritance atau pewarisan adalah fitur utama OOP yang memungkinkan pengembang membuat kelas baru dari kelas yang sudah ada. Kelas yang mewarisi disebut subclass atau kelas anak, sedangkan kelas yang diwarisi disebut superclass atau kelas induk. Pewarisan ditulis dengan kata kunci extends.

Inheritance dibutuhkan karena memungkinkan kegunaan ulang kode, karena kode di superclass bisa langsung dipakai subclass. Inheritance juga memungkinkan method overriding yang menjadi salah satu cara Java mencapai polimorfisme, serta mendukung abstraksi karena pengguna hanya melihat fungsionalitas yang dibutuhkan.

Subclass bisa menambahkan field dan method sendiri selain yang diwarisi. Constructor superclass dipanggil dengan super(), dan method di superclass bisa ditimpa di subclass dengan overriding.

Pada studi kasus Employee, class Employee berisi data dan perilaku umum karyawan, sedangkan class Manager dan Programmer mewarisinya lalu menambahkan tunjangan atau bonus proyek masing-masing.

## Kesimpulan

Inheritance memungkinkan sebuah class mewarisi field dan method dari class lain memakai kata kunci extends. Dengan begitu kode dapat dipakai ulang, subclass bisa menambah fitur sendiri, dan method dapat ditimpa lewat overriding.

Pada studi kasus Employee, data dan perilaku umum cukup ditulis sekali di superclass, sementara Manager dan Programmer hanya menulis bagian yang berbeda.
