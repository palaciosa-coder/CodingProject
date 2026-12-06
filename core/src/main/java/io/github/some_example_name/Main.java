package io.github.some_example_name;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.Random;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {

private Texture playerImage, volleyballImage;
private Sprite player, volleyball;
private SpriteBatch batch;
private int score = 0;
private boolean gameOver = false;
private float volleyballSpeed = 1.0f;
private float speedIncrease = 0.2f;




    @Override
    public void create() {
        // Prepare your application here.
        playerImage = new Texture("player.jpeg");
        player = new Sprite(playerImage);
        volleyballImage = new Texture("volleyball.png");
        volleyball = new Sprite(volleyballImage);
        batch = new SpriteBatch();   
        
        player.setPosition(180, -50); 
        player.setSize(200, 200); 
        volleyball.setPosition(275, 420);
        volleyball.setSize(50, 50); 


    }

    @Override
    public void resize(int width, int height) {
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        if(width <= 0 || height <= 0) return;

        // Resize your application here. The parameters represent the new window size.
    }

    public class Player extends Sprite {        
   // private String filename = "player.jpeg";
    private float width = 200;
    private float height = 200;

    // In main, add: private Player dog; // instead of Sprite
    // dog = new Player(); in create()
    public Player()  {    
        super(new Texture("player.jpeg")); 
        setSize(width, height);         
    }
    
}

    public void input() {

        float speed = 200; // can adjust, if viewport, use .2f 
        float delta = Gdx.graphics.getDeltaTime(); // for all hw frame rate
         if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            player.translateX(-speed*delta); // Move left
         }
         if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            player.translateX(speed*delta); 
         }
    }
    public void onCollision() {
         Rectangle playerHitbox = player.getBoundingRectangle();
         float padX = 50; // Removes 10 pixels from the left and 10 from the right (20 total)
         float padY = 25; // Removes 15 pixels from the top and 15 from the bottom (30 total)
         playerHitbox.set(
         playerHitbox.x + padX,
         playerHitbox.y + padY,
         playerHitbox.width - (padX * 2),
         playerHitbox.height - (padY * 2));
         Rectangle ballHitbox = volleyball.getBoundingRectangle();
         Random rand = new Random();
         int num = rand.nextInt(400); 


         if (playerHitbox.overlaps(ballHitbox)) {
             System.out.println("Collision");
            volleyball.setPosition(num,400);
            score++;
            volleyballSpeed += speedIncrease;
             Gdx.graphics.setTitle("Score: "+ score);
    
           }
}


    @Override
    public void render() {
        input();
        onCollision();
        // Draw your application here.
        ScreenUtils.clear(Color.WHITE);  
        batch.begin();
        player.draw(batch); 
        volleyball.draw(batch);          
        batch.end();
        volleyball.translateY(-volleyballSpeed);
        if (volleyball.getY() < 0) {
         gameOver = true;
        }


        player.setX(MathUtils.clamp(player.getX(), 0, 
                             Gdx.graphics.getWidth() - player.getWidth()));
        player.setY(MathUtils.clamp(player.getY(), 0, 
                             Gdx.graphics.getHeight() - player.getHeight()));

    if (gameOver) {
        batch.begin();

        batch.end();

        Gdx.graphics.setTitle("GAME OVER! Final Score: " + score);
    }
    }


    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void dispose() {
        // Destroy application's resources here.
    }
}