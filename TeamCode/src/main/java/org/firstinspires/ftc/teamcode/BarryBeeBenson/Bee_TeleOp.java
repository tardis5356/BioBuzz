package org.firstinspires.ftc.teamcode.BarryBeeBenson;


import static org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBShooter.targetFlyWheelSpeeds;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;


import org.firstinspires.ftc.teamcode.BarryBeeBenson.pedroPathing.procedures.Tests;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.localization.Pose;
//import com.pedropathing.localization.Localizer;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBTransfer;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBIntake;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBShooter;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBWedge;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.Commands.TransferSequenceCommand;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.Commands.IntakeToggleCommand;


@TeleOp(name = "Bee_TeleOp")

public class Bee_TeleOp extends LinearOpMode {

    //Set up hardware components and variables

    DcMotor mFL, mFR, mBL;
    DcMotorEx mBR;
    CRServo sIL, sIR, sI;
    Servo sW;
    DcMotorSimple mF, mI;
    BBBIntake bbbintake;
    BBBShooter bbbshooter;
    BBBTransfer bbbtransfer;
    BBBWedge bbbwedge;
    GamepadEx driver1, driver2;

    BBBIntake.Intake_State intake_State;
    double currentVelocity;
    double CURRENT_SPEED_MULTIPLIER;
    double SLOW_SPEED_MULTIPLIER = 0.5;
    double FAST_SPEED_MULTIPLIER = 1;



    double mFLPower, mFRPower, mBLPower, mBRPower, FB, LR, Rotation;

    @Override
    public void runOpMode() {
        CommandScheduler.getInstance().reset();
        //Initialize and hardware map
        bbbintake = new BBBIntake(hardwareMap);
        bbbshooter = new BBBShooter(hardwareMap);
        bbbtransfer = new BBBTransfer(hardwareMap);
        bbbwedge = new BBBWedge(hardwareMap);

        mFL = hardwareMap.get(DcMotor.class, "mFL");
        mFR = hardwareMap.get(DcMotor.class, "mFR");
        mBL = hardwareMap.get(DcMotor.class, "mBL");
        mBR = hardwareMap.get(DcMotorEx.class, "mBR");
        mI = hardwareMap.get(DcMotorSimple.class, "mI");
        mF = hardwareMap.get(DcMotorSimple.class, "mF");
        sIL = hardwareMap.get(CRServo.class, "sIL");
        sIR = hardwareMap.get(CRServo.class, "sIR");
        sI = hardwareMap.get(CRServo.class, "sI");
        sW = hardwareMap.get(Servo.class, "sW");
        driver1 = new GamepadEx(gamepad1);
        driver2 = new GamepadEx(gamepad2);



        CURRENT_SPEED_MULTIPLIER = FAST_SPEED_MULTIPLIER;

bbbshooter.bangBangActive = true;
        mBL.setDirection(DcMotorSimple.Direction.REVERSE);
        mFL.setDirection(DcMotorSimple.Direction.REVERSE);
        mF.setDirection(DcMotorSimple.Direction.REVERSE);
//SHOOTER
//        new Trigger(() -> driver2.getButton(GamepadKeys.Button.DPAD_UP))
//                .toggleWhenActive(new InstantCommand(() -> bbbshooter.on()),new InstantCommand(() -> bbbshooter.stop()));
//
//        new Trigger(() -> driver2.getRightY() > .1)
//                .whileActiveOnce(new InstantCommand(() -> flyWheelSpeed -= 25));
//
//        new Trigger(() -> driver2.getRightY() < -.1)
//                .whileActiveOnce(new InstantCommand(() -> flyWheelSpeed += 25));
//
        new Trigger(() -> driver2.getButton(GamepadKeys.Button.DPAD_DOWN))
                .whenActive(
//                        new ParallelCommandGroup(
                        new InstantCommand(() -> bbbshooter.setShortTarget())//,
                        //new InstantCommand(bbbintake::in))
                );

        new Trigger (() -> driver2.getButton(GamepadKeys.Button.DPAD_UP))
                .whenActive(
//                        new ParallelCommandGroup(
                                new InstantCommand(() -> bbbshooter.setLongTarget())//,
                             //   new InstantCommand(bbbintake::in))
                );

        new Trigger(() -> driver2.getRightY() > .1)
                .whileActiveOnce(new InstantCommand(() -> targetFlyWheelSpeeds -= 25));

        new Trigger(() -> driver2.getRightY() < -.1)
                .whileActiveOnce(new InstantCommand(() -> targetFlyWheelSpeeds += 25));

        //TRANSFER
//        new Trigger(() -> driver2.getButton(GamepadKeys.Button.B))
//                .whenActive(new InstantCommand(() -> bbbtransfer.on()));
//        new Trigger(() -> driver2.getButton(GamepadKeys.Button.A))
//                .whenActive(new InstantCommand(() -> bbbtransfer.on()))
//                .whenInactive(new InstantCommand(() -> bbbtransfer.stop()));
//        new Trigger(() -> driver2.getButton(GamepadKeys.Button.Y))
//                .whenActive(new InstantCommand(() -> bbbtransfer.reverse()));
//            new Trigger(() -> driver2.getButton(GamepadKeys.Button.DPAD_UP))
//                    .whenActive(new TransferSequenceCommand(bbbtransfer));


        //INTAKE
        new Trigger(() -> driver1.getButton(GamepadKeys.Button.TRIANGLE))
                .whenActive(new IntakeToggleCommand(bbbintake, BBBIntake.Intake_State.IN));

        new Trigger(() -> driver1.getButton(GamepadKeys.Button.CROSS))
                .whenActive(new IntakeToggleCommand(bbbintake, BBBIntake.Intake_State.OUT));

        //WEDGE
        new Trigger(() -> driver1.getButton(GamepadKeys.Button.RIGHT_BUMPER))
                .whenActive(new InstantCommand(bbbwedge :: block));



        waitForStart();

        while (opModeIsActive()) {

            CommandScheduler.getInstance().run();

            //Actual Logic Stuff

            FB = -gamepad1.left_stick_y * CURRENT_SPEED_MULTIPLIER;
            LR = gamepad1.left_stick_x * CURRENT_SPEED_MULTIPLIER;
            Rotation = gamepad1.right_stick_x * CURRENT_SPEED_MULTIPLIER;

            mFLPower = (FB + LR + Rotation);
            mFRPower = (FB - LR - Rotation);
            mBLPower = (FB - LR + Rotation);
            mBRPower = (FB + LR - Rotation);

            mFL.setPower(mFLPower);
            mFR.setPower(mFRPower);
            mBL.setPower(mBLPower);
            mBR.setPower(mBRPower);

//            if (gamepad1.x) {
//                mF.setPower(flyWheelSpeed);
//            } else {
//                mF.setPower(0);
//            }
            currentVelocity = mBR.getVelocity();

            if (gamepad1.left_bumper){
                bbbwedge.down();
            } else {
                bbbwedge.up();
            }


            if (gamepad2.y){
                bbbtransfer.reverse();
            } else if (gamepad2.a){
                bbbtransfer.on();
            }else {
                bbbtransfer.stop();
            }

            if (gamepad1.right_trigger > 0.5){
                CURRENT_SPEED_MULTIPLIER = SLOW_SPEED_MULTIPLIER;
            } else {
                CURRENT_SPEED_MULTIPLIER = FAST_SPEED_MULTIPLIER;
            }



            telemetry.addData("mFL get current position", "%7d", mFL.getCurrentPosition());
            telemetry.addData("Target FlyWheelSpeed", targetFlyWheelSpeeds);
            telemetry.addData("Flywheel Speed", mBR.getVelocity());
            telemetry.addData("Windmill Servo pose",sI.getPower());
            telemetry.addData("Intake Motor Power", mI.getPower());
            telemetry.addData("Intake State", intake_State);
            telemetry.addData("transfer current position", bbbtransfer.getCurrentPosition());
            telemetry.addData("flywheelon", bbbshooter.bangBangActive);
            telemetry.addData("wedge position", sW.getPosition());
            telemetry.addData("transfer condition", bbbtransfer.autoWindmill);
            telemetry.addData("transfer condition", bbbtransfer.windmillOn);
            telemetry.addData("transfer condition", bbbtransfer.windmillReverse);



            telemetry.update();
        }
    }

}
