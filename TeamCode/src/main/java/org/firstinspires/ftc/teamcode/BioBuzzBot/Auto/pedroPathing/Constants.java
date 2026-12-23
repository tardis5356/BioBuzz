package org.firstinspires.ftc.teamcode.BioBuzzBot.Auto.pedroPathing;


import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static MecanumConfig driveConfig = new MecanumConfig(
            c -> {
                c.frontLeftName.set("mFL");
                c.backLeftName.set("mBL");
                c.frontRightName.set("mFR");
                c.backRightName.set("mBR");

                c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
                c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
            }
    );
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(3.375);//-3.38
        c.yPodOffset.set(-4.625);//-4.49
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.446);
                Controller secondaryTranslationalForward = Controller.proportional(0.2);
                Controller primaryTranslationalLateral = Controller.proportional(0.723);
                Controller secondaryTranslationalLateral = Controller.proportional(0.3);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.015031443317003065));
                c.brake.set(Controller.proportionalFeedforward(0.012776726819452605));

                c.headingFeedback.set(Controller.proportional(7.9));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.0335743506489607, 0.011894660116765434));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08559508341833366, 0.06957043548772103));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0020564611003538375, 0.001800266277288679));

                c.maxAchievableForwardVelocity.set(72.0);
                c.maxAchievableStrafeVelocity.set(50.76995455813692);
                c.naturalForwardDeceleration.set(30.30937598605585);
                c.naturalStrafeDeceleration.set(66.6949895752309);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, driveConfig),
                new Foresight(foresightConfig)
        );
    }
}



