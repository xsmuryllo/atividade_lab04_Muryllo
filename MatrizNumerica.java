public class MatrizNumerica {
    private String nomeMatriz;
    private int[][] matrizNumeros;

    public MatrizNumerica() {
        this.nomeMatriz = "Matriz Desconhecida";
        this.matrizNumeros = new int[3][3]; // zeros por default
    }

    public MatrizNumerica(String nomeMatriz, int[][] matrizNumeros) {
        this.nomeMatriz = nomeMatriz;
        this.matrizNumeros = matrizNumeros;
    }

    public void imprimirMatriz() {
        System.out.println("Matriz: " + nomeMatriz);
        for (int i = 0; i < matrizNumeros.length; i++) {
            for (int j = 0; j < matrizNumeros[i].length; j++) {
                System.out.print(matrizNumeros[i][j]);
                if (j < matrizNumeros[i].length - 1) System.out.print(" ");
            }
            System.out.println();
        }
    }

    public boolean verificarDiagonal(int valorMinimo) {
        int n = matrizNumeros.length;
        for (int i = 0; i < n; i++) {
            if (matrizNumeros[i][i] <= valorMinimo) {
                return false;
            }
        }
        return true;
    }
}
