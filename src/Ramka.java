import javax.swing.*;
import java.awt.*;

public class Ramka extends JFrame {

    public static final int SZER = 300;
    public static final int WYS = 200;

    public Ramka(){
        setTitle("Kółko i krzyżyk");
        setSize(SZER,WYS);
        Panel panel = new Panel();
        Container powZawartości = getContentPane();
        powZawartości.add(panel);
    }

}
