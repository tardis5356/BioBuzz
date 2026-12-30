package org.firstinspires.ftc.teamcode.BioBuzzBot.TeleOp;

import static org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.AutoTrajectories.savedPose;
import static org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.GlobalVariables.inAuto;


import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.BioBuzzBot.Commands.IntakeToggleCommand;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Commands.LaunchSequenceCommand;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.GlobalVariables;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Intake;

import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Wedge;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Gate;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.pedroPathing.Constants;

@TeleOp(name = "BioBuzz Teleop")
public class BioBuzzTeleOp extends CommandOpMode {
    GlobalVariables.AColor aColor;
    Intake intake;
    Turret turret;
    Shooter shooter;
    Gate gate;
    Wedge wedge;

    GamepadEx driver1, driver2;
    Follower follower;
    DcMotorEx mFL, mFR, mBL, mBR;

    double CURRENT_SPEED_MULTIPLIER;
    double FAST_SPEED_MULTIPLIER = 1;
    double SLOW_SPEED_MULTIPLIER = .5;

    @Override
    public void initialize() {
        inAuto = false;
        CommandScheduler.getInstance().reset();

        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        gate = new Gate(hardwareMap);
        turret = new Turret(hardwareMap);
        wedge = new Wedge(hardwareMap);

        mFL = hardwareMap.get(DcMotorEx.class, "mFL");
        mFR = hardwareMap.get(DcMotorEx.class, "mFR");
        mBL = hardwareMap.get(DcMotorEx.class, "mBL");
        mBR = hardwareMap.get(DcMotorEx.class, "mBR");
        CURRENT_SPEED_MULTIPLIER = FAST_SPEED_MULTIPLIER;

        mFL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mBL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mBR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mFR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

//        mBL.setDirection(DcMotorSimple.Direction.REVERSE);
//        mFL.setDirection(DcMotorSimple.Direction.REVERSE);

        driver1 = new GamepadEx(gamepad1);
        driver2 = new GamepadEx(gamepad2);

        follower = Constants.create(hardwareMap);
        if (savedPose != null) {
            follower.setPose(savedPose);
            follower.update();
        } else {
            follower.setPose(new Pose(70.75, 70.75, Math.toRadians(270)));
            follower.update();
        }
        //INTAKE
        Trigger manualIntakeMode = new Trigger(() -> Intake.intakeMode == Intake.IntakeMode.MANUAL);

        new Trigger(() -> driver1.getButton(GamepadKeys.Button.TRIANGLE))
                .and(manualIntakeMode)
                .whenActive(new IntakeToggleCommand(intake, Intake.Intake_State.IN));

        new Trigger(() -> driver1.getButton(GamepadKeys.Button.CROSS))
                .and(manualIntakeMode)
                .whenActive(new IntakeToggleCommand(intake, Intake.Intake_State.OUT));

        //SHOOTER
        new Trigger(() -> (driver2.getButton(GamepadKeys.Button.SQUARE) || driver1.getButton(GamepadKeys.Button.CIRCLE)))
                .whenActive(new LaunchSequenceCommand(intake, gate));

        new Trigger(() -> driver2.getRightY() > .1)
                .whileActiveOnce(new InstantCommand(() -> shooter.speedOffset -= 25));

        new Trigger(() -> driver2.getRightY() < -.1)
                .whileActiveOnce(new InstantCommand(() -> shooter.speedOffset += 25));

        new Trigger(() -> driver2.getButton(GamepadKeys.Button.DPAD_UP))
                .whenInactive(() -> shooter.hoodOffset += .02);

        new Trigger(() -> driver2.getButton(GamepadKeys.Button.DPAD_DOWN))
                .whenInactive(() -> shooter.hoodOffset -= .02);
//
//        //Camera
//
//        //Ramp
        new Trigger(() -> driver1.getButton(GamepadKeys.Button.SQUARE))
                .whenActive(new InstantCommand(wedge::deploy))
                .whenInactive(new InstantCommand(wedge::retract));

        //Turret
        new Trigger(() -> driver2.getButton(GamepadKeys.Button.BACK))
                .toggleWhenActive(
                        new InstantCommand(turret::disableTurretTracking),
                        new InstantCommand(turret::enableTurretTracking)
                );

        new Trigger(() -> driver2.getButton(GamepadKeys.Button.RIGHT_BUMPER))
                .whenInactive(() -> Turret.manualOffsetDegrees -= 2);

        new Trigger(() -> driver2.getButton(GamepadKeys.Button.LEFT_BUMPER))
                .whenInactive(() -> Turret.manualOffsetDegrees += 2);
        //Drive
        new Trigger(() -> driver1.getButton(GamepadKeys.Button.RIGHT_STICK_BUTTON))
                .toggleWhenActive(
                        () -> CURRENT_SPEED_MULTIPLIER = SLOW_SPEED_MULTIPLIER,
                        () -> CURRENT_SPEED_MULTIPLIER = FAST_SPEED_MULTIPLIER
                );
        //Misc.
        new Trigger(() -> gamepad2.ps)
                .toggleWhenActive(
                        new InstantCommand(() -> aColor = GlobalVariables.AColor.RED),
                        new InstantCommand(() -> aColor = GlobalVariables.AColor.BLUE)
                );

        telemetry.clearAll();
        telemetry.addLine("Ready To Go");
        telemetry.update();

    }

    public void run() {
        super.run();
        driveRun(gamepad1, CURRENT_SPEED_MULTIPLIER, mFL, mFR, mBL, mBR);
        follower.update();
        turret.updateTurretTracking(follower, telemetry, false);

        savedPose = null;
        telemetry.update();
    }


    public static void driveRun(Gamepad gamepad1, double CURRENT_SPEED_MULTIPLIER, DcMotorEx mFL, DcMotorEx mFR, DcMotorEx mBL, DcMotorEx mBR) {
        double Rotation = -cubicScaling(gamepad1.left_trigger - gamepad1.right_trigger) * 0.75 * CURRENT_SPEED_MULTIPLIER;
        double FB = -cubicScaling(gamepad1.left_stick_y) * CURRENT_SPEED_MULTIPLIER;
        double LR = cubicScaling(gamepad1.left_stick_x) * 1.2 * CURRENT_SPEED_MULTIPLIER;

        double mFLPower = FB + LR + Rotation;
        double mFRPower = FB - LR - Rotation;
        double mBLPower = FB - LR + Rotation;
        double mBRPower = FB + LR - Rotation;

        mFL.setPower(mFLPower);
        mFR.setPower(mFRPower);
        mBL.setPower(mBLPower);
        mBR.setPower(mBRPower);

    }

    private static double cubicScaling(float joystickValue) {
        //store 5% of the joystick value + 95% of the joystick value to the 3rd power
        double v = 0.05 * joystickValue + 0.95 * Math.pow(joystickValue, 3);
        if (joystickValue > 0.02)
            //if the joystick is positive, return positive .1 + the stored value
            return 0.1 + v;
        else if (joystickValue < -0.02)
            //if the joystick is negative, return -.1 plus the stored value
            return -0.1 + v;
            // there's a range where this won't do either, which is a good counter against stick drift (because you can never escape stick drift)
        else
            return 0;
    }

    private double driftLock(float stickValue) {
        if (stickValue > 0.02 || stickValue < -.02) {
            return stickValue;
        } else {
            return 0;
        }
    }
}
