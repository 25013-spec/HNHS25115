package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.acmerobotics.dashboard.canvas.Canvas;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.VelConstraint;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.MecanumDrive;


import java.util.ArrayList;
import java.util.function.Function;


public class AutoActions{

    private MecanumDrive drive;
    private DcMotorEx outtake2;
    private DcMotor Bintake;
    private DcMotor Fintake;

    private Servo Al;
    private Servo Ar;
    private DcMotor Bl;
    private DcMotor Br;
    private DcMotor Fl;
    private DcMotor Fr;

    public double p= 215;

    public double f= 18.28;


    public AutoActions(HardwareMap hardwareMap, MecanumDrive mecanumDrive) {
        drive = mecanumDrive;


        outtake2 = hardwareMap.get(DcMotorEx.class, "outtake2");

        Al = hardwareMap.get(Servo.class, "Al");

        Ar = hardwareMap.get(Servo.class, "Ar");


        Bintake = hardwareMap.get(DcMotor.class, "Bintake");
        Fintake = hardwareMap.get(DcMotor.class, "Fintake");


        Bintake.setDirection(DcMotor.Direction.REVERSE);

        outtake2.setDirection(DcMotorSimple.Direction.REVERSE);

        outtake2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p,0,0,f));
    }

    public Action newMovement(Function<TrajectoryActionBuilder, Action> path){
        return new Action() {

            Action trajec = null;

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if(trajec == null){
                    trajec = path.apply(drive.actionBuilder(drive.localizer.getPose()));
                }
                //packet.fieldOverlay().clear();
                packet.fieldOverlay().drawImage("/images/biobuzz.png", 0, 0, 144, 144);
                return trajec.run(packet);
            }

            @Override
            public void preview(Canvas canvas) {
                trajec = path.apply(drive.actionBuilder(drive.localizer.getPose()));
                trajec.preview(canvas);
                trajec = null;
            }
        };
    }
    public Action exampleAction= packet ->{
        return false;

    };
    public Action flowerArmD = packet ->{

        Al.setPosition(0);
        Ar.setPosition(1);
        return false;

    };
    public Action flowerArmU = packet ->{

        Al.setPosition(1);
        Ar.setPosition(0);
        return false;

    };
    public Action Intake = packet ->{

        Bintake.setPower(-1);
        Fintake.setPower(0.8);
        return false;
    };
    public Action IntakeS = packet ->{
        Bintake.setPower(1);
        Fintake.setPower(1);
        return false;
    };
    public Action outtakeOn = packet ->{
        outtake2.setVelocity(2000);

        return false;
    };
    public Action outtakeOff = packet ->{
        outtake2.setVelocity(0);
        return false;
    };
    public Action outtakeFast = packet ->{
        outtake2.setVelocity(2000);
        return false;
    };
    public Action expell = packet ->{
        Bintake.setPower(-1);
        Fintake.setPower(-1);
        return false;
    };

}