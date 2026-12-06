package org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto;

import static org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBGlobalVariables.inBBBAuto;

import static org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto.BBBAutoTrajectories.startPose;

import android.util.Log;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBGlobalVariables;


import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBWedge;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBIntake;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBShooter;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBTransfer;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.pedroPathing.Constants;
@Autonomous(name = "BBB Auto"
        // , preselectTeleOp = "BioBuzz Teleop"
)
public class BBBAuto extends OpMode {


    private Follower follower;
    private BBBIntake bbbintake;
    private BBBShooter bbbshooter;
    private BBBTransfer bbbtransfer;
    private  BBBWedge bbbwedge;

    private GoBildaPinpointDriver driver;
//    private Wedge wedge;

    private BBBGlobalVariables.AColor aColor;

    public enum StartChoice {
        GARDEN_LONG,
        GARDEN_SHORT,
        LOADING_ZONE_PARK,
        ALLIANCE_FLOWER;

//        private static final StartChoice[] VALUES = values();
//        private final int start;
//
//        StartChoice(int start) {
//            this.start = start;
//        }
//
//        public int getChoice() {
//            return start;
//        }
//
//        public static StartChoice fromStartChoice(int start) {
//            if (start >= 0 && start < VALUES.length) {
//                return VALUES[start];
//            }
//            return GARDEN; // Default fallback
//        }
    }

    public enum IntakeChoice {
        GARDEN_INTAKE,
        FLOWER_SCORING,
        FLOWER_AUDIENCE
    }

    StartChoice startChoice;
    IntakeChoice intakeChoice;


    @Override
    public void init() {
        inBBBAuto = true;
        CommandScheduler.getInstance().reset();
        follower = Constants.create(hardwareMap);


        bbbintake = new BBBIntake(hardwareMap);
        bbbshooter = new BBBShooter(hardwareMap);
        bbbtransfer = new BBBTransfer(hardwareMap);
        driver = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
        bbbwedge = new BBBWedge(hardwareMap);

    }

    @Override
    public void init_loop() {

        handleInput();
        printEASITelemetry();
        bbbshooter.stop();
        CommandScheduler.getInstance().run();
bbbtransfer.periodic();
    }

    private void handleInput() {
        // 1. Color Selection
        if (gamepad2.a) aColor = BBBGlobalVariables.AColor.BLUE;
        if (gamepad2.b) aColor = BBBGlobalVariables.AColor.RED;

        // 2. Position Selection
        if (gamepad2.dpad_up)    startChoice = StartChoice.GARDEN_LONG;
        if (gamepad2.dpad_right) startChoice = StartChoice.ALLIANCE_FLOWER;
        if (gamepad2.dpad_down)  startChoice = StartChoice.LOADING_ZONE_PARK;
        if (gamepad2.dpad_left)  startChoice = StartChoice.GARDEN_SHORT;

        // 3. Transit Selection
        if (gamepad1.dpad_up)    intakeChoice = IntakeChoice.GARDEN_INTAKE;
        if (gamepad1.dpad_right) intakeChoice = IntakeChoice.FLOWER_SCORING;
        if (gamepad1.dpad_down)  intakeChoice = IntakeChoice.FLOWER_AUDIENCE;
    }



    private void printEASITelemetry() {
        telemetry.addData("AllianceColor", aColor);
        telemetry.addData("TransitChoice", intakeChoice);
        telemetry.addData("StartChoice", startChoice);
        telemetry.update();
    }

    @Override
    public void start() {
        bbbshooter.on();
        BBBAutoTrajectories.generateTrajectories(follower,startChoice, intakeChoice);
        startPose = BBBAutoTrajectories.gardenStart;
        follower.setPose(startPose);
        follower.update();
        SequentialCommandGroup auto = BBBAutoGenerator.buildAuto(
                follower,
                bbbintake,
                bbbshooter,
                bbbtransfer,
                bbbwedge,
                startChoice,
                intakeChoice
        );
        CommandScheduler.getInstance().schedule(
                auto
        );
    }

    @Override
    public void loop() {
        CommandScheduler.getInstance().run();
        follower.update();
        //turret.updateTurretTracking(follower, telemetry);

        BBBAutoTrajectories.savedPose = follower.pose();

        telemetry.addData("X pose", follower.pose().y());
        telemetry.addData("y pose", follower.pose().x());
        telemetry.addData("heading", follower.pose().heading());
        if (driver.getDeviceStatus() != GoBildaPinpointDriver.DeviceStatus.READY) {
            Log.w("PinpointState", String.valueOf(driver.getDeviceStatus()));
        }
        telemetry.update();
    }

}

