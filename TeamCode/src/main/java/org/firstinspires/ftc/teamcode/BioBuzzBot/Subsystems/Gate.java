package org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

public class Gate extends SubsystemBase {

    public Servo sG;
    public boolean gate_Open = false;

    public Gate(HardwareMap hardwareMap) {
        sG = hardwareMap.get(Servo.class, "sG");
        close();
    }

    @Override
    public void periodic() {

    }

    public void open() {
        sG.setPosition(BotPositions.TRANSFER_OPEN);
        gate_Open = true;
    }

    public void close() {
        sG.setPosition(BotPositions.TRANSFER_CLOSE);
        gate_Open = false;
    }
}
