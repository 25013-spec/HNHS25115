package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;


import java.util.LinkedList;
import java.util.Queue;


@TeleOp(name = "Esophagus", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class BlueColourSensorTemplate extends LinearOpMode {
    private ColourSensor frontSensor;
    private ColourSensor backSensor;
    private ColourSensor middleSensor;

    private String nextBall;

    private String previousDetection;
    private String currentDetection1;
    private String currentDetection2;

    private Servo hoodSize;
    private DcMotor outtake;
    private DcMotor transfer;
    private DcMotor intake;

    Queue<String> ballOrder = new LinkedList<>();

    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {
        frontSensor = new ColourSensor(hardwareMap,"frontSensor");
        backSensor = new ColourSensor(hardwareMap,"backSensor");
        middleSensor = new ColourSensor(hardwareMap,"middleSensor");

        outtake = hardwareMap.get(DcMotor.class, "outtake");

        transfer = hardwareMap.get(DcMotor.class, "transfer");

        intake = hardwareMap.get(DcMotor.class, "intake");

        hoodSize = hardwareMap.get(Servo.class, "hoodSize");

        // Code here runs on initialization

        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while(opModeIsActive()){
            frontSensor.update();
            backSensor.update();
            middleSensor.update();

            currentDetection1 = middleSensor.result;
            currentDetection2 = backSensor.result;

            if(currentDetection1 != previousDetection && currentDetection1 != "none"){
                ballOrder.add(currentDetection1);
            }
            previousDetection = currentDetection1;
            if(ballOrder.size()>4){
                intake.setPower(-1); //too many balls, so reverse
            } else{
                intake.setPower(1);
            }



            if(!ballOrder.isEmpty()){
                nextBall = ballOrder.peek();
            }   else{
                nextBall = null;
            }

            telemetry.addData("Queue", ballOrder);
            telemetry.update();

            if(ballOrder.size() == 4){
                outtake.setPower(1); // intake starts running
                do{
                    if(nextBall == "P"){
                        hoodSize.setPosition(0); // small ball
                    }   else{
                        hoodSize.setPosition(0.4); // big ball
                    }

                    sleep(500); // (0.5 seconds) let the outtake speed back up (may need to be changed)

                    transfer.setPower(0.75); //move the balls to the outtake

                    ballOrder.poll(); // get rid of the next ball

                } while(!ballOrder.isEmpty());

            }

        }
    }
}