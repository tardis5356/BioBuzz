package org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;

import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBGlobalVariables;

public class BBBAutoTrajectories {


    public static Pose startPose;
    public static Pose savedPose;
    public static BBBGlobalVariables.AColor aColor;

    private static final PoseFactory poseFactory = PoseFactory.degrees();

//gardenStart-gardenIntake-park
    public static final Pose gardenStart = poseFactory.of(81.65, 130.9, 90); // 2.5 inches left from left end
    public static final Pose gardenIntakeControl1 = poseFactory.of(140, 107, 0);
    public static final Pose gardenIntake = poseFactory.of(130, 128.5, 90);
    public static final Pose gardenIntakeFinal = poseFactory.of(130, 129, 90);

    public static Path gardenStartToIntake() {
        return Paths.curve(gardenStart, gardenIntakeControl1, gardenIntake).linear(gardenStart, gardenIntake);
    }


    public static final Pose gardenParkPose = poseFactory.of(125, 41, 270);
    public static final Pose gardenParkControl2 = poseFactory.of(110, 98, 90);

    public static Path gardenIntakeToPark;
//loadingZoneStartToPark
    public static final Pose loadingZoneStart = poseFactory.of(121, 10, 270);
    public static Pose parkPose;// = poseFactory.of(131.098, 32.3367, 270);

    public static Path loadingZoneStartToPark() {
        return Paths.line(loadingZoneStart, audienceParkPose).constant(audienceParkPose);
    }

//gardenStart-flowerintake-park
public static final Pose scoringFlowerIntakeMidpoint = poseFactory.of(114, 95, 0);
    public static final Pose flowerIntakePose = poseFactory.of(130, 95, 0);


    public static Path gardenStartToFlowerIntakeMidpoint() {
        return Paths.line(gardenStart, scoringFlowerIntakeMidpoint).linear(gardenStart, scoringFlowerIntakeMidpoint);
    }

    public static Path flowerIntakeMidpointToFlowerIntakePose() {
        return Paths.line(scoringFlowerIntakeMidpoint, flowerIntakePose).linear(scoringFlowerIntakeMidpoint, flowerIntakePose);
    }

    public static Path flowerIntakePoseToFlowerIntakeMidpoint() {
        return Paths.line(flowerIntakePose, scoringFlowerIntakeMidpoint).linear(flowerIntakePose, scoringFlowerIntakeMidpoint);
    }
//    public static Path flowerIntakeMidpointToPark() {
//        return Paths.line(flowerIntakeMidpoint, parkPose).linear(flowerIntakeMidpoint, parkPose);
//    }
public static final Pose fsAudienceFlowerIntakeControlPoint = poseFactory.of(125,36,0);
    public static Path flowerIntakeMidpointToAudienceShoot(){
        return Paths.curve(scoringFlowerIntakeMidpoint, fsAudienceFlowerIntakeControlPoint, faAudienceShootPose).linear(scoringFlowerIntakeMidpoint, faAudienceShootPose);
    }


        public static final Pose audienceFlowerIntakeCP = poseFactory.of(122,39,0);
        public static final Pose gaAudienceShootPose = poseFactory.of(79, 14, 270); //81, 12,可以把270变成275？
        public static final Pose faAudienceShootPose = poseFactory.of(84, 15, 270);
//        public static Path gardenIntakeToAudienceShoot(){
//            return Paths.curve(gardenIntakeFinal, audienceFlowerIntakeCP, gaAudienceShootPose).linear(gardenIntake, gaAudienceShootPose);
//        }






    public static final Pose start = poseFactory.of(132.287, 131.9383, 90);
    public static final Pose path1Control1 = poseFactory.of(102.4174, 123.9297, 0);
    public static final Pose path1Control2 = poseFactory.of(136.0291, 70.1918, 0);
    public static final Pose path1Segment1Start = poseFactory.of(81, 12, 90);
    public static final Pose path1Segment1End = poseFactory.of(81, 12, 0);
    public static final Pose path1Segment3Start = poseFactory.of(81, 12, -143.0739);
    public static final Pose path1Segment3End = poseFactory.of(81, 12, 270);
    public static final Pose path1Segment4Start = poseFactory.of(81, 12, -128.0622);
    public static final Pose path1Segment4End = poseFactory.of(81, 12, 270);

//    public static Path gardenIntakeToAudienceShoot() {
//        return Paths.curve(gardenIntakeFinal, path1Control1, path1Control2, gaAudienceShootPose).heading(Interpolator.piecewise().until(0.1367, Interpolator.linear(path1Segment1Start, path1Segment1End)).until(0.8995, Interpolator.tangent).until(1, Interpolator.linear(path1Segment3Start, path1Segment3End)));
//    };


    public static Path gardenIntakeToAudienceShoot() {
        return Paths.curve(gardenIntakeFinal, path1Control1, path1Control2, gaAudienceShootPose).heading(Interpolator.piecewise().until(0.39, Interpolator.linear(path1Segment1Start, path1Segment1End)).until(0.4853, Interpolator.tangent).until(0.8995, Interpolator.tangent).until(1, Interpolator.linear(path1Segment4Start, path1Segment4End)));
    }





        public static Path audienceShootToAudienceFlowerIntakeMidpoint(){
            return Paths.line(gaAudienceShootPose,audienceFlowerIntakeMidpoint).linear(gaAudienceShootPose, audienceFlowerIntakeMidpoint);
        };
        public static Path audienceFlowerIntakeMidpointToAudienceFlowerIntake(){
            return Paths.line(audienceFlowerIntakeMidpoint,audienceFlowerIntakePose).linear(audienceFlowerIntakeMidpoint, audienceFlowerIntakePose);
        };

        public static Path audienceFlowerIntakeToAudienceFlowerIntakeMidpoint(){
            return Paths.line(audienceFlowerIntakePose,audienceFlowerIntakeMidpoint).linear(audienceFlowerIntakePose,audienceFlowerIntakeMidpoint);
        }

    public static Path audienceFlowerIntakeMidpointToAudienceShootPose(){
        return Paths.line(audienceFlowerIntakeMidpoint, gaAudienceShootPose).linear(audienceFlowerIntakeMidpoint, gaAudienceShootPose);
    }

    public static Path audienceShootPoseToPark(){
        return Paths.line(gaAudienceShootPose, parkPose).linear(gaAudienceShootPose, parkPose);

    }











        public static final Pose cp1gardenIntakeToAudienceFlowerIntake = poseFactory.of(95, 130, 0);
        public static final Pose cp2gardenIntakeToAudienceFlowerIntake = poseFactory.of(127, 21, 0);
        public static final Pose audienceFlowerIntakeMidpoint = poseFactory.of(93.5, 30, 270);
    public static final Pose audienceFlowerIntakePose = poseFactory.of(93.5,18,270); //8
    public static final Pose audienceWigglingLeft = poseFactory.of(92, 18, 270);
        public static final Pose audienceWigglingRight = poseFactory.of(95, 18, 270);

        public static Path gardenIntakePoseToAudienceFlowerIntakeMidpoint() {
            return Paths.curve(gardenIntake, cp1gardenIntakeToAudienceFlowerIntake, cp2gardenIntakeToAudienceFlowerIntake, audienceFlowerIntakeMidpoint).linear(gardenIntake, audienceFlowerIntakeMidpoint);
        }


        public static Path AudienceFlowerIntakeMidpointToAudienceFlowerIntake() {
            return line(audienceFlowerIntakeMidpoint, audienceFlowerIntakePose).linear(audienceFlowerIntakeMidpoint, audienceFlowerIntakePose);
        }

        public static Path AudienceFlowerIntakeToAudienceFlowerIntakeMidpoint(){
            return line(audienceWigglingRight, audienceFlowerIntakeMidpoint).linear(audienceWigglingRight, audienceFlowerIntakeMidpoint);
        }
        public static Path AudienceFlowerWigglingLeft() {
            return Paths.line(audienceFlowerIntakePose, audienceWigglingLeft).constant(audienceWigglingLeft);
        }

        public static Path AudienceFlowerWigglingRight() {
            return Paths.line(audienceWigglingLeft, audienceWigglingRight).constant(audienceWigglingRight);
        }

        public static Path AudienceFlowerIntakeMidpointToShoot(){
            return Paths.line(audienceFlowerIntakeMidpoint, gaAudienceShootPose).constant(gaAudienceShootPose);
        }

    private static final Pose audienceParkPose = poseFactory.of(123, 22.5, 270);
    private static final Pose scoringParkPose = poseFactory.of(123, 50, 180);

    private static final Pose point2Control1 = poseFactory.of(80.9, 32.1973, 0);
    public static Path gaAudiencePark() {
        return Paths.curve(gaAudienceShootPose, point2Control1, audienceParkPose).reverseTangent();
    }

    public static Path gaScoringPark() {
        return Paths.curve(gaAudienceShootPose, point2Control1, scoringParkPose).reverseTangent();
    }


//    public Path reverse(Path originalPath) {
//
//        // 1. Get start and end Poses directly from Path
//
//        Pose start = new Pose(originalPath.curve.startPoint().x(), originalPath.curve.startPoint().y(), originalPath.get(0.0).heading());
//        Pose end = originalPath.endPose();
//
//        // 2. Reverse geometry
//        Path reversed;
//        if (originalPath.curve instanceof Line) {
//            reversed = line(end, start);
//        } else if (originalPath.curve instanceof BezierCurve) {
//            BezierCurve originalBezier = (BezierCurve) originalPath.curve;
//            List<Vector2D> originalCps = originalBezier.getControlPoints();
//
//            // 1. Create list of Poses for the reversed curve
//            List<Pose> cpsPoses = new ArrayList<>();
//
//            // First element: start Pose of reversed path (original endPose)
//            cpsPoses.add(end);
//
//            // Middle elements: intermediate control points in reverse order
//            for (int i = originalCps.size() - 2; i >= 1; i--) {
//                Vector2D pt = originalCps.get(i);
//                cpsPoses.add(new Pose(pt.x(), pt.y(), 0));
//            }
//
//            // Last element: end Pose of reversed path (original startPose)
//            cpsPoses.add(start);
//
//            // 2. Create reversed Path using array of Poses
//            reversed = curve(cpsPoses.toArray(new Pose[0]));
//        } else {
//            throw new IllegalArgumentException("Unsupported curve type: " + originalPath.curve.getClass().getName());
//        }
//
//        // 3. Reverse heading interpolation if originalPath has a heading interpolator
//        if (hasHeading(originalPath)) {
//            reversed.heading((curve, t) -> originalPath.heading(1.0 - t));
//        } else {
//            reversed.reverseTangent();
//        }
//
//        return reversed;
//    }
//
//    public static boolean hasHeading(Path path) {
//        if (path == null) return false;
//        try {
//            Method method = Path.class.getDeclaredMethod("hasHeading");
//            method.setAccessible(true);
//            Boolean result = (Boolean) method.invoke(path);
//            return Boolean.TRUE.equals(result);
//        } catch (Exception e) {
//            return false;
//        }
//    }


    public static void generateTrajectories(Follower follower , BBBAuto.StartChoice startChoice, BBBAuto.ParkingChoice parkingChoice) {

        if (aColor == BBBGlobalVariables.AColor.RED) {
            poseFactory.mirrorY(70.75);
            poseFactory.mirrorX(70.75);
        }
        Pose gardenIntakeToLoadingZoneShootControl1 = null;
        Pose gardenIntakeToLoadingZoneShootControl2 = null;

        Pose allianceFlowerIntakeToLoadingZoneShootControl1 = null;
        Pose allianceFlowerIntakeToLoadingZoneShootControl2 = null;
switch (parkingChoice){
    case AUDIENCE:
        parkPose = audienceParkPose;
        break;
    case SCORING:
        parkPose = scoringParkPose;
        break;
    case AUDIENCE_CORNER:
}

        gardenIntakeToPark= Paths.curve(gardenIntake, path1Control1, parkPose).linear(gardenIntake, scoringParkPose);

//        switch (transitChoice) {
//            case INSIDE:
//                gardenIntakeToLoadingZoneShootControl1 = gardenIntakeToLoadingZoneShootControl1_Inside;
//                gardenIntakeToLoadingZoneShootControl2 = gardenIntakeToLoadingZoneShootControl2_Inside;
//
//                allianceFlowerIntakeToLoadingZoneShootControl1 = allianceFlowerIntakeToLoadingZoneShootControl1_Inside;
//                allianceFlowerIntakeToLoadingZoneShootControl2 = allianceFlowerIntakeToLoadingZoneShootControl2_Inside;
//                break;
//            case OUTSIDE_TRAVEL:
//                gardenIntakeToLoadingZoneShootControl1 = gardenIntakeToLoadingZoneShootControl1_OutsideTravel;
//                gardenIntakeToLoadingZoneShootControl2 = gardenIntakeToLoadingZoneShootControl2_OutsideTravel;
//
//                allianceFlowerIntakeToLoadingZoneShootControl1 = allianceFlowerIntakeToLoadingZoneShootControl1_OutsideTravel;
//                allianceFlowerIntakeToLoadingZoneShootControl2 = allianceFlowerIntakeToLoadingZoneShootControl2_OutsideTravel;
//                break;
//            case OUTSIDE_PARK:
//                gardenIntakeToLoadingZoneShootControl1 = gardenIntakeToLoadingZoneShootControl1_OutsidePark;
//                gardenIntakeToLoadingZoneShootControl2 = gardenIntakeToLoadingZoneShootControl2_OutsidePark;
//
//                allianceFlowerIntakeToLoadingZoneShootControl1 = allianceFlowerIntakeToLoadingZoneShootControl1_OutsidePark;
//                allianceFlowerIntakeToLoadingZoneShootControl2 = allianceFlowerIntakeToLoadingZoneShootControl2_OutsidePark;
//               break;
//        }
//        gardenIntakeToLoadingZoneShoot =
//                curve(gardenIntake, gardenIntakeToLoadingZoneShootControl1, gardenIntakeToLoadingZoneShootControl2, loadingZoneShoot)
//                        .heading(
//                                Interpolator.piecewise()
//                                        .until(0.2, Interpolator.constant(gardenIntakeToLoadingZoneShootSegment1Heading))
//                                        .until(0.8, Interpolator.tangent)
//                                        .until(1, Interpolator.linear(gardenIntakeToLoadingZoneShootSegment3Start, gardenIntakeToLoadingZoneShootSegment3End))
//                        );
//
//        allianceFlowerIntakeToLoadingZoneShoot =
//             curve(allianceFlowerIntake, allianceFlowerIntakeToLoadingZoneShootControl1, allianceFlowerIntakeToLoadingZoneShootControl2, loadingZoneShoot)
//                     .heading(
//                             Interpolator.piecewise()
//                                     .until(0.2, Interpolator.constant(allianceFlowerIntakeToLoadingZoneShootSegment1Heading))
//                                     .until(0.8, Interpolator.tangent)
//                                     .until(1, Interpolator.linear(allianceFlowerIntakeToLoadingZoneShootSegment3Start, allianceFlowerIntakeToLoadingZoneShootSegment3End)));
//
//
//
//
//      switch(startChoice) {
//          case GARDEN_SHORT:
//              startPose = gardenStart;
//              follower.setPose(startPose);
//              follower.update();
//              break;
//          case LOADING_ZONE_PARK:
//              startPose = loadingZoneStart;
//              follower.setPose(startPose);
//              follower.update();
//              break;
//          case GARDEN_LONG:
//              startPose = gardenStart;
//              follower.setPose(startPose);
//              follower.update();
//              break;
//          case LZ_SECOND_SCORING:
//              startPose = gaAudienceShootPose;
//              follower.setPose(startPose);
//              follower.update();
//              break;
//
//          default:
//              throw new IllegalArgumentException("Invalid StartChoice: " + startChoice);
//      }




}
}
