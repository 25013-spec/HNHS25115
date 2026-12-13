package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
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

    public static double speed1;


    double targetSpeed1 = 0;
    double targetSpeed2 = 0;

    FtcDashboard dashboard;
    TelemetryPacket packet;


    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {
        dashboard = FtcDashboard.getInstance();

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

            packet = new TelemetryPacket();

            outtake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p,0,0,f));
            outtake2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p,0,0,f));

            packet.put("CurrentSpeed1", outtake.getVelocity());
            packet.put("targetSpeed1", targetSpeed1);
            packet.put("CurrentSpeed2", outtake2.getVelocity());
            packet.put("targetSpeed2", targetSpeed2);
            dashboard.sendTelemetryPacket(packet);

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
                targetSpeed1 = 700;
                targetSpeed2 = speed1;

            }
            if(gamepad1.dpad_left){
                targetSpeed1 = 1000;
                targetSpeed2 = 1000;
            }
            if(gamepad1.dpad_up){
                targetSpeed1 = 1000;
                targetSpeed2 = 1000;
            }
            if(gamepad1.dpad_right){
                targetSpeed1 = 1000;
                targetSpeed2 = 1000;
            }
            if(gamepad1.b){
                Fintake.setPower(1);
                Bintake.setPower(-1);

            }
            if(gamepad1.left_bumper){
                targetSpeed1 = 1000;
                targetSpeed2 = 1000;
            }
            if(gamepad1.right_bumper){
                targetSpeed1 = 1000;
                targetSpeed2 = 1000;
            }

            outtake.setVelocity(targetSpeed1);
            outtake2.setVelocity(targetSpeed2);
            telemetry.addData("Speed", outtake.getVelocity());
            telemetry.update();

            //Code here loops after start is pressed, this is where most of your code will go

        }
    }
}