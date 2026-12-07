package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "ShooterIntake", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class ShooterIntake extends LinearOpMode {
    private DcMotor intake;
    private DcMotor intake1;
    private DcMotor Outtake;

    private DcMotor Outtake1;





    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {

        // Code here runs on initialization
        intake = hardwareMap.get(DcMotor.class, "frontIntake");
        intake1 = hardwareMap.get(DcMotor.class, "backIntake");
        Outtake = hardwareMap.get(DcMotor.class, "outtake");
        Outtake1 = hardwareMap.get(DcMotor.class, "outtake2");

        Outtake.setDirection(DcMotorSimple.Direction.REVERSE);


        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while(opModeIsActive()){
            if(gamepad1.a){
                intake.setPower (1);
                intake1.setPower(1);
            }
            if(gamepad1.x){
                intake.setPower(0);
                intake1.setPower(0);
            }


            if(gamepad1.dpadDownWasPressed()){
                Outtake.setPower(0.4);
                Outtake1.setPower(0.4);

            } else{
                Outtake.setPower(0);
                Outtake1.setPower(0);
            }
            if(gamepad1.dpadLeftWasPressed()){
                Outtake.setPower(0.45);
                Outtake1.setPower(0.45);
            }
            if(gamepad1.dpadUpWasPressed()){
                Outtake.setPower(0.5);
                Outtake1.setPower(0.5);
            }
            if(gamepad1.dpadRightWasPressed()){
                Outtake.setPower(0.55);
                Outtake1.setPower(0.55);
            }
            if(gamepad1.b){
                intake.setPower (1);
                intake1.setPower(-1);
            }


            //Code here loops after start is pressed, this is where most of your code will go

        }
    }
}