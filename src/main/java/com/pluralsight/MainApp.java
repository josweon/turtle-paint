package com.pluralsight;

import com.pluralsight.forms.Turtle;
import com.pluralsight.forms.World;

import java.awt.*;

public class MainApp
{
    public static void main(String[] args)
    {
        // This starter code to get you familiar with how
        // the TurtleLogo application works

        // The world is your canvas
        World world = new World(400, 400);
        Turtle turtle = new Turtle(world, 0, 0);



        // calculate the hypotenuse (diagonal)
        // a2 + b2 = c2
//        double widthSquared = Math.pow(width, 2);
//        double heightSquared = Math.pow(height, 2);
//        double hypotenuse = Math.sqrt(widthSquared + heightSquared);


        turtle.setPenWidth(3);
        turtle.setColor(Color.RED);

        turtle.penDown();
        turtle.turnLeft(180);
        turtle.forward(25);
        turtle.turnLeft(180);
        turtle.forward(50);
        turtle.turnLeft(180);
        turtle.forward(25);
        turtle.turnLeft(90);
        turtle.forward(60);

        turtle.setDelay(0);
        double stepLength = 0.25;

        for (int i = 0; i < 180; i++) {
            turtle.forward(stepLength);
            turtle.turnRight(1);
        }

    }
}
