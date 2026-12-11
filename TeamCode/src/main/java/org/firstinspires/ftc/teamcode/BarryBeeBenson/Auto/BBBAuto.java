package org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto;

import static org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto.BBBAutoTrajectories.gaAudienceShootPose;
import static org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto.BBBAutoTrajectories.gardenStart;
import static org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto.BBBAutoTrajectories.loadingZoneStart;
import static org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBGlobalVariables.inBBBAuto;

import static org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto.BBBAutoTrajectories.startPose;

import android.util.Log;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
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
    private Pose getSelectedStartPose() {
        switch(startChoice) {
            case GARDEN_SHORT:
                return /*startPose =*/ gardenStart;
            case LOADING_ZONE_PARK:
                return /*startPose =*/ loadingZoneStart;
            case GARDEN_LONG:
                return /*startPose =*/ gardenStart;
            case LZ_SECOND_SCORING:
                return /*startPose =*/ gaAudienceShootPose;
            default: return gardenStart;
        }}


    public enum StartChoice {
        GARDEN_LONG,
        GARDEN_SHORT,
        LOADING_ZONE_PARK,
        LZ_SECOND_SCORING;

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

    public enum ParkingChoice {
        AUDIENCE,
        SCORING,
        AUDIENCE_CORNER
    }

    StartChoice startChoice;
    ParkingChoice parkingChoice;


    @Override
    public void init() {
        inBBBAuto = true;
        CommandScheduler.getInstance().reset();
        follower = Constants.create(hardwareMap);
        startChoice = StartChoice.GARDEN_LONG;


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
        if (gamepad2.dpad_right) startChoice = StartChoice.LZ_SECOND_SCORING;
        if (gamepad2.dpad_down)  startChoice = StartChoice.LOADING_ZONE_PARK;
        if (gamepad2.dpad_left)  startChoice = StartChoice.GARDEN_SHORT;

        // 3. Transit Selection
        if (gamepad1.dpad_up)    parkingChoice = ParkingChoice.AUDIENCE;
        if (gamepad1.dpad_right) parkingChoice = ParkingChoice.SCORING;
        if (gamepad1.dpad_down)  parkingChoice = ParkingChoice.AUDIENCE_CORNER;
    }



    private void printEASITelemetry() {
        telemetry.addData("AllianceColor", aColor);
        telemetry.addData("parkingChoice", parkingChoice);
        telemetry.addData("StartChoice", startChoice);
        if (driver.getDeviceStatus() != GoBildaPinpointDriver.DeviceStatus.READY) {
            telemetry.addData("PinpointState", String.valueOf(driver.getDeviceStatus()));
            Log.w("PinpointState", String.valueOf(driver.getDeviceStatus()));
        }
        telemetry.update();
    }


    @Override
    public void start() {

        bbbshooter.on();
        BBBAutoTrajectories.generateTrajectories(
                follower,
                startChoice,
                parkingChoice
        );
        // Get selected starting position
        startPose = getSelectedStartPose();

        // Set robot's initial localization
        follower.setPose(startPose);

        // Generate trajectories based on selections


        follower.update();

        SequentialCommandGroup auto = BBBAutoGenerator.buildAuto(
                follower,
                bbbintake,
                bbbshooter,
                bbbtransfer,
                bbbwedge,
                startChoice,
                parkingChoice
        );

        CommandScheduler.getInstance().schedule(auto);
    }
////
//    @Override
//    public void start() {
//        bbbshooter.on();
//        BBBAutoTrajectories.generateTrajectories(follower,startChoice, parkingChoice);
//        startPose = BBBAutoTrajectories.gardenStart;
//        follower.setPose(startPose);
//        follower.update();
//        SequentialCommandGroup auto = BBBAutoGenerator.buildAuto(
//                follower,
//                bbbintake,
//                bbbshooter,
//                bbbtransfer,
//                bbbwedge,
//                startChoice,
//                parkingChoice
//        );
//        CommandScheduler.getInstance().schedule(
//                auto
//        );
//    }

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
            telemetry.addData("PinpointState", String.valueOf(driver.getDeviceStatus()));
            Log.w("PinpointState", String.valueOf(driver.getDeviceStatus()));
        }
        telemetry.update();
    }

}

