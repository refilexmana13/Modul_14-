package ConditionalStatement;

import java.lang.classfile.instruction.SwitchCase;

public class BelajarSwitchCase {
    public static void main(String[] args) {
        int kiloGram = 70;
        String beratBadan;

        switch (kiloGram) {
            case 70:
                beratBadan = "Ideal";
                break;
            case 80:
                beratBadan = "cukup";
                break;
            case 90:
                beratBadan = "Sedikit Over";
                break;
            case  100:
                beratBadan = "Overweight";
                break;
            default:
                beratBadan = "Silahkan input berat badan dalam kilogram";
                break;
        }
        System.out.println("Berat Badan anda " + beratBadan);
    }
}
