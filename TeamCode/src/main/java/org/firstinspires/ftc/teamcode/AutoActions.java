package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.canvas.Canvas;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.VelConstraint;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.MecanumDrive;


import java.util.ArrayList;
import java.util.function.Function;


public class AutoActions{

    private MecanumDrive drive;


    public AutoActions(HardwareMap hardwareMap, MecanumDrive mecanumDrive) {
        drive = mecanumDrive;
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
    public Action exampleAction = packet ->{
        return false;


    };


}