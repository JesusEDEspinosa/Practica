package practica;

public class Practica {

    public int suma(int numero) {
        String numeros = numero + "";
        int acumulador = 0;
        for (int i = 0; i < numeros.length(); i++) {
            acumulador += (int) numeros.charAt(i) - '0';
        }
        return acumulador;
    }

    public boolean palindromo(String palabra) {
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) != palabra.charAt(palabra.length() - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public int[] ordenar(int[] arreglo) {
        int[] ordenado = new int[arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            ordenado[i] = arreglo[i];
        }
        for (int i = 0; i < ordenado.length - 1; i++) {
            for (int j = 0; j < ordenado.length - 1 - i; j++) {
                if (ordenado[j] > ordenado[j + 1]) {
                    int temp = ordenado[j];
                    ordenado[j] = ordenado[j + 1];
                    ordenado[j + 1] = temp;
                }
            }
        }
        return ordenado;
    }

    public static void main(String[] args) {
        Practica obj = new Practica();
        System.out.println("Suma");
        int suma = obj.suma(12345);
        System.out.println(suma);
        System.out.println("Palindromo");
        boolean esPalindromo = obj.palindromo("salas");
        System.out.println(esPalindromo);
        System.out.println("Ordenamiento");
        int[] desordenados = {5, 3, 4, 2, 1};
        int[] resultado = obj.ordenar(desordenados);
        for (int i = 0; i < resultado.length; i++) {
            System.out.print(resultado[i] + " ");
        }
    }

}
