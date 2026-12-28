package org.firstinspires.ftc.teamcode.BioBuzzBot.TeleOp;

import static org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.AutoTrajectories.savedPose;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.pedroPathing.Constants;

@TeleOp (name = "PinpointYawScalarTest" , group = "test")
public class PinpointYawScalarTest extends OpMode {
    GamepadEx driver1, driver2;
    Follower follower;
    DcMotorEx mFL, mFR, mBL, mBR;
    Double initialHeading, finalHeading, headingDifference;
    double mFLPower, mFRPower, mBLPower, mBRPower, FB, LR, Rotation;

    double angleErrorPerTurn;
    double newYawScalar;

    GoBildaPinpointDriver pinpoint;

    int n_Turns = 10;
    double targetHeading = n_Turns*360;

    boolean driveDisabled = true, finalHeadingRead = false;

    @Override
    public void init(){

        mFL = hardwareMap.get(DcMotorEx.class, "mFL");
        mFR = hardwareMap.get(DcMotorEx.class, "mFR");
        mBL = hardwareMap.get(DcMotorEx.class, "mBL");
        mBR = hardwareMap.get(DcMotorEx.class, "mBR");

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        mFL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mBL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mBR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mFR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

//        mBL.setDirection(DcMotorSimple.Direction.REVERSE);
//        mFL.setDirection(DcMotorSimple.Direction.REVERSE);

        driver1 = new GamepadEx(gamepad1);
        driver2 = new GamepadEx(gamepad2);

        follower = Constants.create(hardwareMap);
            follower.update();


        telemetry.addData("initial heading", "%.2f", initialHeading);

        telemetry.addLine("Square the Robot Up Against a wall and Press Cross");
telemetry.update();


    }

    @Override
    public void init_loop(){
        follower.update();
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

        if (gamepad1.cross) {
            initialHeading = pinpoint.getHeading(UnnormalizedAngleUnit.DEGREES);
        }
    }
    @Override
    public void loop(){
        follower.update();

        if (pinpoint.getHeading(UnnormalizedAngleUnit.DEGREES) < targetHeading + initialHeading){
            driveDisabled = true;

            //CounterClockwise Rotation
            mFLPower = -1;
            mBLPower = -1;
            mBRPower = 1;
            mFRPower = 1;

            telemetry.addLine("Turning");
            telemetry.addData("Heading", pinpoint.getHeading(UnnormalizedAngleUnit.DEGREES));
        }else {
            //Turns on driver control
            driveDisabled = false;
        }

if (!driveDisabled){
    FB = -gamepad1.left_stick_y;
    LR = gamepad1.left_stick_x;
    Rotation = gamepad1.right_stick_x;

    mFLPower = (FB + LR + Rotation);
    mFRPower = (FB - LR - Rotation);
    mBLPower = (FB - LR + Rotation);
    mBRPower = (FB + LR - Rotation);


}
        mFL.setPower(mFLPower);
        mFR.setPower(mFRPower);
        mBL.setPower(mBLPower);
        mBR.setPower(mBRPower);

        //When done rotating grab final heading
    if (gamepad1.cross){
      finalHeadingRead = true;
    }
if (finalHeadingRead){
    if (finalHeading == null){
        finalHeading = pinpoint.getHeading(UnnormalizedAngleUnit.DEGREES);
        headingDifference = finalHeading - initialHeading- targetHeading;
    }

    telemetry.addData("finalHeading", "%.2f", finalHeading);
    telemetry.addData("heading Difference", "%.2f", headingDifference);
    telemetry.addData("Current Yaw scalar", pinpoint.getYawScalar());

    // Now calculate what the new yaw scalar is
    angleErrorPerTurn = headingDifference / n_Turns;
    newYawScalar = pinpoint.getYawScalar() * 360 / (360 + angleErrorPerTurn);
    telemetry.addData("Recommended Yaw scalar", newYawScalar);

}

        telemetry.update();

    }}
