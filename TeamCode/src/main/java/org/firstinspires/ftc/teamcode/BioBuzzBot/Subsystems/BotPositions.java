package org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems;

import com.pedropathing.math.Pose;

import org.opencv.core.Scalar;
import org.opencv.core.Size;

import com.bylazar.configurables.annotations.Configurable;

import java.util.Map;

@Configurable
public class BotPositions {
    //region Turret
    public static double TURRET_TOTAL_SERVO_ROTATION_DEGREES = 390; //516.3636;
    public static double TURRET_TOTAL_RADIANS = Math.toRadians(TURRET_TOTAL_SERVO_ROTATION_DEGREES);
    public static double TURRET_RADIANS_PER_SERVO_POSITION = TURRET_TOTAL_RADIANS / 1.0;
    public static double TURRET_SERVO_POSITION_PER_DEGREE = 1.0 / TURRET_TOTAL_SERVO_ROTATION_DEGREES;
    public static double TURRET_OFFSET_X = 0.0;
    public static double TURRET_OFFSET_Y = 0.0;
    public static double TURRET_TEST_POSITION = 1.0;
    public static double TURRET_MAX_ROTATION_DEG = TURRET_TOTAL_SERVO_ROTATION_DEGREES / 2;
    //endregion

    //region Intake
    public static double INTAKE_INTAKE_POWER = 1;
    public static double INTAKE_OUTTAKE_POWER = -1;
    public static double INTAKE_EJECT_TIME_SECOND = .01;
    public static double INTAKE_OVERFLOW_TIME_SECOND = .1;
    public static double INTAKE_FUll_TIME_SECOND = .1;
    public static double INTAKE_CLEAR_TIME_MS = 75;
    //endregion

    //region Shooter
    public static double SHOOTER_KP = 0.0004;
    public static double SHOOTER_KI = 0;
    public static double SHOOTER_KD = 0;
    public static double SHOOTER_KS = 0.06;
    //endregion

    //region Transfer
    public static double TRANSFER_OPEN = 0.91;
    public static double TRANSFER_CLOSE = 0.77;
    //endregion

    //region Ramp
    public static double RAMP_DEPLOY = 0.0;
    public static double RAMP_RETRACT = .25;
    //endregion

    //Camera
    // === Physical Mounting Geometry ===

    public static double CAMERA_Z_OFFSET = 5.87;          // lens height above floor
    public static double CAMERA_PITCH_RADIAN = Math.toRadians(25);
    public static double CAMERA_Y_OFFSET = 8.64;                // forward/back offset
    public static double CAMERA_X_OFFSET = 0.0;                // left/right offset

    // === Optical Properties ===
    public static double CAMERA_FOV_HORIZONTAL_RAD = Math.toRadians(85.28);
    public static double CAMERA_FOCAL_LENGTH_PIXELS = 460;     // TODO Tune
    public static double CAMERA_BALL_DIAMETER_INCHES = 2.5;

    // === Camera Resolution ===
    public static int CAMERA_RES_WIDTH = 1280;
    public static int CAMERA_RES_HEIGHT = 720;

    // === Color Detection (HSV) ===
    // Yellow ball detection ranges
    public static Scalar CAMERA_HSV_LOWER_YELLOW = new Scalar(20, 100, 100);
    public static Scalar CAMERA_HSV_UPPER_YELLOW = new Scalar(35, 255, 255);

    // === Morphological Filtering ===
    public static Size CAMERA_MORPH_KERNEL_SIZE = new Size(5, 5);

    // === Hough Circle Detection ===
    public static double CAMERA_HOUGH_DP = 1.2;
    public static double CAMERA_HOUGH_MIN_DIST = 30;
    public static double CAMERA_HOUGH_PARAM1 = 100;
    public static double CAMERA_HOUGH_PARAM2 = 20;
    public static int CAMERA_HOUGH_MIN_RADIUS = 10;
    public static int CAMERA_HOUGH_MAX_RADIUS = 80;

    // === Tracking Parameters ===
    public static double CAMERA_MAX_ASSOCIATION_DIST = 80.0;
    public static int CAMERA_MAX_MISSED_FRAMES = 10;

    //region Hive
    public static Pose HIVE_BLUE_AUDIENCE = new Pose(92, 54, 0);
    public static Pose HIVE_BLUE_SCORING = new Pose(92, 87, 0);
    public static Pose HIVE_RED_SCORING = new Pose(58, 87, 0);
    public static Pose HIVE_RED_AUDIENCE = new Pose(58, 54, 0);
}
