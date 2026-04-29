import java.util.Scanner;

import Haircut.Buzzcut;
import Haircut.Fade;
import Haircut.Haircut;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        Haircut haircut = null;

        System.out.println("Qual corte de cabelo você quer hoje?");
        System.out.println("1 - Buzzcut | 2 - Fade");

        int haircutOption = scanner.nextInt();

        if(haircutOption == 1) {
            haircut = new Buzzcut();
            System.out.println("Iniciando corte buzzcut.\n");
        } else if (haircutOption == 2) {
            haircut = new Fade();
            System.out.println("Iniciando corte degrade.\n");
        } else {
            System.out.println("Nao fazemos esse corte.");
            scanner.close();
            return;
        }

        haircut.cut();

        scanner.close();
    }
}
