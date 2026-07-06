import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class Serpiente extends JPanel implements ActionListener, KeyListener{

    private class tile {
        int x;
        int y;

        tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    int altura;
    int ancho;
    int cuadros=25;

    //SERPIENTE
    tile corazon;
    ArrayList<tile> SerpienteCuerpo;

    //COMIDA
    tile comida;
    Random aleatorio;

    //LOGICA DEL JUEGO
    Timer mover;
    int velocidadX;
    int velocidadY;
    boolean findeljuego = false;

    Serpiente(int altura, int ancho){
        this.altura=altura;
        this.ancho=ancho;
        setPreferredSize(new Dimension(this.altura, this.ancho));
        setBackground(Color.BLACK);
        addKeyListener(this);
        setFocusable(true);

        corazon = new tile(5,5);
        SerpienteCuerpo = new ArrayList<tile>();

        comida = new tile(10,10);
        aleatorio = new Random();
        placeComida();

        velocidadX=0;
        velocidadY=1;

        mover = new Timer(100, this);
        mover.start();

    }

    public void paint(Graphics pintor){
        super.paint(pintor);

        draw(pintor);
    }

    public void draw(Graphics pintor){

        for (int i=0; i<ancho/cuadros; i++){
            pintor.drawLine(i*cuadros, 0,i*cuadros, altura);
            pintor.drawLine(0, i*cuadros, ancho, i*cuadros);
        }

        //COMIDA DE SERPIENTE
        pintor.setColor(Color.RED);
        pintor.fillRect(comida.x * cuadros, comida.y * cuadros, cuadros, cuadros);

        //CABEZA DE SERPIENTE
        pintor.setColor(Color.GREEN);
        pintor.fillRect(corazon.x *cuadros, corazon.y*cuadros, cuadros, cuadros);

        //SERPIENTE CUERPO
        for (int i=0; i<SerpienteCuerpo.size(); i++){
            tile ParteSerpiente = SerpienteCuerpo.get(i);
            pintor.fillRect(ParteSerpiente.x * cuadros , ParteSerpiente.y * cuadros,cuadros, cuadros);
        }

        //PUNTAJES
        pintor.setFont(new Font("Arial", Font.PLAIN, 16));
        if(findeljuego){
            pintor.setColor(Color.RED);
            pintor.drawString("FIN DEL JUEGO: " + String.valueOf(SerpienteCuerpo.size()), cuadros - 16, cuadros);
        } else {
            pintor.drawString("PUNTAJE: " + String.valueOf(SerpienteCuerpo.size()), cuadros - 16, cuadros);
        }

    }

    public void placeComida(){
        comida.x=aleatorio.nextInt(altura/cuadros);
        comida.y=aleatorio.nextInt(ancho/cuadros);
    }

    public boolean colision (tile tile1, tile tile2){
        return tile1.x == tile2.x && tile1.y == tile2.y;

    }

    public void movimiento(){
        if (colision(corazon, comida)){
            SerpienteCuerpo.add(new tile(comida.x, comida.y));
            placeComida();
        }

        //Cuerpo de la Serpiente
        for (int i=SerpienteCuerpo.size()-1; i >= 0; i--){
            tile SerpienteParte = SerpienteCuerpo.get(i);
            if (i==0){
                SerpienteParte.x = corazon.x;
                SerpienteParte.y = corazon.y;
            } else {
                tile prevSerpienteCuerpo = SerpienteCuerpo.get(i-1);
                SerpienteParte.x = prevSerpienteCuerpo.x;
                SerpienteParte.y = prevSerpienteCuerpo.y;
            }
        }

        //Serpiete Corazon
        corazon.x += velocidadX;
        corazon.y +=velocidadY;

        //FIN DEL JUEGO
        for (int i = 0; i<SerpienteCuerpo.size(); i++){
            tile serpieteparte = SerpienteCuerpo.get(i);

            if(colision(corazon, serpieteparte)){
                findeljuego = true;
            }
        }

        if(corazon.x*cuadros < 0 || corazon.x*cuadros > ancho || corazon.y*cuadros<0 || corazon.y> altura){
            findeljuego = true;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        movimiento();
        repaint();
        if(findeljuego){
            mover.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()== KeyEvent.VK_UP && velocidadY != 1){
            velocidadX = 0;
            velocidadY = -1;
        } else if (e.getKeyCode()==KeyEvent.VK_DOWN && velocidadY != -1){
            velocidadX = 0;
            velocidadY = 1;
        } else if (e.getKeyCode()==KeyEvent.VK_LEFT && velocidadX != 1){
            velocidadX = -1;
            velocidadY = 0;
        } else if (e.getKeyCode()==KeyEvent.VK_RIGHT && velocidadX != -1){
            velocidadX = 1;
            velocidadY = 0;
        }

    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

}
