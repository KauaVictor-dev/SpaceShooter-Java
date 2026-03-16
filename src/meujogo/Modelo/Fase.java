package meujogo.Modelo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class Fase extends JPanel implements ActionListener {

    private Image fundo;
    private Player player;
    private Timer timer;
    private List<Enemy1> enemy1;
    private boolean emJogo;

    public Fase() {
        setFocusable(true);
        setDoubleBuffered(true);

        ImageIcon referencia = new ImageIcon("res\\JogoJava\\background.jpeg");
        fundo = referencia.getImage();
        player = new Player();
        player.load();

        addKeyListener(new TecladoAdapter());

        timer = new Timer(5, this);
        timer.start();

        inicializaInimigos();
        emJogo = true;
    }

    public void inicializaInimigos(){
        int coordenadas[] = new int[40];
        enemy1 = new ArrayList<Enemy1>();

        for (int i = 0; i < coordenadas.length; i++) {
            int x = (int)(Math.random() * 8000 + 1024);
            int y = (int)(Math.random() * 650 + 30);
            enemy1.add(new Enemy1(x,y));
        }
    }
    public void paint(Graphics g) {
        Graphics2D graficos = (Graphics2D) g;
        if (emJogo == true){

            graficos.drawImage(fundo, 0, 0, getWidth(), getHeight(), null);
            graficos.drawImage(player.getImagem(), player.getX(), player.getY(),120,80,this);

            List<Tiro> tiros = player.getTiros();
            for (int i = 0; i < tiros.size(); i++){
                Tiro m = tiros.get(i);
                m.load();
                graficos.drawImage( m.getImagem(), m.getX(), m.getY(), 80, 60, this);
            }

            for (int o= 0; o < enemy1.size(); o++) {
                Enemy1 in = enemy1.get(o);
                in.load();
                graficos.drawImage(in.getImagem(), in.getX(), in.getY(),120,80, this );
            }
        } else {
            ImageIcon fimDeJogo = new ImageIcon("res\\JogoJava\\gameover.jpeg");
            graficos.drawImage(fimDeJogo.getImage(),0,0,null);
        }


        g.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        player.update();

        List<Tiro> tiros = player.getTiros();
        for (int i = 0; i < tiros.size(); i++){
            Tiro m = tiros.get(i);
                if ( m.isVisible()) {
                    m.update();
                } else {
                    tiros.remove(i);
                }
        }

        for (int o= 0; o < enemy1.size(); o++){
            Enemy1 in = enemy1.get(o);
                if(in.isVisible()){
                    in.update();
                } else {
                    enemy1.remove(o);
                }
    }
        checarColisoes();
        repaint();
    }

    public void checarColisoes() {
        Rectangle formaNave = player.getBounds();
        Rectangle formaEnemy1;
        Rectangle formaTiro;

        for (int i = 0; i < enemy1.size(); i++) {
            Enemy1 tempEnemy1 = enemy1.get(i);
            formaEnemy1 = tempEnemy1.getBounds();
                if(formaNave.intersects(formaEnemy1)){
                    player.setVisivel(false);
                    tempEnemy1.setVisible(false);
                    emJogo = false;
                }
        }

        List<Tiro> tiros = player.getTiros();
        for (int j = 0; j < tiros.size(); j++){
            Tiro tempTiro = tiros.get(j);
            formaTiro = tempTiro.getBounds();
            for(int o = 0; o < enemy1.size(); o++){
                Enemy1 tempEnemy1 = enemy1.get(o);
                formaEnemy1 = tempEnemy1.getBounds();
                if(formaTiro.intersects(formaEnemy1)){
                    tempEnemy1.setVisible(false);
                    tempTiro.setVisible(false);

                }
            }
        }

    }

    private class TecladoAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            player.keyPressed(e);
        }

        public void keyReleased(KeyEvent e) {
            player.KeyRelease(e);
        }
    }
}
