package org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems;


import static org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.GlobalVariables.distanceFromTarget;

import com.pedropathing.controllers.PIDController;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.wpilibcontroller.SimpleMotorFeedforward;

import org.firstinspires.ftc.teamcode.Util.InterpolatingDoubleTreeMap;

import java.util.Arrays;

public class Shooter extends SubsystemBase {
    private final VoltageSensor voltageSensor;

    //declare and define controllers
    PIDController velPIDController = new PIDController(BotPositions.SHOOTER_KP, BotPositions.SHOOTER_KI, BotPositions.SHOOTER_KD);

    public DcMotorEx mST, mSB;
    public Servo sH;
    public static boolean bangBangActive;
    InterpolatingDoubleTreeMap HoodRegression = new InterpolatingDoubleTreeMap();
    public InterpolatingDoubleTreeMap WheelRegression = new InterpolatingDoubleTreeMap();
    public double targetFlyWheelSpeed = 0;
    public double hoodOffset;

    public int speedOffset;

    public boolean targeting;

    public boolean spinning;


    public boolean shooterLock;
    public static double hoodPos;
    public static double flywheelTarget;

    public enum ShooterPreset {
        CLOSE,
        MID,
        FAR
    }

    public ShooterPreset shooterPreset = ShooterPreset.MID;

    ElapsedTime time;

    public Shooter(HardwareMap hardwareMap) {
        time = new ElapsedTime();
        time.reset();


        mST = hardwareMap.get(DcMotorEx.class, "mST");
        mSB = hardwareMap.get(DcMotorEx.class, "mSB");

        mST.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        mSB.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        sH = hardwareMap.get(Servo.class, "sH");
        voltageSensor = hardwareMap.voltageSensor.iterator().next();

        mST.setDirection(DcMotorSimple.Direction.REVERSE);


        //Hood and wheel points/data
        HoodRegression.put(34.0, 0.0);
//        HoodRegression.put(45.9, .12);
//        HoodRegression.put(68.0, .15);

        WheelRegression.put(34.0, 1350.0);
//        WheelRegression.put(45.9, 1425.0);

        spinning = true;
        shooterLock = false;
        bangBangActive = false;
        targeting = true;
    }

    @Override
    public void periodic() {
        velPIDController.kD = BotPositions.SHOOTER_KD;
        velPIDController.kP = BotPositions.SHOOTER_KP;
        velPIDController.kI = BotPositions.SHOOTER_KI;

//        setTargetDistance(GlobalVariables.distanceFromTarget);
//
        setVel(WheelRegression.get(distanceFromTarget));


// === HOOD CONTROL ===
        if (targeting) {
            if (shooterLock) {
//Add Preset Later
            } else {
                hoodPos = HoodRegression.get(distanceFromTarget) + hoodOffset;
            }
        } else {
            hoodPos = hoodOffset;
        }
        sH.setPosition(hoodPos);

// === FLYWHEEL CONTROL ===
        if (spinning) {
            if (shooterLock) {
                //Add Preset Later
            } else {
                flywheelTarget = targetFlyWheelSpeed + speedOffset;
            }

            double power = bangBangActive
                    ? calculateBangBangFlyWheelPower(flywheelTarget)
                    : calculatePIDFlyWheelPower(flywheelTarget);

            mSB.setPower(power);
            mST.setPower(power);

        } else {
            mSB.setPower(0);
            mST.setPower(0);
        }

    }

    public void setVel(double tps) {
        targetFlyWheelSpeed = tps;
    }

    public double calculatePIDFlyWheelPower(double tps) {
        return (velPIDController.calculate(getFlyWheelSpeed(), tps) + BotPositions.SHOOTER_KS * Math.signum(tps - getFlyWheelSpeed())) * 12.5 / voltageSensor.getVoltage();
    }

    public double calculateBangBangFlyWheelPower(double tps) {
        if (getFlyWheelSpeed() >= tps) {
            return 0;
        } else return 1;
    }

    public double getFlyWheelSpeed() {
        return -mST.getVelocity();
    }

    public double getHoodPosition() {
        return sH.getPosition();
    }

    public void setTargetDistance(double d) {
        distanceFromTarget = d;
    }

    public double getTargetFlyWheelSpeed() {
        return targetFlyWheelSpeed + speedOffset;
    }


}
