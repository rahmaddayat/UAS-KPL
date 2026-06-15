# Link Video Presentasi :
- https://drive.google.com/drive/folders/1Q55HJq42E57tEBVQpDfrQb83CDfol_7p?usp=sharing

# Mobile Automation Testing - Sauce Labs My Demo App

Sistem pengujian automasi *End-to-End* (E2E) berbasis skrip Java yang dirancang untuk mengeksekusi skenario aplikasi *e-commerce* secara menyeluruh. Proyek ini dibangun sebagai pemenuhan tugas UAS Kualitas Perangkat Lunak.

Sistem ini mengintegrasikan komponen Appium Server, *driver* native UIAutomator2, penanganan antarmuka dinamis berbasis W3C Actions, dan manajemen skenario pengujian TestNG ke dalam satu kesatuan *pipeline* automasi yang deterministik dan stabil.

---

## 🛠️ Arsitektur & Teknologi Stack

* **Bahasa Pemrograman Inti:** [Java JDK 24](https://www.oracle.com/java/)
* **Automation Engine:** [Appium Server v2.x](https://appium.io/) & [Node.js LTS](https://nodejs.org/)
* **Native Android Driver:** [UIAutomator2](https://github.com/appium/appium-uiautomator2-driver)
* **Framework Testing:** [TestNG](https://testng.org/)
* **Dependency Management:** [Apache Maven](https://maven.apache.org/)
* **Target Objek (SUT):** [Sauce Labs My Demo App (APK)](https://github.com/saucelabs/my-demo-app-android/releases)
---

## 🚀 Cakupan Skenario Uji (Test Cases)

Berikut adalah daftar skenario pengujian *End-to-End* yang dieksekusi secara berurutan menggunakan framework TestNG:

| ID | Skenario Uji | Deskripsi Langkah & Hasil |
| :--- | :--- | :--- |
| **TC-00** | `testLogin` | Memvalidasi proses autentikasi. Skrip memasukkan kredensial valid (`bob@example.com`) dan memastikan pengguna berhasil dialihkan ke halaman utama. |
| **TC-01** | `testNavigasiProduk` | Memverifikasi komponen UI katalog. Skrip mengecek visibilitas elemen penanda katalog produk setelah sesi *login* terbentuk. |
| **TC-02** | `testAddToCart` | Menyimulasikan pengelolaan pesanan. Skrip mengklik salah satu gambar produk dan menekan tombol *Add to Cart* untuk memasukkannya ke keranjang. |
| **TC-03** | `testCheckout` | Mengeksekusi transaksi kompleks. Skrip mengisi formulir alamat pengiriman, menangani *keyboard* sistem, mengisi detail kartu kredit, hingga memvalidasi layar konfirmasi pesanan sukses. |
| **TC-04** | `testLogout` | Mengakhiri sesi dengan aman. Skrip menavigasi kembali ke menu awal, membuka *Drawer Menu*, memilih *Logout*, dan mengonfirmasi *pop-up* dialog. |

---

## 📦 Panduan Instalasi dan Setup

### 1. Kloning Repositori
```bash
git clone [Masukkan Link Repositori GitHub Anda]
cd [Masukkan Nama Folder Repositori]