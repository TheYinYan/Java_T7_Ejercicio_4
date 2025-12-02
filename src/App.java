public class App {
    public static int[] crearArry(int[] num) {
        for (int i = 0; i < num.length; i++) {
            num[i] = (int)(Math.random()*101);
        }
        return num;
    }

    public static void pintarArray(int[] arry) {
        for (int i = 0; i < arry.length; i++) {
            System.out.println(arry[i]);
        }
    }

    public static int potencia(int base, int exponente) {
        int resultado = 1;
        for (int i = 0; i < exponente; i++) {
            resultado *= base;
        }
        return resultado;
    }

    public static void main(String[] args) throws Exception {
        int[] numero = new int[12];
        int[] cuadrado = new int[12];
        int[] cubo = new int[12];

        numero = crearArry(numero);

        for (int i = 0; i < cuadrado.length; i++) {
            cuadrado[i] = potencia(numero[i], 2);
        }

        for (int i = 0; i < cubo.length; i++) {
            cubo[i] = potencia(numero[i], 3);
        }

        System.out.print("""
                  n  |   n2  |    n3   |
                -----|-------|---------|
                """);

        for (int i = 0; i < 12; i++) {
            System.out.printf(" %3d | %5d | %7d |%n",numero[i],cuadrado[i],cubo[i]);
        }
    }
}