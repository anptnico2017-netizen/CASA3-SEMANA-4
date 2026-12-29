package casa3;

public class Main {
    public static void main(String[] args) {
        Servidor s1 = new Servidor("ServidorWeb", "192.168.1.20");
        Servidor s2 = new Servidor("ServidorBD", "192.168.1.21");
        Servidor s3 = new Servidor("ServidorCache", "192.168.1.22");

        s1.activar();
        s1.activar();
        s2.activar();
        s3.desactivar();

        System.out.println(s1.ficha());
        System.out.println(s2.ficha());
        System.out.println(s3.ficha());
        System.out.println("Total servidores: " + Servidor.getTotalServidores());
        System.out.println("Servidores activos: " + Servidor.getServidoresActivos());

        s1.desactivar();
        System.out.println("Servidores activos tras apagar s1: " + Servidor.getServidoresActivos());
    }
}
