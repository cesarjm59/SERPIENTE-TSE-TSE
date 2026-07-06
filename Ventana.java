import javax.swing.JFrame;
class juego {
    public static void main(String[] args){


        int altura =600;
        int ancho = altura;
        int cuadros = 25;

        JFrame ventana = new JFrame();
        ventana.setTitle("SERPIENTE TSE TSE");
        ventana.setSize(ancho,altura);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        ventana.setResizable(false);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Serpiente serpiente = new Serpiente(altura, ancho);
        ventana.add(serpiente);
        ventana.pack();
        serpiente.requestFocus();


    }
}

