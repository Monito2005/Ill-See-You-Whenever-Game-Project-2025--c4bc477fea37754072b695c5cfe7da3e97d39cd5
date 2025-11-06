import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.jar.JarEntry;

import javax.swing.JPanel;

public class GamePannel extends JPanel implements Runnable{
    // decide screen settings and set variables
    final int originalTileSize = 16; // 16*16 pixels
    final int scale = 3;

    final int tileSize = originalTileSize * scale; //48 * 48 tile
    final int maxscreencol = 16;
    final int maxscreenrow = 12;
    final int screenWidth = tileSize * maxscreencol;
    final int screenheight = tileSize * maxscreenrow;

    //FPS
    int FPS = 60;

    KeyHandler keyH = new KeyHandler();
    Thread gameThread;

    //set player position
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 2;

    public boolean up = false;
    public boolean down = false;
    public boolean left = false;
    public boolean right = false;


    public GamePannel(){
        this.setPreferredSize(new Dimension(screenWidth, screenheight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.requestFocusInWindow();
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void startGameThread(){
        
        gameThread = new Thread(this);
        gameThread.start();

    }

    @Override
    public void run() {
        double drawInterval = 1000000000/FPS; // 0.01666 seconds
        double nextDrawTime = System.nanoTime() + drawInterval; 
        while(gameThread != null){
           long currentTime = System.nanoTime();
           System.out.println("Current Time: " + currentTime);
             
           update();
            
           repaint();
            
            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime / 1000000;
                if(remainingTime < 0){
                    remainingTime = 0;}

                Thread.sleep((long)(remainingTime));
                nextDrawTime += drawInterval;
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
         
    }
}
    public void update(){
        // update player position based on flags
        if(keyH.up == true){
            playerY -= playerSpeed;
        }
        if(keyH.down == true){
            playerY += playerSpeed;
        }
        if(keyH.left == true){
            playerX -= playerSpeed;
        }
        if(keyH.right == true){
            playerX += playerSpeed; 
        }
    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

    g2.setColor(Color.white);

    // draw player rectangle at playerX/playerY
    g2.fillRect(playerX, playerY, tileSize, tileSize);

        g2.dispose();
    }
}
