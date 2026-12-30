package org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;

public class Intake extends SubsystemBase {

    public enum Intake_State {IN, STOP, OUT}

    public enum IntakeMode {MANUAL, AUTO}

    public static Intake_State intake_State;
    public static IntakeMode intakeMode;

    private DcMotorEx mIF, mIB;
    private DcMotorEx[] intakeMotors;

    public DigitalChannel[] intakeBeamBreaks;
    public DigitalChannel bbS;

    private boolean[] latched;
    private long[] lastBroken;

    private boolean sLatched = false;
    private long sLastBroken = 0;

    public int bbBallCount = 0;

    private final ElapsedTime bbOverflowTimer = new ElapsedTime();
    private final ElapsedTime bbFullTimer = new ElapsedTime();

    public Intake(HardwareMap hardwareMap) {

        mIF = hardwareMap.get(DcMotorEx.class, "mIF");
        mIB = hardwareMap.get(DcMotorEx.class, "mIB");

        mIF.setDirection(DcMotorSimple.Direction.REVERSE);
        mIB.setDirection(DcMotorSimple.Direction.REVERSE);

        intakeMotors = new DcMotorEx[]{mIF, mIB};

        DigitalChannel bb1 = hardwareMap.get(DigitalChannel.class, "bb1");
        DigitalChannel bb2 = hardwareMap.get(DigitalChannel.class, "bb2");
        DigitalChannel bb3 = hardwareMap.get(DigitalChannel.class, "bb3");
        DigitalChannel bb4 = hardwareMap.get(DigitalChannel.class, "bb4");
        bbS = hardwareMap.get(DigitalChannel.class, "bbS");
        intakeMode = IntakeMode.MANUAL;
        intake_State = Intake_State.STOP;

        intakeBeamBreaks = new DigitalChannel[]{bb1, bb2, bb3, bb4};

        for (DigitalChannel bb : intakeBeamBreaks) {
            bb.setMode(DigitalChannel.Mode.INPUT);
        }
        bbS.setMode(DigitalChannel.Mode.INPUT);

        bbFullTimer.reset();
        bbOverflowTimer.reset();

        latched = new boolean[intakeBeamBreaks.length];
        lastBroken = new long[intakeBeamBreaks.length];

        stop();
    }

    @Override
    public void periodic() {
        for (int i = 0; i < intakeBeamBreaks.length; i++) {
            if (getIntakeBeamBreakState(i)) bbBallCount++;
        }

        if (bbBallCount != 2) {
            bbFullTimer.reset();
        }

        if (bbFullTimer.seconds() > BotPositions.INTAKE_FUll_TIME_SECOND && getShooterBeamBreakState()) {
            stop();
            return;
        }

        // Reset overflow timer when safe
        if (bbBallCount <= 2) {
            bbOverflowTimer.reset();
        }

//        // Overflow triggers auto mode
        if (getShooterBeamBreakState()) {
            if (bbOverflowTimer.seconds() > BotPositions.INTAKE_OVERFLOW_TIME_SECOND) {
                enableAuto();
                out();
            }
        }
        if (intakeMode == IntakeMode.AUTO && bbOverflowTimer.seconds() > BotPositions.INTAKE_OVERFLOW_TIME_SECOND + BotPositions.INTAKE_EJECT_TIME_SECOND) {
            stop();
            disableAuto();
        }

    }

    // === Beam Break Latching ===

    private boolean getIntakeBeamBreakState(int index) {
        long now = System.currentTimeMillis();
        boolean broken = !intakeBeamBreaks[index].getState(); // false = broken

        if (broken) {
            latched[index] = true;
            lastBroken[index] = now;
        } else if (latched[index] && now - lastBroken[index] > BotPositions.INTAKE_CLEAR_TIME_MS) {
            latched[index] = false;
        }

        return latched[index];
    }

    private boolean getShooterBeamBreakState() {
        long now = System.currentTimeMillis();
        boolean broken = !bbS.getState(); // false = broken

        if (broken) {
            sLatched = true;
            sLastBroken = now;
        } else if (sLatched && now - sLastBroken > BotPositions.INTAKE_CLEAR_TIME_MS) {
            sLatched = false;
        }

        return sLatched;
    }

    // === Motor Control ===

    public void setIntakePower(double power) {
        for (DcMotorEx m : intakeMotors) {
            m.setPower(power);
        }
    }

    public void in() {
        setIntakePower(BotPositions.INTAKE_INTAKE_POWER);
        intake_State = Intake_State.IN;
    }

    public void out() {
        setIntakePower(BotPositions.INTAKE_OUTTAKE_POWER);
        intake_State = Intake_State.OUT;
    }

    public void stop() {
        setIntakePower(0);
        intake_State = Intake_State.STOP;
    }

    public void enableAuto() {
        intakeMode = IntakeMode.AUTO;
    }

    public void disableAuto() {
        intakeMode = IntakeMode.MANUAL;
    }
}



