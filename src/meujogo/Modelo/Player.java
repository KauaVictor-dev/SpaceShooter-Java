package meujogo.Modelo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;


public class Player {
    private int x,y;
    private int dx,dy;
    private Image imagem;
    private int altura = 120;
    private int largura = 80;
    private List <Tiro> tiros;
    private boolean isVisivel;


    public Player() {
        this.x = 100;
        this.y = 100;
        isVisivel = true;

        tiros = new ArrayList<Tiro>();
    }

    public void load() {
        ImageIcon referencia = new ImageIcon("res\\JogoJava\\player.png");
        imagem = referencia.getImage();
    }

    public void update() {
        x += dx;
        y += dy;

    }

    public void tiroSimples() {
        if (tiros.size() < 5) {  // só permite até 5 tiros
            int posX = x;
            int posY = y;
            this.tiros.add(new Tiro(posX, posY));
        }
    }

    public Rectangle getBounds(){
        return new Rectangle(x + 10, y + 10, largura - 20, altura - 20);
    }



    public void keyPressed(KeyEvent tecla) {
        int codigo = tecla.getKeyCode();

        if (codigo == KeyEvent.VK_F) {
            tiroSimples();
        }

        if (codigo == KeyEvent.VK_W) {
            dy = -3;
        }
        if (codigo == KeyEvent.VK_S) {
            dy = 3;
        }
        if (codigo == KeyEvent.VK_A) {
            dx = -3;
        }
        if (codigo == KeyEvent.VK_D) {
            dx = 3;
        }
    }

    public int getX() {
        return x;
    }


    public int getY() {
        return y;
    }


    public Image getImagem() {
        return imagem;
    }

    public List<Tiro> getTiros() {
        return tiros;
    }

    public boolean isVisivel() {
        return isVisivel;
    }

    public void setVisivel(boolean visivel) {
        isVisivel = visivel;
    }

    public void KeyRelease(KeyEvent tecla) {
            int codigo = tecla.getKeyCode();

            if (codigo == KeyEvent.VK_W) {
                dy = 0;
            }
            if (codigo == KeyEvent.VK_S) {
                dy = 0;
            }
            if (codigo == KeyEvent.VK_A) {
                dx = 0;
            }
            if (codigo == KeyEvent.VK_D) {
                dx = 0;
            }

        }
    }
