package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
@Config
@TeleOp(name = "ShooterIntake", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class ShooterIntake extends LinearOpMode {
    private DcMotor Fintake;
    private DcMotor Bintake;
    private DcMotorEx outtake;

    private DcMotorEx outtake2;

    public static double p = 15;
    public static double f = 10;


    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {

        // Code here runs on initialization
        Fintake = hardwareMap.get(DcMotor.class, "Fintake");
        Bintake = hardwareMap.get(DcMotor.class, "Bintake");
        outtake = hardwareMap.get(DcMotorEx.class, "outtake");
        outtake2 = hardwareMap.get(DcMotorEx.class, "outtake2");

        outtake2.setDirection(DcMotorSimple.Direction.REVERSE);


        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while(opModeIsActive()){

            outtake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p,0,0,f));
            outtake2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p,0,0,f));

            if(gamepad1.a){
                Fintake.setPower (0.6);
                Bintake.setPower(0.6);
            }

            if(gamepad1.x){
                Fintake.setPower(0);
                Bintake.setPower(0);
               // outtake.setVelocity(0);
                //outtake2.setVelocity(0);
            }


            if(gamepad1.dpad_down){
                outtake.setVelocity(700);
                outtake2.setVelocity(1400);

            }
            if(gamepad1.dpad_left){
                outtake.setVelocity(1000);
                outtake2.setVelocity(1000);
            }
            if(gamepad1.dpad_up){
                outtake.setVelocity(1000);
                outtake2.setVelocity(1000);
            }
            if(gamepad1.dpad_right){
                outtake.setVelocity(1000);
                outtake2.setVelocity(1000);
            }
            if(gamepad1.b){
                Fintake.setPower(0.9);
                Bintake.setPower(-0.8);

            }
            if(gamepad1.left_bumper){
                outtake.setVelocity(1000);
                outtake2.setVelocity(1000);
            }
            if(gamepad1.right_bumper){
                outtake.setVelocity(1000);
                outtake2.setVelocity(1000);
            }
            telemetry.addData("Speed", outtake.getVelocity());
            telemetry.update();

            //Code here loops after start is pressed, this is where most of your code will go

        }
    }
}