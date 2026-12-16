package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
//              THESE ARE SOME EXAMPLES OF COMMON MOVEMENTS/ACTIONS FOR TRAJECTORIES
//                .lineToX(40)  //Straight line to an xPos
//                .turn(Math.toRadians(270))  //Turns on the spot (AntiClockwise)
//                .lineToY(-30)  //Straight line to a yPos
//                .waitSeconds(1)  //Waits
//                .splineTo(new Vector2d(-60, 30), Math.toRadians(-120))  //Moves following a curve to a coordinate
//                .strafeTo(new Vector2d(0,-50))  //Moves to a field coordinate whilst maintaining the same heading
//                .strafeToLinearHeading(new Vector2d(50,40), Math.toRadians(-45))  //Moves in a straight to a coordinate and changes its heading simultaneously

public class SoloAuto {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);
        String imagePath = "/Users/anthonyandrews/Downloads/BioBuzzMap.png";

        Image backgroundImg;
        try {
            backgroundImg = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            throw new RuntimeException("Could not load DECODE field image from " + imagePath, e);
        }


        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-61, 14, Math.toRadians(0)))
                .waitSeconds(4) // shoot now
                .splineTo(new Vector2d(-63, 55), Math.toRadians(95))
                .strafeToLinearHeading(new Vector2d(-63, 61), Math.toRadians(90))
                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(-56,52), Math.toRadians(180))
                .setTangent(0)
                .strafeToLinearHeading(new Vector2d(15, 50), Math.toRadians(-20))
                .strafeToLinearHeading(new Vector2d(63, 9), Math.toRadians(180))
                .waitSeconds(3) // shoot not
                .splineTo(new Vector2d(50, 22), Math.toRadians(0))
                .strafeTo(new Vector2d(60, 22))
                .waitSeconds(1.5)
                .strafeTo(new Vector2d(40, 22))
                .strafeToLinearHeading(new Vector2d(61, 9), Math.toRadians(180))
                .waitSeconds(3)
                .strafeToLinearHeading(new Vector2d(50, 9), Math.toRadians(180))
                .strafeToLinearHeading(new Vector2d(45, 55), Math.toRadians(100))
                .build());

        meepMeep.setBackground(backgroundImg)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}