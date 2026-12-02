Pertemuan 7 – Memory Management dalam Java

Penjelasan dasar tentang bagaimana Java mengelola memori: call stack, heap, call frame, variabel dan method static, serta garbage collection.

Tujuan Pembelajaran
Memahami memory management.
Membuat dan mengimplementasikan memory management ke dalam sebuah aplikasi Java (NetBeans).

Konsep Dasar

Memory management adalah pengaturan tempat penyimpanan data, variabel, dan objek di memori selama program berjalan.

Istilah	Penjelasan
Variabel static	Variabel milik class (dideklarasikan di luar method dengan kata kunci static). Semua objek memakai variabel ini bersama-sama.
Method static	Method yang bisa dipanggil langsung lewat nama class, tanpa membuat objek.

Kesimpulan

Memori program Java dibagi menjadi call stack untuk method yang sedang berjalan (lewat call frame) dan heap untuk class serta objek. Variabel primitif dan referensi disimpan di frame pada stack, sedangkan objeknya berada di heap. Frame di stack dibebaskan otomatis saat method selesai, dan objek di heap yang tidak lagi direferensikan dibersihkan oleh garbage collector.
