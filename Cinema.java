public class Cinema {
    private String nomeCinema;
    private boolean[][] assentos; // true ocupado, false livre

    public Cinema() {
        this.nomeCinema = "Cinema Desconhecido";
        this.assentos = new boolean[5][5];
    }

    public Cinema(String nomeCinema, boolean[][] assentos) {
        this.nomeCinema = nomeCinema;
        this.assentos = assentos;
    }

    public void imprimirAssentos() {
        System.out.println("Cinema: " + nomeCinema);
        for (int i = 0; i < assentos.length; i++) {
            System.out.print("Fileira " + (i + 1) + ": ");
            for (int j = 0; j < assentos[i].length; j++) {
                System.out.print(assentos[i][j] ? "O" : "L");
                if (j < assentos[i].length - 1) System.out.print(" ");
            }
            System.out.println();
        }
    }

    public boolean verificarLotacaoFileira(int numFileira, int limiteOcupacao) {
        if (numFileira < 1 || numFileira > assentos.length) {
            return false; // fileira inválida
        }
        int ocupados = 0;
        boolean[] fila = assentos[numFileira - 1];
        for (boolean b : fila) {
            if (b) ocupados++;
        }
        return ocupados > limiteOcupacao;
    }
}
