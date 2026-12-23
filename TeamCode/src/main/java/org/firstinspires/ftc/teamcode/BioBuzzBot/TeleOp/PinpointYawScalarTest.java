package org.firstinspires.ftc.teamcode.BioBuzzBot.TeleOp;

import static org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.AutoTrajectories.savedPose;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.pedroPathing.Constants;

@TeleOp (name = "PinpointYawScalarTest" , group = "test")
public class PinpointYawScalarTest extends CommandOpMode {
    GamepadEx driver1, driver2;
    Follower follower;
    DcMotorEx mFL, mFR, mBL, mBR;
    Double initialHeading, finalHeading, headingDifference;
    double mFLPower, mFRPower, mBLPower, mBRPower, FB, LR, Rotation;


    @Override
    public void initialize(){

        mFL = hardwareMap.get(DcMotorEx.class, "mFL");
        mFR = hardwareMap.get(DcMotorEx.class, "mFR");
        mBL = hardwareMap.get(DcMotorEx.class, "mBL");
        mBR = hardwareMap.get(DcMotorEx.class, "mBR");

        mFL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mBL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mBR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mFR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        mBL.setDirection(DcMotorSimple.Direction.REVERSE);
        mFL.setDirection(DcMotorSimple.Direction.REVERSE);


        CommandScheduler.getInstance().run();

        FB = -gamepad1.left_stick_y;
        LR = gamepad1.left_stick_x;
        Rotation = gamepad1.right_stick_x;

        mFLPower = (FB + LR + Rotation);
        mFRPower = (FB - LR - Rotation);
        mBLPower = (FB - LR + Rotation);
        mBRPower = (FB + LR - Rotation);

        mFL.setPower(mFLPower);
        mFR.setPower(mFRPower);
        mBL.setPower(mBLPower);
        mBR.setPower(mBRPower);


        driver1 = new GamepadEx(gamepad1);
        driver2 = new GamepadEx(gamepad2);

        follower = Constants.create(hardwareMap);
            follower.update();

        initialHeading = follower.pose().heading();
        telemetry.addData("initial heading", "%.2f", initialHeading);



    }
    @Override
    public void run(){
        follower.update();
    if (gamepad1.cross){
        if (finalHeading == null){
        finalHeading = follower.pose().heading();
        headingDifference = follower.pose().heading();
    }
        telemetry.addData("finalHeading", "%.2f", finalHeading);
        telemetry.addData("heading Difference", "%.2f", headingDifference);

    }
        telemetry.update();

    }}
