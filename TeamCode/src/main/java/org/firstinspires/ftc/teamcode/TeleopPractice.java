package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "TeleopPractice", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class TeleopPractice extends LinearOpMode {
    private DcMotor outtake;
    private DcMotor outtake2;
    private DcMotor Bintake;
    private DcMotor Fintake;

    private Servo Al;
    private Servo Ar;
    private DcMotor Bl;
    private DcMotor Br;
    private DcMotor Fl;
    private DcMotor Fr;
    public double forwards;
    public double rotation;
    public double strafe;




    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {



        outtake = hardwareMap.get(DcMotor.class, "outtake");
        outtake2 = hardwareMap.get(DcMotor.class, "outtake2");

        Al = hardwareMap.get(Servo.class, "Al");
        Ar = hardwareMap.get(Servo.class, "Ar");

        Fl = hardwareMap.get(DcMotor.class, "Fl" );
        Bl = hardwareMap.get(DcMotor.class, "Bl");
        Fr = hardwareMap.get(DcMotor.class, "Fr");
        Br = hardwareMap.get(DcMotor.class, "Br");

        Bintake = hardwareMap.get(DcMotor.class, "Bintake");
        Fintake = hardwareMap.get(DcMotor.class, "Fintake");

        Fl.setDirection(DcMotor.Direction.REVERSE);
        Bl.setDirection(DcMotor.Direction.REVERSE);

        Bintake.setDirection(DcMotor.Direction.REVERSE);
        outtake2.setDirection(DcMotorSimple.Direction.REVERSE);

        Br.setDirection(DcMotorSimple.Direction.REVERSE);


        Fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        Bintake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);



        // Code here runs on initialization

        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while(opModeIsActive()) {

            forwards = gamepad1.left_stick_y;
            strafe = gamepad1.left_stick_x;
            rotation = gamepad1.right_stick_x;

            double FlPower = (forwards - rotation - strafe);
            double FrPower = (forwards + rotation + strafe);
            double BlPower = (forwards - rotation + strafe);
            double BrPower = (forwards + rotation - strafe);

            telemetry.addData("Bl power", BlPower);
            telemetry.addData("Fl power", FlPower);
            telemetry.addData("Br power", BrPower);
            telemetry.addData("Fr power", FrPower);
            telemetry.update();


            if (gamepad1.dpad_up) {
                outtake.setPower(1);
                outtake2.setPower(1);
            }
            if (gamepad1.x) {
                outtake.setPower(0);
                outtake2.setPower(0);
                Bintake.setPower(0);
                Fintake.setPower(0);

            }
            Fl.setPower(FlPower);
            Bl.setPower(BlPower);
            Br.setPower(BrPower);
            Fr.setPower(FrPower);



            if (gamepad1.b) {
                Bintake.setPower(0.5);
                Fintake.setPower(0.7);
            }
            if(gamepad1.a){
                Bintake.setPower(-1);
                Fintake.setPower(0.6);
            }
            if (gamepad1.y) {
                Bintake.setPower(-1);
                Fintake.setPower(-1);
            }


            if (gamepad1.dpad_up) {
                Al.setPosition(0);
                Ar.setPosition(1);
            }
            if (gamepad1.dpad_down) {
                Al.setPosition(1);
                Ar.setPosition(0);
            }
            //Code here loops after start is pressed, this is where most of your code will go
        }
        }
    }

