# Pertemuan 4 Function dan Parameter dalam Java

Function adalah sekumpulan statement yang dieksekusi ketika dipanggil di bagian tertentu dalam program. Dengan function, kode yang dipakai berulang cukup ditulis sekali lalu dipanggil kapan saja. Parameter adalah variabel pada function yang menerima nilai atau argumen saat function dipanggil.

Function dibagi menjadi dua jenis. Function yang mengembalikan nilai mengirimkan hasil operasinya lewat return dan bisa dipanggil sebagai bagian dari ekspresi. Function void tidak mengembalikan nilai dan harus dipanggil sebagai statement sendiri.

Parameter function ada dua jenis. Value parameter menerima salinan nilai sehingga perubahan di dalam function tidak memengaruhi variabel aslinya. Reference parameter menerima alamat memori sehingga perubahan di dalam function memengaruhi data aslinya. Di Java, tipe primitif dikirim by value, sedangkan objek, array, dan collection dikirim by reference.

Function rekursif adalah function yang memanggil dirinya sendiri, misalnya untuk menghitung faktorial. Function rekursif wajib punya kondisi berhenti agar tidak terjadi pemanggilan tanpa akhir.

## Kesimpulan

Function membungkus sekumpulan statement agar bisa dipakai berulang. Function bisa mengembalikan nilai atau berupa void, dan menerima data lewat parameter, baik by value maupun by reference.

Dalam OOP, function didefinisikan di dalam class dan dipanggil lewat objek, sedangkan rekursi memungkinkan function memanggil dirinya sendiri untuk menyelesaikan masalah seperti faktorial.
