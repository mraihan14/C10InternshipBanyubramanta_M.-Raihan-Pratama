### Package ROS2 Untuk Membaca input joystick

Nama : M. Raihan Pratama

Berikut adalah alur dari node dan topic yang dapat dilihat melalui RQT Graph :
![image](assets/graph.png)

Jadi alur program nya adalah sebagai berikut :
>Sebelum menjalankan program pastikan sudah menjalankan colcon build dan joy_node sudah terinstall
1. Program joy akan dijalankan untuk menerima masukkan dari kontroler (XBOX maupun PS4)

```bash
ros2 run joy joy_node
```
2. Selanjutnya program utama atau controller akan dijalankan guna  mengirim (mempublish) inputan dari kontroler yang telah dibaca sebelumnya oleh Package joy untuk kemudian diteruskan kepada topic `/cmd_vel`
```bash
ros2 run controller pub
```
3. Guna mengecek apakah program sudah sesuai atau tidak selanjutnya akan dijalankan perintah berikut guna melihat keluaran perintah pada topic `/cmd_vel`
```bash
ros2 topic echo /cmd_vel
```

List buttons dan axis yang digunakan serta mekanisme kerjanya (Belum dicoba) :

|Input|Fungsi|Work?|
|-------------------|------------------|------------------|
|axis[1]|X : Bergerak pada sumbu x (maju/mundur) |-|
|axis[0]|Y : Bergerak pada sumbu y (kiri/kanan) |-|
|axis[3]|Yaw : Berputar menghadap kiri/kanan |-|
|buttons[9]|Depth|-|

Mencoba program dengan masukkan sederhana pada turtlesim (Belum dicoba):
```bash
ros2 run turtlesim turtlesim_node --ros-args -r turtle1/cmd_vel:=/cmd_vel
```

