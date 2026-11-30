package org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

public class BBBShooter extends SubsystemBase {
    DcMotorSimple mF;
    DcMotorEx mBR;
    public static double targetFlyWheelSpeedShort;
    public static double targetFlyWheelSpeedLong;
    public static double targetFlyWheelSpeeds = targetFlyWheelSpeedShort;
    double currentVelocity;

    public boolean bangBangActive;

    public BBBShooter(HardwareMap hardwareMap) {
        mBR = hardwareMap.get(DcMotorEx.class, "mBR");
        mF = hardwareMap.get(DcMotorSimple.class, "mF");
        mF.setDirection(DcMotorSimple.Direction.REVERSE);
        targetFlyWheelSpeedShort = 1150;
        targetFlyWheelSpeedLong = 1250;
        currentVelocity = mBR.getVelocity();
        bangBangActive = true;
    }

    public void setShortTarget() {
        targetFlyWheelSpeeds = targetFlyWheelSpeedShort;
    }

    public void setLongTarget() {
        targetFlyWheelSpeeds = targetFlyWheelSpeedLong;
    }

    @Override
    public void periodic() {
        currentVelocity = mBR.getVelocity();

        if (bangBangActive) {
            mF.setPower(currentVelocity < targetFlyWheelSpeeds ? 1.0 : 0.0);
        } else {
            mF.setPower(0);
        }

    }


    public void on() {
        bangBangActive = true;
    }


    public void stop() {
        bangBangActive = false;
    }
}
