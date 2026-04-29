package Haircut;
public abstract class Haircut {
    public final void cut() {
        clean();
        cutHair();
        dry();
        finish();
    }

    private void clean() {
        System.out.println("Molhando o cabelo...");
        System.out.println("Passando shampoo e condicionador...");
        System.out.println("Enxaguando o cabelo...\n");
    }

    protected abstract void cutHair();

    private void dry() {
        System.out.println("Secando o cabelo...\n");
    }

    protected void finish() {}; // hook
}
