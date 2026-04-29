


abstrak = kelas yang belum memiliki implementasi.

abstrak itu kita definisikan tapi tidak akan bisa dibentuk objek
terutama dalam java

==================================================================
Interface = serupa dengan kelas
kelas -> mendefinisikan kemampuan sebuah object, 
nah kalauu
interface -> mendefinisikan method/konstanta yang akan 
diimplementasikan pada object lain
interface juga membantu mendefinisikan sifat object dengan 
mendeklarasikan seperangkat karakteristik object tsb.

contoh :
Radio, TV, Speaker Komputer -> ketiga kelas ini punya 
method/konstanta pengontrol volume
karena sama-sama punya method/konstanta pengontrol volume
kita butuh/menginginkan device/kelas tadi mengimplementasikan
sebuah interface dengan nama VolumeControl().

bedanya/spesialnya dia dengan kelas biasa, 
si interface ini dia mengizinkan multiple inheritance

realization => relasi antara kelas dan interface

interface punya batasan :
- semua atributnya public, static, dan final(semua atribut bertindak sebagai konstanta)
- hanya memiliki default method dan static method
- TIDAK BOLEH ADA DEKLARASI KONSTRUKTORRR