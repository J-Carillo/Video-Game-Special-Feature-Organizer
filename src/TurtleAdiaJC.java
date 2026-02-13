import TurtleGraphics.RainbowPen;
import java.awt.Color;

public class TurtleAdiaJC
{
    public static void main(String[] args)
    {
        RainbowPen pen = new RainbowPen();

		pen.up();
		pen.turn(420);
		pen.move(300);
		pen.turn(240);
		pen.down();

        double step = 5;
        double angle = 0;

        
        for (int petal = 0; petal < 36; petal++)
        {
            
            step = 5;

            for (int i = 0; i < 120; i++)
            {
                pen.move(step);
                pen.turn(60);      
                step += 0.4;       
            }

            
            pen.turn(10);
        }
    }
}

