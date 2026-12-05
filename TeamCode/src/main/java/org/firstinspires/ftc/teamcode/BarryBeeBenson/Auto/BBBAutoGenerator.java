package org.firstinspires.ftc.teamcode.BarryBeeBenson.Auto;

import com.pedropathing.follower.Follower;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBIntake;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBShooter;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBTransfer;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBWedge;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.Commands.TransferSequenceCommand;

import java.util.ArrayList;
import java.util.List;

public class BBBAutoGenerator {

    public static SequentialCommandGroup buildAuto(
            Follower follower,
            BBBIntake bbbintake,
            BBBShooter bbbshooter,
            BBBTransfer bbbtransfer,
            BBBWedge bbbwedge,
            BBBAuto.StartChoice startChoice,
            BBBAuto.IntakeChoice intakeChoice
    ) {
        List<Command> seq = new ArrayList<>();
        if (startChoice == BBBAuto.StartChoice.LOADING_ZONE_PARK) {
            return new SequentialCommandGroup(
                    new FollowPathCommand(follower, BBBAutoTrajectories.loadingZoneStartToPark())
            );
        }

        if (startChoice == BBBAuto.StartChoice.ALLIANCE_FLOWER) {
            seq.add(new ParallelCommandGroup(
                            new WaitCommand(8000),
//                    new InstantCommand (() -> bbbintake.in()),
                            new InstantCommand(() -> bbbshooter.setShortTarget()),
                            new TransferSequenceCommand(bbbtransfer)
                    )
            );
            seq.add(new InstantCommand(() -> bbbshooter.stop())); // not needed
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gardenStartToFlowerIntakeMidpoint()));
            seq.add(new InstantCommand(() -> bbbwedge.down()));
            seq.add(new ParallelCommandGroup(
                    new FollowPathCommand(follower, BBBAutoTrajectories.flowerIntakeMidpointToFlowerIntakePose()),
                    new InstantCommand(() -> bbbintake.in()),
                    new WaitCommand(6500)
            ));
            seq.add(new InstantCommand(() -> bbbintake.stop())); // not needed?
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.flowerIntakePoseToFlowerIntakeMidpoint()));
            seq.add(new InstantCommand(() -> bbbwedge.up()));
            //SHOOT
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.flowerIntakeMidpointToAudienceShoot()));
            seq.add(new ParallelCommandGroup(
                            new WaitCommand(8000),
//                    new InstantCommand (() -> bbbintake.in()),
                            new InstantCommand(() -> bbbshooter.setShortTarget()),
                            new TransferSequenceCommand(bbbtransfer)
                    )
            );
            seq.add(new InstantCommand(() -> bbbshooter.stop())); // not needed
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceShootToAudienceFlowerIntakeMidpoint()));
            seq.add(new InstantCommand(() -> bbbwedge.down()));
            seq.add(new ParallelCommandGroup(
                    new FollowPathCommand(follower, BBBAutoTrajectories.audienceFlowerIntakeMidpointToAudienceFlowerIntake()),
                    new InstantCommand(() -> bbbintake.in()),
                    new WaitCommand(6500)));
            seq.add(new InstantCommand(() -> bbbintake.stop()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceFlowerIntakeToAudienceFlowerIntakeMidpoint()));
            seq.add(new InstantCommand(() -> bbbwedge.up()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceFlowerIntakeMidpointToAudienceShootPose()));
            seq.add(new ParallelCommandGroup(
                            new WaitCommand(8000),
//                    new InstantCommand (() -> bbbintake.in()),
                            new InstantCommand(() -> bbbshooter.setShortTarget()),
                            new TransferSequenceCommand(bbbtransfer)
                    )
            );
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceShootPoseToPark()));


        }
//        seq.add(new LaunchSequenceCommand(intake, transfer));
//        seq.add(new InstantCommand(intake::in));


        if (startChoice == BBBAuto.StartChoice.GARDEN_LONG) {
            seq.add(new ParallelCommandGroup(
                    new WaitCommand(2000),
                    new InstantCommand(() -> bbbshooter.setShortTarget())
            ));
            seq.add(new ParallelCommandGroup(
                            new WaitCommand(3500), // check time
//                    new InstantCommand (() -> bbbintake.in()),
                            new TransferSequenceCommand(bbbtransfer),
                            new InstantCommand(() -> bbbwedge.up()),
                            new InstantCommand(() -> bbbintake.motorIn())

                    )
            );
//            seq.add(new InstantCommand(()->bbbtransfer.stop()));
//            seq.add(new InstantCommand(() -> bbbshooter.stop()));
            seq.add(new ParallelCommandGroup(
                    new WaitCommand(5000),//check time
                    new InstantCommand(bbbintake::in),
                    new FollowPathCommand(follower, BBBAutoTrajectories.gardenStartToIntake()),
                    new SequentialCommandGroup(
                            new WaitCommand(1000),
                            new InstantCommand(bbbwedge::down))


            ));
            seq.add(new InstantCommand(bbbintake::stop));
            seq.add(new InstantCommand(bbbwedge::up));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gardenIntakeToAudienceShoot()));
            seq.add(new ParallelCommandGroup(
                            new WaitCommand(4000),
                    new InstantCommand (() -> bbbintake.motorIn()),
                            new InstantCommand(() -> bbbshooter.setShortTarget()),
                            new TransferSequenceCommand(bbbtransfer)
                    )
            );
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceShootToAudienceFlowerIntakeMidpoint()));
            seq.add(new InstantCommand(bbbwedge::down));
            seq.add(new WaitCommand(1000));
            seq.add(new ParallelCommandGroup(
                    new InstantCommand(bbbintake::in),
                    new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeMidpointToAudienceFlowerIntake())
                    ));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingLeft()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingRight()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingRightToShoot()));
            seq.add(new ParallelCommandGroup(
                            new WaitCommand(4000),
//consider adding this//                    new InstantCommand (() -> bbbintake.in()),
                            new InstantCommand(() -> bbbshooter.setShortTarget()),
                            new TransferSequenceCommand(bbbtransfer)
                    )
            );
//            seq.add(new InstantCommand(()->bbbtransfer.stop()));
            seq.add(new InstantCommand(() -> bbbshooter.stop()));
//            seq.add(new ParallelCommandGroup(
//                    new FollowPathCommand(follower, BBBAutoTrajectories.audienceFlowerIntakeMidpointToAudienceFlowerIntake()),
//                    new InstantCommand(() -> bbbintake.in()),
//                    new WaitCommand(6000)
//            ));
            seq.add(new InstantCommand(() -> bbbintake.stop()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceFlowerIntakeToAudienceFlowerIntakeMidpoint()));
            seq.add(new InstantCommand(() -> bbbwedge.up()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceFlowerIntakeMidpointToAudienceShootPose()));

            seq.add(new ParallelCommandGroup(
                            new WaitCommand(4000),
//                    new InstantCommand (() -> bbbintake.in()),
                            new InstantCommand(() -> bbbshooter.setShortTarget()),
                            new TransferSequenceCommand(bbbtransfer)
                    )
            );
            seq.add(new InstantCommand(() -> bbbshooter.stop()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceShootPoseToPark()));


        }

        if (startChoice == BBBAuto.StartChoice.GARDEN_SHORT) {
            seq.add(new ParallelCommandGroup(
                    new WaitCommand(2000),
                    new InstantCommand(() -> bbbshooter.setShortTarget())
                    ));
            seq.add(new ParallelCommandGroup(
                            new WaitCommand(4000),
//                    new InstantCommand (() -> bbbintake.in()),
                            new TransferSequenceCommand(bbbtransfer),
                            new InstantCommand(() -> bbbwedge.up())
                    )
            );
//            seq.add(new InstantCommand(()->bbbtransfer.stop()));
            seq.add(new InstantCommand(() -> bbbshooter.stop()));
            seq.add(new ParallelCommandGroup(
                    new WaitCommand(6000),
                    new FollowPathCommand(follower, BBBAutoTrajectories.gardenStartToIntake()),
                    new InstantCommand(() -> bbbintake.in())
            ));
            seq.add(new InstantCommand(bbbintake::stop));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gardenIntakeToPark()));
        }


        return new SequentialCommandGroup(seq.toArray(new Command[0]));
    }

}
