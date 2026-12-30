package org.firstinspires.ftc.teamcode.BioBuzzBot.TeleOp;

import static org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.AutoTrajectories.savedPose;
import static org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.GlobalVariables.inAuto;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Commands.IntakeToggleCommand;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Commands.LaunchSequenceCommand;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.BotPositions;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.GlobalVariables;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Wedge;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Gate;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Turret;


@TeleOp(name = "IndexTeleOp", group = "Test")
public class IndexTeleOp extends CommandOpMode {
    GlobalVariables.AColor aColor = GlobalVariables.AColor.BLUE;
    Intake intake;
    Turret turret;
    Shooter shooter;
    Gate gate;
    Wedge wedge;
    DcMotorEx mFL, mFR, mBL, mBR;

    GamepadEx driver1, driver2;
    Follower follower;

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

        CURRENT_SPEED_MULTIPLIER = FAST_SPEED_MULTIPLIER;
        shooter.spinning = false;
        shooter.bangBangActive = false;

        driver1 = new GamepadEx(gamepad1);
        driver2 = new GamepadEx(gamepad2);

        mFL = hardwareMap.get(DcMotorEx.class, "mFL");
        mFR = hardwareMap.get(DcMotorEx.class, "mFR");
        mBL = hardwareMap.get(DcMotorEx.class, "mBL");
        mBR = hardwareMap.get(DcMotorEx.class, "mBR");

        follower = Constants.create(hardwareMap);

        turret.disableTurretTracking();
        follower.setPose(new Pose(70.75, 70.75, Math.toRadians(270)));
        Turret.setTargetPosition(0.5);
        follower.update();

        //INTAKE
        Trigger manualIntakeMode = new Trigger(() -> Intake.intakeMode == Intake.IntakeMode.MANUAL);

        new Trigger(() -> driver1.getButton(GamepadKeys.Button.TRIANGLE))
                .and(manualIntakeMode)
                .whenActive(new IntakeToggleCommand(intake, Intake.Intake_State.IN));

        new Trigger(() -> driver1.getButton(GamepadKeys.Button.CROSS))
                .and(manualIntakeMode)
                .whenActive(new IntakeToggleCommand(intake, Intake.Intake_State.OUT));

        //GATE

        new Trigger(() -> (driver2.getButton(GamepadKeys.Button.SQUARE)))
                .toggleWhenActive(
                        new InstantCommand(gate::open), new InstantCommand(gate::close)
                );
        //   SHOOTER
        new Trigger(() -> (driver2.getButton(GamepadKeys.Button.CIRCLE)))
                .toggleWhenActive(new InstantCommand(() -> shooter.spinning = true), new InstantCommand(() -> shooter.spinning = false));
        //Turret
        new Trigger(() -> driver2.getButton(GamepadKeys.Button.BACK))
                .toggleWhenActive(
                        new InstantCommand(turret::enableTurretTracking),
                        new InstantCommand(turret::disableTurretTracking)
                );

        new Trigger(() -> driver1.getButton(GamepadKeys.Button.RIGHT_BUMPER) || driver2.getButton(GamepadKeys.Button.CROSS))
                .whenActive(new LaunchSequenceCommand(intake, gate));

        new Trigger(() -> turret.TurretTrackingDisabled && driver1.getButton(GamepadKeys.Button.SQUARE))
                .toggleWhenActive(
                        new InstantCommand(() -> Turret.setTargetPosition(BotPositions.TURRET_TEST_POSITION)),
                        new InstantCommand(() -> Turret.setTargetPosition(.5))
                );

        new Trigger(() -> driver2.getRightY() > .1)
                .whileActiveOnce(new InstantCommand(() -> shooter.speedOffset -= 25));

        new Trigger(() -> driver2.getRightY() < -.1)
                .whileActiveOnce(new InstantCommand(() -> shooter.speedOffset += 25));

        new Trigger(() -> driver2.getButton(GamepadKeys.Button.DPAD_UP))
                .whenInactive(() -> shooter.hoodOffset += .01);

        new Trigger(() -> driver2.getButton(GamepadKeys.Button.DPAD_DOWN))
                .whenInactive(() -> shooter.hoodOffset -= .01);

        new Trigger(() -> driver2.getButton(GamepadKeys.Button.RIGHT_BUMPER))
                .whenActive(() -> Turret.manualOffsetDegrees += 2);

        new Trigger(() -> driver2.getButton(GamepadKeys.Button.LEFT_BUMPER))
                .whenActive(() -> Turret.manualOffsetDegrees -= 2);
        //Drive
        new Trigger(() -> driver1.getButton(GamepadKeys.Button.LEFT_STICK_BUTTON))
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


        new Trigger(() -> driver1.getButton(GamepadKeys.Button.DPAD_DOWN))
                .whenActive(new InstantCommand(wedge::deploy))
                .whenInactive(new InstantCommand(wedge::retract));


        telemetry.clearAll();
        telemetry.addLine("Ready To Go");
        telemetry.update();

    }

    @Override
    public void run() {
        super.run();

        BioBuzzTeleOp.driveRun(gamepad1, CURRENT_SPEED_MULTIPLIER, mFL, mFR, mBL, mBR);
        follower.update();
        turret.updateTurretTracking(follower, telemetry, true);
// Inside run() in IndexTeleOp.java:
        telemetry.addData("Raw BotPositions.TURRET_TEST_POSITION", BotPositions.TURRET_TEST_POSITION);
        telemetry.addData("TurretTargetPosition", Turret.getTargetPosition());
        telemetry.addData("TurretServo1Position", Turret.sT1.getPosition());
        telemetry.addData("TurretServo2Position", Turret.sT2.getPosition());
        telemetry.addData("TurretTheta", Turret.getCurrentPosition());

        telemetry.addData("WedgePosition", wedge.sW.getPosition());

        telemetry.addData("GatePosition", gate.sG.getPosition());

        telemetry.addData("HoodPosition", shooter.sH.getPosition());

        telemetry.addData("FlywheelTargetSpeed", shooter.getTargetFlyWheelSpeed());
        telemetry.addData("FlywheelSpeed", shooter.getFlyWheelSpeed());

        int i = 0;
        for (DigitalChannel bb : intake.intakeBeamBreaks) {
            telemetry.addData("IntakeBeamBreak " + i++, bb.getState());
        }

        telemetry.addData("ShooterBeamBreak", intake.bbS.getState());

        telemetry.addData("mFLPower", mFL.getPower());
        telemetry.addData("mFRPower", mFR.getPower());
        telemetry.addData("mBLPower", mBL.getPower());
        telemetry.addData("mBRPower", mBR.getPower());

        savedPose = null;

        telemetry.update();
    }

}
