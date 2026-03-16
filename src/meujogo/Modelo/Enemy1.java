package meujogo.Modelo;

import javax.swing.*;
import java.awt.*;

public class Enemy1 {

    private Image imagem;
    private int x,y;
    private int largura = 120;
    private int altura = 80;
    private boolean isVisible;

    //private static final int LARGURA = 928;
    private static double VELOCIDADE = 3;

    public Enemy1(int x, int y) {
        this.x = x;
        this.y = y;
        isVisible = true;
    }

    public void load (){
        ImageIcon referencia = new ImageIcon("res//JogoJava//inimigo.png");
        imagem = referencia.getImage();

    }

    public void update (){
        this.x -= VELOCIDADE;
        //if(x > LARGURA){
           // isVisible = false;

       // }

    }

    public Rectangle getBounds(){
        return new Rectangle(x + 10, y + 10, largura - 20, altura - 20);
    }

    public int getX() {
        return x;
    }


    public int getY() {
        return y;
    }


    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        isVisible = visible;
    }

    public static double getVELOCIDADE() {
        return VELOCIDADE;
    }

    public static void setVELOCIDADE(double VELOCIDADE) {
        Enemy1.VELOCIDADE = VELOCIDADE;
    }

    public Image getImagem() {
        return imagem;
    }
}


