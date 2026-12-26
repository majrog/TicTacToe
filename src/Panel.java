import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.util.function.Consumer;

class Panel extends JPanel {

    private char[][] plansza = new char[3][3];
    private char aktualnyGracz='X';
    private boolean koniecGry=false;
    private Consumer<Character> onZmianaGracza;

    public Panel() {

      addMouseListener(new UchwytMyszki());

}

    public char getAktualnyGracz() {
        return aktualnyGracz;
    }

    public void setOnZmianaGracza(Consumer<Character> onZmianaGracza) {
        this.onZmianaGracza = onZmianaGracza;
    }

    public boolean czyRemis(){
        boolean wynik=true;
        for(int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                if(plansza[i][j]=='\0'){
                    wynik=false;
                }
            }
        }
        return wynik;
    }

    public void nowaGra(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                plansza[i][j]='\0';
            }
        }
        aktualnyGracz='X';
        koniecGry=false;
        repaint();
        if(onZmianaGracza!=null){
            onZmianaGracza.accept(aktualnyGracz);
        }
    }
@Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

    g2.draw(new Line2D.Double(0,100,300,100));
    g2.draw(new Line2D.Double(0,200,300,200));
    g2.draw(new Line2D.Double(100,0,100,300));
    g2.draw(new Line2D.Double(200,0,200,300));

    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            int x = j * 100;
            int y = i * 100;
            if (plansza[i][j] == 'X') {

                g2.draw(new Line2D.Double(x+20,y+20,x+80,y+80));
                g2.draw(new Line2D.Double(x+80,y+20,x+20,y+80));
            } else if (plansza[i][j]=='O'){
                g2.draw(new Ellipse2D.Double(x+20,y+20,60,60));
            }
        }
    }

    }

    private class UchwytMyszki extends MouseAdapter {


    @Override
    public void mouseClicked(MouseEvent e) {

        if(koniecGry){
            return;
        }

        int x = e.getX();
        int y = e.getY();
        int wiersz=y/100;
        int kolumna=x/100;

        if((wiersz>2 || wiersz<0) || (kolumna>2 || kolumna<0)){
            System.out.println("Obszar poza planszą.");
            return;
        }
        if(plansza[wiersz][kolumna]!='\0') {
            return;
        }
        plansza[wiersz][kolumna] = aktualnyGracz;
        repaint();

    for(int i=0;i<3;i++) {
        if ((plansza[i][0] == aktualnyGracz && plansza[i][0] != '\0') &&
                (plansza[i][1] == aktualnyGracz && plansza[i][1] != '\0') &&
                (plansza[i][2] == aktualnyGracz && plansza[i][2] != '\0')) {
            System.out.println("Wygrana!");
            koniecGry=true;
        } else if ((plansza[0][i] == aktualnyGracz && plansza[0][i] != '\0') &&
                (plansza[1][i] == aktualnyGracz && plansza[1][i] != '\0') &&
                (plansza[2][i] == aktualnyGracz && plansza[2][i] != '\0')) {
            System.out.println("Wygrana!");
            koniecGry=true;
        }
    }
    if ((plansza[0][0] == aktualnyGracz && plansza[0][0] != '\0') &&
            (plansza[1][1] == aktualnyGracz && plansza[1][1] != '\0') &&
            (plansza[2][2] == aktualnyGracz && plansza[2][2] != '\0')) {
        System.out.println("Wygrana!");
        koniecGry=true;
    } else if ((plansza[2][0] == aktualnyGracz && plansza[2][0] != '\0') &&
            (plansza[1][1] == aktualnyGracz && plansza[1][1] != '\0') &&
            (plansza[0][2] == aktualnyGracz && plansza[0][2] != '\0')) {
        System.out.println("Wygrana!");
        koniecGry=true;
    }
        if (koniecGry) {
            return;
        }
        if(czyRemis()){
            System.out.println("Remis!");
            koniecGry=true;
            return;
        }


            if (aktualnyGracz == 'X') aktualnyGracz = 'O';
            else if (aktualnyGracz == 'O') aktualnyGracz = 'X';
        if(onZmianaGracza!=null) {
            onZmianaGracza.accept(aktualnyGracz);
        }



    }
}
}


