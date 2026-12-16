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
@TeleOp(name = "ShooterIntake25115", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class ShooterIntake extends LinearOpMode {
    private DcMotor Fintake;
    private DcMotor Bintake;

    private DcMotorEx outtake2;

    public static double p = 60;
    public static double f = 15;
    public static double targetSpeed;

    //private FtcDashboard dashboard;
   // private TelemetryPacket packet;


    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {

        // Code here runs on initialization

      //  dashboard = FtcDashboard.getInstance();
        Fintake = hardwareMap.get(DcMotor.class, "Fintake");
        Bintake = hardwareMap.get(DcMotor.class, "Bintake");
        outtake2 = hardwareMap.get(DcMotorEx.class, "outtake2");

        outtake2.setDirection(DcMotorSimple.Direction.REVERSE);


        outtake2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p,0,0,f));


        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while(opModeIsActive()){
         //   packet = new TelemetryPacket();
            outtake2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p,0,0,f));

            if(gamepad1.a){
                Fintake.setPower (0.8);
                Bintake.setPower(1);
            }

            if(gamepad1.x){
                Fintake.setPower(0);
                Bintake.setPower(0);
                outtake2.setVelocity(0);
                //speed =0);
            }

            if(gamepad1.b){
                Fintake.setPower (1);
                Bintake.setPower(-1);
            }

            if(gamepad1.dpad_down){
                outtake2.setVelocity(2000);
            }



           // outtake2.setVelocity(targetSpeed);
          //  packet.put("targetSpeed", targetSpeed);
           // packet.put("currentSpeed", outtake2.getVelocity());
           // dashboard.sendTelemetryPacket(packet);
           // telemetry.addData("Speed", outtake2.getVelocity());
          //  telemetry.update();

            //Code here loops after start is pressed, this is where most of your code will go

        }
    }
}