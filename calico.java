import java.awt.*;
import javax.swing.*;
import java.io.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
 
class CalicoMove3 extends JFrame{
    static Image dbImage;
    static Graphics dbg;
    Image background;
    Image house1;
    Image house2;
    Image house3;
    Image house4;
    Image houseNow;
    Image houseThen;
    Image houseThenTwo;
    Image houseThenThree;
    Image houseThenFour;
    private int houseCount = 1;
    private int housex = 100;
    private int housey = 200;
    private int housexx;
    private int houseyy;
    private int housexxx;
    private int houseyyy;
    private int housexxxx;
    private int houseyyyy;
    private int housexxxxx;
    private int houseyyyyy;
 
 
    public class AL extends KeyAdapter{
		public void keyPressed(KeyEvent e){
			int keyCode = e.getKeyCode();
			if(keyCode == e.VK_LEFT){
				if (housex > 10) {
					housex-=4;
				}
				repaint();
			}
			if(keyCode == e.VK_RIGHT){
				if (housex < 620) {
					housex+=4;
				}
				repaint();
			}
			if(keyCode == e.VK_UP){
				if (housey > 40 ) {
					housey-=4;
				}
				repaint();
			}
			if(keyCode == e.VK_DOWN){
				if (housey < 760) {
					housey+=4;
				}
				repaint();
			}
			if(keyCode == e.VK_SPACE){
				switch (houseCount) {
				case 1: houseNow = house2;
					houseCount = 2;
					break;
				case 2: houseNow = house3;
					houseCount = 3;
					break;
				case 3: houseNow = house4;
					houseCount = 4;
					break;
				case 4: houseNow = house1;
					houseCount = 1;
					break;
				}
				repaint();
			}
			if(keyCode == e.VK_ENTER){
				houseThenFour = houseThenThree;
				houseThenThree = houseThenTwo;
				houseThenTwo = houseThen;
				houseThen = houseNow;
				houseNow = house1;
				housexxxxx = housexxxx;
				houseyyyyy = houseyyyy;
				housexxxx = housexxx;
				houseyyyy = houseyyy;
				housexxx = housexx;
				houseyyy = houseyy;
				housexx = housex;
				houseyy = housey;
				housex = 100;
				housey = 200;
				repaint();
			}
		}
    }
 
    public CalicoMove3() {
    	background = new ImageIcon(CalicoMove3.class.getResource("bk.jpg")).getImage();
	house1 = new ImageIcon(CalicoMove3.class.getResource("calico2.jpg")).getImage();
	house2 = new ImageIcon(CalicoMove3.class.getResource("calico3.jpg")).getImage();
	house3 = new ImageIcon(CalicoMove3.class.getResource("calico4.jpg")).getImage();
	house4 = new ImageIcon(CalicoMove3.class.getResource("calico5.jpg")).getImage();
 	houseNow = house1;

    	addKeyListener(new AL());
    	setTitle("Calico Build");
    	setSize(800,1000);
    	setResizable(false);
    	setLocationRelativeTo(null);
    	setVisible(true);
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
 
    public void paint(Graphics g){
		dbImage = createImage(getWidth(),getHeight());
		dbg = dbImage.getGraphics();
		paintComponent(dbg);
		g.drawImage(dbImage,0,0,this);
	}
 
    public void paintComponent(Graphics g){
    	g.drawImage(background,0,0,this);
	g.drawImage(houseThenFour,housexxxxx,houseyyyyy,this);
	g.drawImage(houseThenThree,housexxxx,houseyyyy,this);
	g.drawImage(houseThenTwo,housexxx,houseyyy,this);
	g.drawImage(houseThen,housexx,houseyy,this);
	g.drawImage(houseNow,housex,housey,this);
    }
 
    public static void main(String[] args){
    	new CalicoMove3();
    }
 
}
