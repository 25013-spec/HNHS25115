package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;


import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.LinkedList;
import java.util.Queue;


@TeleOp(name = "ColourSensorTemplate", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class ColourSensorTemplate extends LinearOpMode {
    private RevColorSensorV3 colourSensor;
    private DcMotor intake;
    private int G;
    private int B;
    private int R;
    private double distance;
    String previousDetection;
    String currentDetection;

    Queue<String> ballOrder = new LinkedList<>();

    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {

        colourSensor = hardwareMap.get(RevColorSensorV3.class, "colourSensor");

        // Code here runs on initialization

        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while(opModeIsActive()){
            R = colourSensor.red();
            B = colourSensor.blue();
            G = colourSensor.green();
            distance = colourSensor.getDistance(DistanceUnit.CM);


            if(distance<5) {
                if (G / 2 > B) {
                    currentDetection = "Pollen";
                } else {
                    if (B > R) {
                        currentDetection = "Nectar(B)";
                    } else {
                        currentDetection = "Nectar(R)";
                    }
                }
            } else{
                currentDetection = "none";
            }


            if(currentDetection != previousDetection && currentDetection != "none"){
                ballOrder.add(currentDetection);
            }
            previousDetection = currentDetection;
            if(ballOrder.size()>4){
                ballOrder.clear();
            }


            telemetry.addData("Queue", ballOrder);
            telemetry.update();
        }
    }
}