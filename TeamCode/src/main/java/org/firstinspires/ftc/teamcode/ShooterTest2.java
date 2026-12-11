package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "ShooterTest2", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class ShooterTest2 extends LinearOpMode {
    private DcMotor flywheel;
    private static final double Power = 1;
    private DcMotor intake;
    private Servo hood;
    private double servoPos;
    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {

        intake = hardwareMap.get(DcMotor.class, "intake");

        flywheel = hardwareMap.get(DcMotor.class, "flywheel");

        hood = hardwareMap.get(Servo.class, "HoodAdjust");

        servoPos = 0;

        // Code here runs on initialization

        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while(opModeIsActive()){
            if(gamepad1.left_bumper){
                servoPos = 0.4;
            }
            if(gamepad1.right_bumper){
                servoPos = 0;
            }
            if(gamepad1.a){
                flywheel.setPower(-1);
            }
            hood.setPosition(servoPos);
            if(gamepad1.left_trigger_pressed){
                intake.setPower(Power);

            }
            //Code here loops after start is pressed, this is where most of your code will go
        }
    }
}