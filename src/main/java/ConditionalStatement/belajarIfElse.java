package ConditionalStatement;

public class belajarIfElse {
    public static void main(String[] args) {

        int nilai = 90;

        // If
        if (nilai > 70) {
            System.out.println("Kamu LULUS");

            // If Else
        } else {
            System.out.println("Kamu tidak LULUS");
        }

        // if - else if - else
//        if (nilai < 50) {
//            System.out.println("Nilai = D");
//        } else if (nilai > 50 && nilai < 60) {
//            System.out.println("Nilai = C");
//        } else if (nilai > 60 && nilai < 70) {
//            System.out.println("Nilai = B");
//        } else {
//            System.out.println("Nilai = A");
//        }

        // Tenary Operator
        String pesanLulus = "Selamat atas Kelulusanmu";
        String pesanGagal = "Silahkan Ajukan Remedial";

        String keputusan = (nilai > 70) ? pesanLulus:pesanGagal;
        System.out.println(keputusan);
    }
}
