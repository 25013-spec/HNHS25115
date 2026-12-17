
package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.AccelConstraint;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.VelConstraint;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;

import java.util.Arrays;
import java.util.function.Function;

@Autonomous(name = "SoloAuto", group = "Autonomous") //Change the name here to what you want to show on the driver station
public class SoloAuto extends LinearOpMode {
    private AutoActions actions;
    private MecanumDrive drive;
    private Pose2d initialPose;
    private VelConstraint FastSpeed;
    private VelConstraint SlowSpeed;
    private AccelConstraint FastAccel;
    TelemetryPacket packet = new TelemetryPacket();

    @Override
    public void runOpMode() throws InterruptedException {
        initialPose = new Pose2d(-63, 14, Math.toRadians(0)); //Sets the robots starting position

        drive = new MecanumDrive(hardwareMap, initialPose);
        actions = new AutoActions(hardwareMap, drive);

        //Sets roadrunner movement parameters
        FastSpeed = new MinVelConstraint(Arrays.asList(
                new TranslationalVelConstraint(75), //Sets the max linear speed (inches/s)
                new AngularVelConstraint(Math.toRadians(100)) //Sets the turning speed (rad/s)
        ));
        SlowSpeed = new MinVelConstraint(Arrays.asList(
                new TranslationalVelConstraint(50), //Sets the max linear speed (inches/s)
                new AngularVelConstraint(Math.toRadians(100)) //Sets the turning speed (rad/s)
        ));

        FastAccel = new ProfileAccelConstraint(-48, 48); //Sets the max acceleration inches/s^2

        //Create trajectories here
        Function<TrajectoryActionBuilder, Action> movement1 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g

                .splineTo(new Vector2d(-67, 61), Math.toRadians(95), FastSpeed,FastAccel)


                .build());

        Function<TrajectoryActionBuilder, Action> movement2 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g

                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(-56,52), Math.toRadians(0), FastSpeed,FastAccel)
                .setTangent(0)
                .strafeToLinearHeading(new Vector2d(25, 50), Math.toRadians(0), FastSpeed,FastAccel)
                .strafeToLinearHeading(new Vector2d(60, 35), Math.toRadians(205), SlowSpeed)
                .waitSeconds(0.5)



                .build());

        Function<TrajectoryActionBuilder, Action> movement3 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g



                .splineTo(new Vector2d(50, 25), Math.toRadians(0), FastSpeed,FastAccel)
                .strafeTo(new Vector2d(59, 20), SlowSpeed)
                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(40, 20), Math.toRadians(5), SlowSpeed)
                .strafeToLinearHeading(new Vector2d(63, 9), Math.toRadians(180), FastSpeed,FastAccel)


                .build());

        Function<TrajectoryActionBuilder, Action> movement4 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g




                .strafeToLinearHeading(new Vector2d(50, 9), Math.toRadians(180), FastSpeed,FastAccel)
                .strafeToLinearHeading(new Vector2d(45, 55), Math.toRadians(100), FastSpeed,FastAccel)


                .build());



        waitForStart();

        if (isStopRequested()) return;

        Actions.runBlocking( //Put auto sequence here
                //e.g
                new ParallelAction( //Actions in parallel run at the same time e.g movement and sensing
                        new SequentialAction( //Actions in sequence run one after another

                                actions.outtakeFast,
                                new SleepAction(3), // outtake speed up
                                actions.IntakeS,
                                new SleepAction(1.5),
                                actions.Intake,
                                actions.outtakeOn,
                                actions.newMovement(movement1),
                                actions.newMovement(movement2),
                                actions.IntakeS,
                                actions.flowerArmD,
                                new SleepAction(2), // shoot
                                actions.flowerArmD,
                                actions.expell,
                                new SleepAction(0.8),
                                actions.Intake,
                                actions.newMovement(movement3),
                                actions.IntakeS,
                                new SleepAction(0.8),
                                actions.flowerArmU,
                                actions.newMovement(movement4)


                        )
                )
        );
    }
}
