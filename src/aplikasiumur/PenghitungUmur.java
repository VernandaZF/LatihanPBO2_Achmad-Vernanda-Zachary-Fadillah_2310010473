package aplikasiumur;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class PenghitungUmur extends JFrame {

    private JDateChooser tanggalLahirChooser;
    private JButton hitungButton;
    private JLabel hasilLabel;
    private JLabel ultahBerikutnyaLabel;

    public PenghitungUmur() {
        setTitle("Aplikasi Penghitung Umur");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel instruksiLabel = new JLabel("Pilih Tanggal Lahir Anda:");
        tanggalLahirChooser = new JDateChooser();
        hitungButton = new JButton("Hitung Umur");
        hasilLabel = new JLabel("Umur Anda akan tampil di sini.");
        ultahBerikutnyaLabel = new JLabel("Ulang tahun berikutnya akan tampil di sini.");

        Font font = new Font("Arial", Font.PLAIN, 14);
        instruksiLabel.setFont(font);
        hasilLabel.setFont(font);
        ultahBerikutnyaLabel.setFont(font);

        panel.add(instruksiLabel);
        panel.add(tanggalLahirChooser);
        panel.add(hitungButton);
        panel.add(hasilLabel);
        panel.add(ultahBerikutnyaLabel);

        add(panel);

        hitungButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hitungUmur();
            }
        });
    }

    private void hitungUmur() {
        Date tanggalLahirUtil = tanggalLahirChooser.getDate();

        if (tanggalLahirUtil == null) {
            hasilLabel.setText("Silakan pilih tanggal lahir terlebih dahulu.");
            ultahBerikutnyaLabel.setText("");
            return;
        }

        LocalDate tanggalLahir = tanggalLahirUtil.toInstant()
                                                 .atZone(ZoneId.systemDefault())
                                                 .toLocalDate();
        LocalDate hariIni = LocalDate.now();

        if (tanggalLahir.isAfter(hariIni)) {
            hasilLabel.setText("Tanggal lahir tidak boleh di masa depan.");
            ultahBerikutnyaLabel.setText("");
            return;
        }

        Period periode = Period.between(tanggalLahir, hariIni);
        int tahun = periode.getYears();
        int bulan = periode.getMonths();
        int hari = periode.getDays();

        hasilLabel.setText("Umur Anda: " + tahun + " tahun, " + bulan + " bulan, " + hari + " hari.");

        LocalDate ultahTahunIni = tanggalLahir.withYear(hariIni.getYear());

        LocalDate ultahBerikutnya;
        if (ultahTahunIni.isBefore(hariIni) || ultahTahunIni.isEqual(hariIni)) {

            ultahBerikutnya = ultahTahunIni.plusYears(1);
        } else {

            ultahBerikutnya = ultahTahunIni;
        }
        
        Period waktuMenujuUltah = Period.between(hariIni, ultahBerikutnya);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        
        ultahBerikutnyaLabel.setText("Ultah berikutnya: " + ultahBerikutnya.format(formatter) + 
                                     " (dalam " + waktuMenujuUltah.getMonths() + " bulan, " + 
                                     waktuMenujuUltah.getDays() + " hari)");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new PenghitungUmur().setVisible(true);
        });
    }
}