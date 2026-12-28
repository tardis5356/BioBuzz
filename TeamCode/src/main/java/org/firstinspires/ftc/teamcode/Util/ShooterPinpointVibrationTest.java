package org.firstinspires.ftc.teamcode.Util;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBIntake;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBShooter;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Shooter;

@TeleOp(name="ShooterPinpointVibrationTest", group="Test")

public class ShooterPinpointVibrationTest extends CommandOpMode {

    BBBShooter bbbShooter;
    BBBIntake bbbIntake;
    DcMotorSimple mF;

    Shooter shooter;
    Follower follower;
    Intake intake;
    GamepadEx driver1, driver2;
    ElapsedTime timer;
    Double initialHeading, finalHeading, headingDifference;
    double testingDuration = 30;
    boolean doneProgram = false;
    //Units are seconds
    //make sure this is large enough so it covers small errors


    @Override
    public void initialize() {

        bbbIntake = new BBBIntake(hardwareMap);
        bbbShooter = new BBBShooter(hardwareMap);
        mF = hardwareMap.get(DcMotorSimple.class, "mF");
        mF.setDirection(DcMotorSimple.Direction.REVERSE);

//        intake = new Intake(hardwareMap);
//        shooter = new Shooter(hardwareMap);
//        shooter.spinning = false;
//        shooter.bangBangActive = true;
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

        if (doneProgram == false){
            bbbIntake.in();
            bbbShooter.bangBangActive = true;
            bbbShooter.setLongTarget();
            mF.setPower(1);
        } else {
            mF.setPower(0);
            bbbIntake.stop();
        }

        follower.update();
//        intake.in();
//        shooter.targetFlyWheelSpeed = 1200;
        //turning both intake and shooter on to see the impact of vibration on the pinpoint
        if (timer.seconds() > testingDuration){
            doneProgram = true;
            if (finalHeading == null){
                finalHeading = follower.pose().heading();
                headingDifference =  finalHeading - initialHeading;

            }


//            if (timer.seconds() < testingDuration){
//                telemetry.addData("current time", "%.2f", timer.seconds());
//            }

            //theese lines print only when done
            telemetry.addData("initial heading", "%.2f", initialHeading);
            telemetry.addData("final heading", "%.2f", finalHeading);
            telemetry.addData("heading difference", "%.2f",headingDifference);
            telemetry.addData("testing duration (sec)","%.2f", testingDuration);
            telemetry.addData("Drift rate (degrees per min)", "%.2f" , headingDifference / (testingDuration / 60));
        }
        // theese lines print continuosly
        telemetry.addData("current heading", "%.2f", follower.pose().heading());
        telemetry.addData("current time", "%.2f", timer.seconds());
      //  telemetry.addData("Target Flywheel Speed", "%.2f",shooter.getFlyWheelSpeed());
        //telemetry.addData("actual flywheel speed","%.2f", shooter.getFlyWheelSpeed());
        telemetry.update();
    }
}



