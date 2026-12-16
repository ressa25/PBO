# Pertemuan 7 Memory Management dalam Java

Memory management adalah pengaturan tempat penyimpanan data, variabel, dan objek di memori selama program berjalan. Memori program Java dibagi menjadi dua area utama, yaitu call stack dan heap.

Call stack dipakai untuk menyimpan informasi method yang sedang dijalankan. Setiap method yang dipanggil membuat sebuah call frame yang berisi alamat tujuan kembali, parameter, variabel lokal, dan nilai kembalian. Frame ini dibuat saat method dipanggil dan dihapus otomatis saat method selesai.

Heap dipakai untuk menyimpan informasi static, yaitu class dan interface, serta informasi instance, yaitu objek. Ketika objek dibuat dengan new, variabel referensinya disimpan di call stack, sedangkan objeknya dibuat di heap. Variabel static dimiliki oleh class dan dipakai bersama oleh semua objek, sedangkan method static bisa dipanggil langsung lewat nama class.

Objek di heap tidak langsung hilang ketika method selesai. Java memiliki garbage collection yang secara berkala mengidentifikasi objek yang sudah tidak direferensikan, lalu membebaskan memorinya.

## Kesimpulan

Memori program Java dibagi menjadi call stack untuk method yang sedang berjalan lewat call frame dan heap untuk class serta objek. Variabel primitif dan referensi disimpan di frame pada stack, sedangkan objeknya berada di heap.

Frame di stack dibebaskan otomatis saat method selesai, dan objek di heap yang tidak lagi direferensikan dibersihkan oleh garbage collector.
