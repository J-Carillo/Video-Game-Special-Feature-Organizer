/**
 *  This class will create a piece of paper and a pen,
 *  place the pen on the paper and then draw a square 280 units on
 *  each side to the left of the origin.  It will also draw a circle
 *  of radius 160 to the right of the origin.
 */
import apcslib.*;
import java.awt.Color;

public class drawJC
{
  
  public static void main(String[] args)
  {
    DrawingTool pen; // These are variable declarations. They tell what data type the variable is.
    SketchPad paper; /* pen is an instance of an object the DrawingTool class
						DrawingTool is a class that defines as a template of objects that have attirbutes (nouns)
						behaviors (verbs) */

    paper = new SketchPad(2000, 1000); 
    pen = new DrawingTool(paper);

	pen.up();
	pen.move(0,400);
	pen.down();
	pen.drawString("Joren Carillo");
	// draw the square for the house
	pen.setColor(Color.green);
	pen.setWidth(3);
	pen.up();
	pen.move(-400, -140);
	pen.down();
	pen.move(-400,140);
	pen.move(-120,140);
	pen.move(-120,-140);
	pen.move(-400,-140);
	pen.up();
	pen.move(-260,0);
	

	// enter code here to draw the other requirements for the house

	pen.setColor(Color.black);
	pen.move(-300,-140);     //for the door of the house
	pen.down();
	pen.move(-300,-40);
	pen.move(-220,-40);
	pen.move(-220,-140);
	pen.up();
	pen.move(-260,-140);
	pen.down();
	pen.move(-260,-40);

	pen.up();
	pen.move(-250,-100);    
	pen.down();
	pen.drawCircle(3);
	pen.up();
	pen.move(-270,-100);
	pen.down();
	pen.drawCircle(3);
	pen.up();

	pen.setColor(Color.blue);
	pen.move(-300,40);    //code for the window
	pen.down();
	pen.move(-300,100);
	pen.move(-360,100);
	pen.move(-360,40);
	pen.move(-300,40);
	pen.up();

	pen.move(-330,40);		//lines for the left window
	pen.down();
	pen.move(-330,100);
	pen.up();
	pen.move(-300,70);
	pen.down();
	pen.move(-360,70);
	pen.up();
	pen.move(-315,60);
	pen.down();

	pen.setColor(Color.black);
	pen.drawCircle(10);   //person looking out of the window
	pen.up(); 
	pen.move(-310,50);
	pen.down();
	pen.move(-310,40);
	pen.up();
	pen.move(-320,50);
	pen.down();
	pen.move(-320,40);
	pen.up();


	pen.setColor(Color.blue);
	pen.move(-220,40);            //right window
	pen.down();
	pen.move(-160,40);
	pen.move(-160,100);
	pen.move(-220,100);
	pen.move(-220,40);
	pen.up();
	pen.move(-190,40);
	pen.down();
	pen.move(-190,100);
	pen.up();
	pen.move(-160,70);
	pen.down();
	pen.move(-220,70);
	pen.up();
	pen.setColor(Color.black);
	
	


	pen.move(-400,140);          //roof of the house
	pen.down();
	pen.move(-260,280);
	pen.move(-120,140);
	pen.up();

	pen.move(-200,220);          //chimney of the house
	pen.down();
	pen.move(-200,280);
	pen.move(-140,280);
	pen.move(-140,160);
	pen.up();

	pen.setColor(Color.blue);
	pen.move(-160,300);
	pen.down();
	pen.drawCircle(5);
	pen.up();
	pen.move(-180,320);
	pen.down();
	pen.drawCircle(7);
	pen.up();
	pen.move(-160,340);
	pen.down();
	pen.drawCircle(6);
	pen.up();
	pen.move(-160,380);
	pen.down();
	pen.drawCircle(5);
	pen.up();
	pen.move(-180,360);
	pen.down();
	pen.drawCircle(5.5);
	pen.up();
	pen.setColor(Color.black);

	pen.move(-420,-200);      //code for stick figure people
	pen.down();
	pen.drawCircle(20);
	pen.up();
	pen.move(-420,-220);
	pen.down();
	pen.move(-420,-280);
	pen.move(-400,-320);
	pen.up();
	pen.move(-420,-280);
	pen.down();
	pen.move(-440,-320);
	pen.up();
	pen.move(-420,-240);
	pen.down();
	pen.move(-440,-260);
	pen.up();
	pen.move(-420,-240);
	pen.down();
	pen.move(-380,-260);
	pen.up();

	pen.move(-360,-260);
	pen.setColor(Color.orange);
	pen.down();
	pen.drawCircle(20);
	
	pen.setColor(Color.black);
	
	pen.up();
	pen.move(-140,-200);
	pen.down();
	pen.drawCircle(20);
	pen.up();
	pen.move(-140,-220);
	pen.down();
	pen.move(-140,-280);
	pen.move(-160,-320);
	pen.up();
	pen.move(-140,-280);
	pen.down();
	pen.move(-120,-320);
	pen.up();
	pen.move(-140,-240);
	pen.down();
	pen.move(-180,-240);
	pen.up();
	pen.move(-140,-260);
	pen.down();
	pen.move(-180,-260);
	


	// draw the circle for the smiley
	pen.setColor(Color.magenta);
	pen.up();
	pen.move(300, 0);
	pen.down();
	pen.drawCircle(160);
	pen.up();

	// enter code here to draw the other requirements for the smiley

	pen.setColor(Color.red);
	pen.move(120,-100);    //code for the bow tie
	pen.down();
	pen.move(300,-160);
	pen.move(120,-240);
	pen.move(120,-100);
	pen.up();
	pen.move(300,-160);
	pen.down();
	pen.move(480,-100);
	pen.move(480,-240);
	pen.move(300,-160);
	pen.up();

	pen.setColor(Color.black);
	pen.move(200,-40);   //code for the mouth
	pen.down();
	pen.move(400,-40);
	pen.move(300,-100);
	pen.move(200,-40);
	pen.up();

	
	
	pen.move(240,-40);    //code for the 4 different teeth
	pen.down();
	pen.move(240,-60);
	pen.move(270,-60);
	pen.move(270,-40);
	pen.up();

	pen.move(280,-40);
	pen.down();
	pen.move(280,-65);
	pen.move(300,-65);
	pen.move(300,-40);

	pen.up();
	pen.move(310,-40);
	pen.down();
	pen.move(310,-50);
	pen.move(330,-50);
	pen.move(330,-40);
	pen.up();
	pen.move(340,-40);
	pen.down();
	pen.move(340,-55);
	pen.move(360,-55);
	pen.move(360,-40);
	pen.up();

	pen.setColor(Color.red);
	pen.move(300,0);
	pen.down();
	pen.drawCircle(25);   //code for the circular nose
	pen.setColor(Color.black);
	pen.up();
	pen.move(200,60);
	pen.down();
	pen.move(200,80);
	pen.move(280,80);
	pen.move(280,60);
	pen.move(200,60);

	
	pen.up();                //code for the eyes of the smiley
	pen.move(240,70);
	pen.down();
	pen.drawCircle(10);
	pen.up();

	pen.move(320,60);      
	pen.down();
	pen.move(320,80);
	pen.move(400,80);
	pen.move(400,60);
	pen.move(320,60);
	pen.up();
	pen.move(360,70);
	pen.down();
	pen.drawCircle(10);
	pen.up();

	pen.move(440,80);
	pen.down();
	pen.move(440,180);   //code for the top hat
	pen.move(380,180);
	pen.move(380,280);
	pen.move(220,280);
	pen.move(220,180);
	pen.move(160,180);
	pen.move(160,80);
	pen.up();
	

  }
}

