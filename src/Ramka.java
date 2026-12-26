import javax.swing.*;
import java.awt.*;

public class Ramka extends JFrame {

    public static final int SZER = 300;
    public static final int WYS = 300;

    public Ramka(){
        setTitle("Kółko i krzyżyk");

        Panel panel = new Panel();
        JButton guzikNowaGra = new JButton("Nowa gra");
        JLabel labelAktualnyGracz = new JLabel("Aktualny gracz: "+panel.getAktualnyGracz());
        panel.setOnZmianaGracza(gracz->labelAktualnyGracz.setText("Aktualny gracz: "+gracz));
        guzikNowaGra.addActionListener(e->panel.nowaGra());
        Container powZawartości = getContentPane();

        panel.setPreferredSize(new Dimension(SZER,WYS));
        powZawartości.add(panel,BorderLayout.CENTER);
        powZawartości.add(guzikNowaGra,BorderLayout.SOUTH);
        powZawartości.add(labelAktualnyGracz,BorderLayout.NORTH);
        pack();



    }

}
