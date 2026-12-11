package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@Disabled //REMOVE THIS LINE - it makes it so it doesn't show up on the driver station
@TeleOp(name = "Template", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class LinearOpModeTemplate extends LinearOpMode {
    private DcMotor flywheel;
    private Servo hood;
    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {

        flywheel = hardwareMap.get(DcMotor.class, "flywheel");

        hood = hardwareMap.get(Servo.class, "HoodAdjust");

        // Code here runs on initialization

        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while(opModeIsActive()){
            if(gamepad1.left_bumper){
                hood.setPosition(1);
            }
            if(gamepad1.right_bumper){
                hood.setPosition(0);
            }
            if(gamepad1.a){
                flywheel.setPower(1);
            }

            //Code here loops after start is pressed, this is where most of your code will go

        }
    }
}