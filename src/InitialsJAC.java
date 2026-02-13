import apcslib.*;
import java.awt.Color;


public class InitialsJAC
{

  public static void main(String[] args)
  {
    DrawingTool pen; // These are variable declarations. They tell what data type the variable is.
    SketchPad paper; /* pen is an instance of an object the DrawingTool class
						DrawingTool is a class that defines as a template of objects that have attirbutes (nouns)
						behaviors (verbs) */

    paper = new SketchPad(1000, 1000); 
    pen = new DrawingTool(paper);

    pen.up();
    pen.move(-40,300);
    pen.down();
    pen.drawString("Joren Allain Carillo");

    
    pen.setColor(Color.blue);
    pen.setWidth(20);
    pen.up();
    pen.move(-280,140);
    pen.down();
    pen.move(-120,140);
    pen.up();
    pen.move(-200,140);
    pen.down();

    pen.move(-200,-60);
    pen.setDirection(270);
    for (int i = 0; i <= 16; i++)
    {
        pen.turnRight(10);
        pen.forward(7);

    }

    pen.setColor(Color.magenta);
    pen.up();
    pen.move(0,140);
    pen.down();
    pen.move(80,-100);
    pen.up();
    pen.move(-30,20);
    pen.down();
    pen.move(30,20);
    pen.up();
    pen.move(-80,-100);
    pen.down();
    pen.move(0,140);
    

    pen.up();
    pen.setColor(Color.cyan);
    pen.move(280,-100);
    pen.down();

    for(int i = 0; i <= 180; i++)
    {
        pen.setDirection(180 - i);
        pen.forward(2.2);
    }
    
    

  }
}