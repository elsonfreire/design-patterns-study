package Haircut;
public class Fade extends Haircut {

    @Override
    protected void cutHair() {
        System.out.println("Passando a maquina na lateral...");
        System.out.println("Cortando com a tesoura em cima...\n");
    }
    
    @Override
    protected void finish() {
        System.out.println("Passando pomada modeladora...\n");
    }
}
