package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;



@TeleOp(name = "25115Teleop", group = "Linear Opmode") //Change the name here to what you want to show on the driver station
public class TeleopFinal extends LinearOpMode {

    private DcMotorEx outtake;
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

    public static double p = 60;
    public static double f = 15;
    public static double targetSpeed;

    double FlPower = 0;
    double FrPower = 0;
    double BlPower = 0;
    double BrPower = 0;

    //Put initialization of variables here

    @Override
    public void runOpMode() throws InterruptedException {


        outtake = hardwareMap.get(DcMotorEx.class, "outtake2");

        Al = hardwareMap.get(Servo.class, "Al");
        Ar = hardwareMap.get(Servo.class, "Ar");

        Fl = hardwareMap.get(DcMotor.class, "Fl");
        Bl = hardwareMap.get(DcMotor.class, "Bl");
        Fr = hardwareMap.get(DcMotor.class, "Fr");
        Br = hardwareMap.get(DcMotor.class, "Br");

        Bintake = hardwareMap.get(DcMotor.class, "Bintake");
        Fintake = hardwareMap.get(DcMotor.class, "Fintake");

        Fl.setDirection(DcMotor.Direction.REVERSE);
        Bl.setDirection(DcMotor.Direction.REVERSE);

        Bintake.setDirection(DcMotor.Direction.REVERSE);
        outtake.setDirection(DcMotorSimple.Direction.REVERSE);

        Br.setDirection(DcMotorSimple.Direction.REVERSE);


        Fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        Bintake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        outtake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p, 0, 0, f));

        // Code here runs on initialization

        //Insert hardware maps, directions and any other set up code here

        waitForStart();

        //Code here run once when start is pressed

        while (opModeIsActive()) {

            outtake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p, 0, 0, f));

            forwards = gamepad1.left_stick_y;
            strafe = gamepad1.left_stick_x;
            rotation = gamepad1.right_stick_x;

            FlPower = (forwards - rotation - strafe);
            FrPower = (forwards + rotation + strafe);
            BlPower = (forwards - rotation + strafe);
            BrPower = (forwards + rotation - strafe);

            telemetry.addData("Bl power", BlPower);
            telemetry.addData("Fl power", FlPower);
            telemetry.addData("Br power", BrPower);
            telemetry.addData("Fr power", FrPower);
            telemetry.update();


            if (gamepad2.x) {
                Bintake.setPower(0);
                Fintake.setPower(0);

            }

            Fl.setPower(FlPower);
            Bl.setPower(BlPower);
            Br.setPower(BrPower);
            Fr.setPower(FrPower);

            if (gamepad2.left_bumper) {
                outtake.setVelocity(0);
            }

            if (gamepad2.b) {
                Bintake.setPower(1);
                Fintake.setPower(1);
            }
            if (gamepad2.a) {
                Bintake.setPower(-1);
                Fintake.setPower(0.8);
            }
            if (gamepad1.a) {
                Bintake.setPower(-1);
                Fintake.setPower(0.8);
            }
                
            if (gamepad2.y) {
                Bintake.setPower(-1);
                Fintake.setPower(-1);
            }
            if (gamepad1.y) {
                Bintake.setPower(-1);
                Fintake.setPower(-1);
            }
            if (gamepad1.dpad_down) {
                Al.setPosition(0);
                Ar.setPosition(1);
            }
            if (gamepad1.dpad_up) {
                Al.setPosition(1);
                Ar.setPosition(0);
            }

            if (gamepad2.dpad_down) {
                outtake.setVelocity(2000);
            }


            //Code here loops after start is pressed, this is where most of your code will go
        }
    }
}