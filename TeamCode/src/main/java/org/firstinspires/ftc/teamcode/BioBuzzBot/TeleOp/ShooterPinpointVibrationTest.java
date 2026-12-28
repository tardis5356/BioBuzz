package org.firstinspires.ftc.teamcode.BioBuzzBot.TeleOp;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Shooter;

@TeleOp(name="ShooterPinpointVibrationTest", group="Test")

public class ShooterPinpointVibrationTest extends CommandOpMode {
    Shooter shooter;
    Follower follower;
    Intake intake;
    GamepadEx driver1, driver2;
    ElapsedTime timer;
    Double initialHeading, finalHeading, headingDifference;
    double testingDuration = 120;
    //Units are seconds
    //make sure this is large enough so it covers small errors


    @Override
    public void initialize() {
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        shooter.spinning = false;
        shooter.bangBangActive = true;
        follower = Constants.create(hardwareMap);

        driver1 = new GamepadEx(gamepad1);
        driver2 = new GamepadEx(gamepad2);

//        follower.setPose(new Pose(70.75, 70.75, 270));
        follower.update();

        initialHeading = follower.pose().heading();

        telemetry.addData("initial heading", "%.2f", initialHeading);

        timer = new ElapsedTime();
        timer.reset();

    }
    @Override
    public void run() {
        follower.update();
        intake.in();
        shooter.targetFlyWheelSpeed = 1200;
        //turning both intake and shooter on to see the impact of vibration on the pinpoint
        if (timer.seconds() > testingDuration){
            if (finalHeading == null){
                finalHeading = follower.pose().heading();
                headingDifference =  finalHeading - initialHeading;
            }

            //theese lines print only when done
            telemetry.addData("final heading", "%.2f", finalHeading);
            telemetry.addData("heading difference", "%.2f",headingDifference);
            telemetry.addData("testing duration","%.2f", testingDuration);
        }
        // theese lines print continuosly
        telemetry.addData("current time", "%.2f",timer.seconds());

        telemetry.addData("Target Flywheel Speed", "%.2f",shooter.getFlyWheelSpeed());
        telemetry.addData("actual flywheel speed","%.2f", shooter.getFlyWheelSpeed());
        telemetry.update();
    }
}
