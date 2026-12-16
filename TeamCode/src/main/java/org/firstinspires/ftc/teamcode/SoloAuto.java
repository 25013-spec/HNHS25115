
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
    private AccelConstraint FastAccel;
    TelemetryPacket packet = new TelemetryPacket();

    @Override
    public void runOpMode() throws InterruptedException {
        initialPose = new Pose2d(-61, 14, Math.toRadians(0)); //Sets the robots starting position

        drive = new MecanumDrive(hardwareMap, initialPose);
        actions = new AutoActions(hardwareMap, drive);

        //Sets roadrunner movement parameters
        FastSpeed = new MinVelConstraint(Arrays.asList(
                new TranslationalVelConstraint(20), //Sets the max linear speed (inches/s)
                new AngularVelConstraint(Math.toRadians(180)) //Sets the turning speed (rad/s)
        ));

        FastAccel = new ProfileAccelConstraint(-20, 20); //Sets the max acceleration inches/s^2

        //Create trajectories here
        Function<TrajectoryActionBuilder, Action> movement1 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g

                .waitSeconds(2) // shoot now
                .splineTo(new Vector2d(-63, 55), Math.toRadians(95), FastSpeed,FastAccel)


                .build());

        Function<TrajectoryActionBuilder, Action> movement2 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g

                .strafeToLinearHeading(new Vector2d(-65, 61), Math.toRadians(90), FastSpeed,FastAccel)
                .waitSeconds(1)
                .strafeToLinearHeading(new Vector2d(-56,52), Math.toRadians(180))
                .setTangent(0)
                .strafeToLinearHeading(new Vector2d(15, 50), Math.toRadians(-20))
                .strafeToLinearHeading(new Vector2d(63, 9), Math.toRadians(180))



                .build());

        Function<TrajectoryActionBuilder, Action> movement3 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g



                .splineTo(new Vector2d(50, 25), Math.toRadians(0), FastSpeed,FastAccel)
                .strafeTo(new Vector2d(62, 25), FastSpeed,FastAccel)
                .waitSeconds(1)
                .strafeTo(new Vector2d(40, 22), FastSpeed,FastAccel)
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

                                actions.outtakeOn,
                                new SleepAction(3.5), // outtake speed up
                                actions.IntakeS,
                                new SleepAction(1.5),
                                actions.Intake,
                                actions.newMovement(movement1),
                                actions.newMovement(movement2),
                                actions.IntakeS,
                                actions.flowerArmD,
                                new SleepAction(2), // shoot
                                actions.flowerArmD,
                                actions.Intake,
                                actions.newMovement(movement3),
                                new SleepAction(2),
                                actions.newMovement(movement4)


                        )
                )
        );
    }
}
