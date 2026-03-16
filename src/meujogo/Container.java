package meujogo;

import meujogo.Modelo.Fase;

import javax.swing.*;

public class Container extends JFrame {

    public Container(){
        add (new Fase());
        setTitle("SpaceShip");
        setSize(1024,728);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        this.setResizable(false);
        setVisible(true);
    }

    static void main(String[] args) {
        new Container();

    }
}
