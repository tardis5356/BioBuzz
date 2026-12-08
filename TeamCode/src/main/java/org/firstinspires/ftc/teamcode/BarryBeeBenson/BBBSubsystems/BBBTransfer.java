package org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems;

import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

public class BBBTransfer extends SubsystemBase {
    CRServo sI;
    private static AnalogInput saI;

    public boolean windmillOn;

    public boolean windmillReverse;

   public boolean autoWindmill;

    double defaultWindmillPosition = 0.3;

    double windmillTolerance;

    public BBBTransfer  (HardwareMap hardwareMap){
        sI = hardwareMap.get(CRServo.class, "sI");
        saI = hardwareMap.get(AnalogInput.class, "saI");

    }

    @Override
    public void periodic(){
        if (!windmillOn){
            if (!autoWindmill){
                if (Math.abs(getCurrentPosition() -  defaultWindmillPosition)> .05){
                    sI.setPower(.5);
                } else {
                    sI.setPower(0);
                }
            } else sI.setPower(0);

        } else {
            if (windmillReverse){
                sI.setPower(1);
            }else{
                sI.setPower(-0.9);
            }

        }

    }

    public double getCurrentPosition(){
        return saI.getVoltage()/saI.getMaxVoltage();
    }




    public void on() {
        windmillOn = true;
        windmillReverse = false;
    }

    public void stop() {
        windmillOn = false;
        windmillReverse = false;

    }

    public void reverse(){
        windmillOn = true;
        windmillReverse = true;
    }
}

