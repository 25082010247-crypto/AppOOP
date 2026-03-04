package belajaroop;
import java.util.Scanner;
// --- Class Mahasiswa ---
class cMhs {
    private String nama;
    private String NPM;
    private double IPK;

    cMhs() {
        System.out.println("Constructor 1 mhs...");
    }

    cMhs(String np, String nm) {
        NPM = np;
        nama = nm;
        IPK = 0.0;
        System.out.println("Constructor 2 mhs...");
    }

    public void setNPM(String n) { NPM = n; }
    public void setNama(String n) { nama = n; }
    public void setIPK(double i) { IPK = i; }

    public String getNPM() { return NPM; }
    public String getNama() { return nama; }
    public double getIPK() { return IPK; }

    @Override
    public String toString() {
        return NPM + " " + nama + " " + IPK;
    }
}

// --- Class Mata Kuliah ---
class cMatkul {
    private String kodeMK;
    private String namaMK;
    private int SKS;

    cMatkul() {
        System.out.println("Constructor 1 Matkul...");
    }

    cMatkul(String kd, String nm, int s) {
        kodeMK = kd;
        namaMK = nm;
        SKS = s;
        System.out.println("Constructor 2 Matkul...");
    }

    public void setNamaMK(String n) { namaMK = n; }
    public void setSKS(int s) { SKS = s; }
    public String getKodeMK() { return kodeMK; }
    public String getNamaMK() { return namaMK; }
    public int getSKS() { return SKS; }

    @Override
    public String toString() {
        return kodeMK + " " + namaMK + " " + SKS + " SKS";
    }
}

// --- Class KRS ---
class CKRS {
    private cMhs mhs;
    private cMatkul mk;
    private int semester;
    private int totalSKS;

    CKRS() {
        System.out.println("Constructor KRS...");
    }

    public void setMhs(cMhs m) { mhs = m; }
    public void setMatkul(cMatkul m) { mk = m; }
    public void setSemester(int s) { semester = s; }
    public void setTotalSKS(int ts) { totalSKS = ts; }

    @Override
    public String toString() {
        return mhs.getNama() + " ambil " + mk.getNamaMK() +
               " Semester " + semester +
               " Total SKS " + totalSKS;
    }
}

// --- Class Utama ---
public class AppOOP {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        cMhs mhs = null;
        cMatkul mk = null;
        CKRS krs = null;

        int pilih, pilih2;

        do {
            System.out.println("\nMENU SIAMIK");
            System.out.println("1. Mahasiswa");
            System.out.println("2. Mata Kuliah");
            System.out.println("3. Kartu Rencana Studi");
            System.out.println("4. Exit");
            System.out.print("Pilih = ");
            pilih = sc.nextInt();

            switch (pilih) {

                // ================= MAHASISWA =================
                case 1:
                    System.out.println("Sub Menu Mahasiswa");
                    System.out.println("1. Tambah Mhs");
                    System.out.println("4. Cetak Data");
                    System.out.print("Pilih = ");
                    pilih2 = sc.nextInt();

                    if (pilih2 == 1) {
                        System.out.print("Masukkan Nama = ");
                        String nama = sc.next();
                        System.out.print("Masukkan NPM = ");
                        String npm = sc.next();
                        mhs = new cMhs(npm, nama);
                    } else if (pilih2 == 4) {
                        if (mhs != null)
                            System.out.println(mhs.toString());
                        else
                            System.out.println("Data kosong...");
                    }
                    break;

                // ================= MATA KULIAH =================
                case 2:
                    System.out.println("Sub Menu Mata Kuliah");
                    System.out.println("1. Tambah Mata Kuliah");
                    System.out.println("4. Cetak Data");
                    System.out.print("Pilih = ");
                    pilih2 = sc.nextInt();

                    if (pilih2 == 1) {
                        System.out.print("Masukkan Nama MK = ");
                        String nmk = sc.next();
                        System.out.print("Masukkan Kode MK = ");
                        String kmk = sc.next();
                        System.out.print("Masukkan SKS = ");
                        int sks = sc.nextInt();
                        mk = new cMatkul(kmk, nmk, sks);
                    } else if (pilih2 == 4) {
                        if (mk != null)
                            System.out.println(mk.toString());
                        else
                            System.out.println("Data kosong...");
                    }
                    break;

                // ================= KRS =================
                case 3:
                    System.out.println("Sub Menu KRS");
                    System.out.println("1. Tambah KRS");
                    System.out.println("2. Lihat KRS");
                    System.out.print("Pilih = ");
                    pilih2 = sc.nextInt();

                    if (pilih2 == 1) {
                        if (mhs != null && mk != null) {
                            krs = new CKRS();
                            krs.setMhs(mhs);
                            krs.setMatkul(mk);

                            System.out.print("Masukkan Semester = ");
                            int smt = sc.nextInt();
                            krs.setSemester(smt);

                            System.out.print("Masukkan Total SKS = ");
                            int total = sc.nextInt();
                            krs.setTotalSKS(total);

                            System.out.println("KRS berhasil dibuat...");
                        } else {
                            System.out.println("Buat Mahasiswa dan Mata Kuliah dulu!");
                        }
                    } else if (pilih2 == 2) {
                        if (krs != null)
                            System.out.println(krs.toString());
                        else
                            System.out.println("Data KRS kosong...");
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih...");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilih != 4);

        sc.close();
    }
}