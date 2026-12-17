
package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.AccelConstraint;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import java.util.Arrays;
import java.util.function.Function;

@Autonomous(name = "SoloAutoNoFaith", group = "Autonomous") //Change the name here to what you want to show on the driver station
public class SoloAutoNoFaith extends LinearOpMode {
    private AutoActions actions;
    private MecanumDrive drive;
    private Pose2d initialPose;
    private VelConstraint speedExample;
    private AccelConstraint accelExample;
    private VelConstraint slowSpeed;
    TelemetryPacket packet = new TelemetryPacket();

    @Override
    public void runOpMode() throws InterruptedException {
        initialPose = new Pose2d(-61, 9, Math.toRadians(0)); //Sets the robots starting position

        drive = new MecanumDrive(hardwareMap, initialPose);
        actions = new AutoActions(hardwareMap, drive);

        //Sets roadrunner movement parameters
        speedExample = new MinVelConstraint(Arrays.asList(
                new TranslationalVelConstraint(65), //Sets the max linear speed (inches/s)
                new AngularVelConstraint(Math.toRadians(180)) //Sets the turning speed (rad/s)
        ));

        slowSpeed = new MinVelConstraint(Arrays.asList(
                new TranslationalVelConstraint(65), //Sets the max linear speed (inches/s)
                new AngularVelConstraint(Math.toRadians(180)) //Sets the turning speed (rad/s)
        ));


        accelExample = new ProfileAccelConstraint(-40, 40); //Sets the max acceleration inches/s^2

        //Create trajectories here
        Function<TrajectoryActionBuilder, Action> movement1 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g


                .strafeToLinearHeading(new Vector2d(-50,9), Math.toRadians(95))


                .build());
        Function<TrajectoryActionBuilder, Action> movement2 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g

                .strafeToLinearHeading(new Vector2d(-69, 66), Math.toRadians(100))
                .strafeToLinearHeading(new Vector2d(-67, 40), Math.toRadians(0))
                .strafeTo(new Vector2d(-69, 9))

                .build());
        Function<TrajectoryActionBuilder, Action> movement3 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g

                .waitSeconds(0.5)
                .strafeToLinearHeading(new Vector2d(40,5), Math.toRadians(0))
                .strafeTo(new Vector2d(59, 20), slowSpeed)
                .strafeToLinearHeading(new Vector2d(40, 20), Math.toRadians(5), slowSpeed)
                .strafeToLinearHeading(new Vector2d(63, 9), Math.toRadians(180))

                .build());
        Function<TrajectoryActionBuilder, Action> movement4 = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g

                .strafeToLinearHeading(new Vector2d(50, 9), Math.toRadians(180))
                .strafeToLinearHeading(new Vector2d(45, 55), Math.toRadians(100))

                .build());

        Function<TrajectoryActionBuilder, Action> delay = (builder -> builder
//                Put trajectory code from MeepMeep here
//                e.g


                .waitSeconds(3.5)

                .build());

        waitForStart();

        if (isStopRequested()) return;

        Actions.runBlocking( //Put auto sequence here
                //e.g
                new ParallelAction( //Actions in parallel run at the same time e.g movement and sensing
                        new SequentialAction( //Actions in sequence run one after another

                                actions.outtakeOn,
                                actions.newMovement(delay),
                                actions.IntakeS,
                                new SleepAction(1),
                                actions.Intake,
                                actions.newMovement(movement1),
                                actions.Intake,
                                actions.newMovement(movement2),
                                actions.IntakeS,
                                actions.flowerArmD,
                                new SleepAction(0.7),
                                actions.Intake,
                                actions.newMovement(movement3),
                                actions.IntakeS,
                                actions.flowerArmU,
                                actions.newMovement(movement4)



                        )
                )
        );
    }
}
