import javax.swing.*;
import java.awt.*;
 
public class LoginScreen {
    public static void main(String[] args) {
        // Membuat JFrame dengan judul "Sistem Login Rahasia" berukuran 350x200
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
 
        // Membuat JPanel dengan GridLayout 3 baris, 2 kolom
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));
 
        // Komponen baris 1: Label Username dan TextField Username
        JLabel labelUsername = new JLabel("Username:");
        JTextField fieldUsername = new JTextField();
 
        // Komponen baris 2: Label Password dan TextField Password
        JLabel labelPassword = new JLabel("Password:");
        JTextField fieldPassword = new JTextField();
 
        // Komponen baris 3: Label kosong dan Tombol Login
        JLabel labelKosong = new JLabel("");
        JButton buttonLogin = new JButton("Login");
 
        // Menambahkan semua komponen ke panel secara berurutan
        panel.add(labelUsername);
        panel.add(fieldUsername);
        panel.add(labelPassword);
        panel.add(fieldPassword);
        panel.add(labelKosong);
        panel.add(buttonLogin);
 
        // Menambahkan panel ke frame
        frame.add(panel);
 
        // Menambahkan ActionListener (Lambda) pada tombol Login
        buttonLogin.addActionListener(e -> {
            // Mengambil (Get) teks dari kolom username dan password
            String username = fieldUsername.getText();
            String password = fieldPassword.getText();
 
            // Logic Keamanan (If-Else):
            // Cek apakah username adalah "admin" DAN password adalah "12345"
            if (username.equals("admin") && password.equals("12345")) {
                // Jika BENAR: tampilkan pesan Login Berhasil
                JOptionPane.showMessageDialog(frame, "Login Berhasil! Selamat Datang!");
            } else {
                // Jika SALAH: tampilkan pesan Login Gagal
                JOptionPane.showMessageDialog(frame, "Login Gagal! Periksa kembali data Anda!");
            }
        });
 
        // Menampilkan frame
        frame.setVisible(true);
    }
}