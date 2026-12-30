package org.firstinspires.ftc.teamcode.Util;

import static android.os.SystemClock.sleep;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;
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
     ElapsedTime timer = new ElapsedTime();

    GoBildaPinpointDriver pinpoint;

    int n_Turns = 10;
    Double targetHeading;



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

        timer.reset();

        driver1 = new GamepadEx(gamepad1);
        driver2 = new GamepadEx(gamepad2);

        targetHeading = Double.valueOf(n_Turns*360);

        follower = Constants.create(hardwareMap);
            follower.update();
pinpoint.resetPosAndIMU();
pinpoint.setYawScalar(0.9985); //resetting the yaw scalar
        telemetry.addData("initial heading", "%.2f", initialHeading);

        telemetry.addLine("Square the Robot Up Against a wall and Press a");
telemetry.update();


    }

    @Override
    public void init_loop(){
        if (timer.seconds()>1){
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

            if (gamepad1.a) {
                initialHeading = pinpoint.getHeading(UnnormalizedAngleUnit.DEGREES);
            }
         telemetry.addLine("Square up --> Press A --> Start Opmode");
        }else{
            telemetry.addLine("Waiting for Pinpoint to initialize");
        }

        telemetry.update();
telemetry.clearAll();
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

    if (gamepad1.a){
        finalHeadingRead = true;
    }
}
        mFL.setPower(mFLPower);
        mFR.setPower(mFRPower);
        mBL.setPower(mBLPower);
        mBR.setPower(mBRPower);
        telemetry.addLine("Square the Robot Up Against a tile line and Press a");
        //When done rotating grab final heading

if (finalHeadingRead){
    if (finalHeading == null){
        finalHeading = pinpoint.getHeading(UnnormalizedAngleUnit.DEGREES);
        headingDifference = finalHeading - initialHeading- targetHeading;
    }

    telemetry.addData("initial heading", "%.2f" , initialHeading);
    telemetry.addData("finalHeading", "%.2f", finalHeading);
    telemetry.addData("heading Difference", "%.2f", headingDifference);
    telemetry.addData("targetHeading" , "%.2f" , targetHeading);
    telemetry.addData("Current Yaw scalar", pinpoint.getYawScalar());

    // Now calculate what the new yaw scalar is
    angleErrorPerTurn = headingDifference / n_Turns;
    newYawScalar = pinpoint.getYawScalar() * 360 / (360 + angleErrorPerTurn);
    telemetry.addData("Recommended Yaw scalar", newYawScalar);

}

        telemetry.update();

    }}
