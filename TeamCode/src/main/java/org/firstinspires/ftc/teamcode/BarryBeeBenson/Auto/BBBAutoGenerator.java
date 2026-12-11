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
            BBBAuto.ParkingChoice parkingChoice
    ) {
        List<Command> seq = new ArrayList<>();
        if (startChoice == BBBAuto.StartChoice.LOADING_ZONE_PARK) {
            return new SequentialCommandGroup(
                    new FollowPathCommand(follower, BBBAutoTrajectories.loadingZoneStartToPark())
            );
        }

        if (startChoice == BBBAuto.StartChoice.LZ_SECOND_SCORING){
            seq.add(new ParallelCommandGroup(
                    new WaitCommand(2000+10000), // might be able to cut
                    new InstantCommand(() -> bbbshooter.setShortTarget())
            ));
            seq.add(new TransferSequenceCommand(bbbtransfer, bbbintake));

            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceShootToAudienceFlowerIntakeMidpoint()));
            seq.add(new InstantCommand(bbbwedge::down));
            seq.add(new ParallelCommandGroup(
                    new InstantCommand(bbbintake::in),
                    new SequentialCommandGroup(
                            new WaitCommand(200),
                            new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeMidpointToAudienceFlowerIntake())
                    )));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingLeft()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingRight()));
            seq.add(new ParallelCommandGroup(
                    new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeToAudienceFlowerIntakeMidpoint()),
                    new ParallelCommandGroup(
                            new WaitCommand(500),
                            new InstantCommand(bbbwedge::up))));
            seq.add(new WaitCommand(300));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeMidpointToShoot()));
            seq.add(new ParallelCommandGroup(
                            new InstantCommand(() -> bbbshooter.setShortTarget()),
                            new TransferSequenceCommand(bbbtransfer, bbbintake)
                    )
            );
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gaAudiencePark()));

        }

            if (startChoice == BBBAuto.StartChoice.GARDEN_SHORT) {
                seq.add(new ParallelCommandGroup(
                        new WaitCommand(2000), // might be able to cut
                        new InstantCommand(() -> bbbshooter.setShortTarget())
                ));
                seq.add(new TransferSequenceCommand(bbbtransfer, bbbintake));
                seq.add(new ParallelCommandGroup(
                        new InstantCommand(bbbintake::in),
                        new FollowPathCommand(follower, BBBAutoTrajectories.gardenStartToIntake()),
                        new SequentialCommandGroup(
                                new WaitCommand(1000),
                                new InstantCommand(bbbwedge::down))
                ));
                seq.add(new WaitCommand(2000));
                seq.add(new InstantCommand(bbbwedge::up));
                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gardenIntakeToPark));
            };
//                seq.add(new ParallelCommandGroup(
//                        new WaitCommand(2000),
//                        new InstantCommand(() -> bbbshooter.setShortTarget())
//                ));
//                seq.add(new TransferSequenceCommand(bbbtransfer, bbbintake));
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gardenStartToFlowerIntakeMidpoint()));
//                seq.add(new InstantCommand(() -> bbbwedge.down()));
//                seq.add(new ParallelCommandGroup(
//                        new FollowPathCommand(follower, BBBAutoTrajectories.flowerIntakeMidpointToFlowerIntakePose()),
//                        new InstantCommand(() -> bbbintake.in()),
//                        new WaitCommand(6500)
//                ));
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.flowerIntakePoseToFlowerIntakeMidpoint()));
//                seq.add(new InstantCommand(() -> bbbwedge.up()));
//                //SHOOT
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.flowerIntakeMidpointToAudienceShoot()));
//                seq.add(new WaitCommand(800));
//                seq.add(new ParallelCommandGroup(
//                                new WaitCommand(4000),
////                    new InstantCommand (() -> bbbintake.in()),
//                                new InstantCommand(() -> bbbshooter.setShortTarget()),
//                                new TransferSequenceCommand(bbbtransfer, bbbintake)
//                        )
//                );
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceShootToAudienceFlowerIntakeMidpoint()));
//                seq.add(new InstantCommand(bbbwedge::down));
////          seq.add(new WaitCommand(500));
//                seq.add(new ParallelCommandGroup(
//                        new InstantCommand(bbbintake::in),
//                        new SequentialCommandGroup(
//                                new WaitCommand(200),
//                                new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeMidpointToAudienceFlowerIntake())
//                        )));
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingLeft()));
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingRight()));
//                seq.add(new ParallelCommandGroup(
//                        new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeToAudienceFlowerIntakeMidpoint()),
//                        new ParallelCommandGroup(
//                                new WaitCommand(500),
//                                new InstantCommand(bbbwedge::up))));
//                seq.add(new WaitCommand(300));
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeMidpointToShoot()));
////            seq.add(new InstantCommand(bbbwedge::up));
//                seq.add(new ParallelCommandGroup(
//                                new InstantCommand(() -> bbbshooter.setShortTarget()),
//                                new TransferSequenceCommand(bbbtransfer, bbbintake)
//                        )
//                );
////            seq.add(new InstantCommand(()->bbbtransfer.stop()));
////            seq.add(new InstantCommand(() -> bbbshooter.stop()));
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gaAudiencePark()));


        if (startChoice == BBBAuto.StartChoice.GARDEN_LONG) {
            seq.add(new ParallelCommandGroup(
                    new WaitCommand(2000), // might be able to cut
                    new InstantCommand(() -> bbbshooter.setShortTarget())
            ));
            seq.add(new TransferSequenceCommand(bbbtransfer, bbbintake));
            seq.add(new ParallelCommandGroup(
                    new InstantCommand(bbbintake::in),
                    new FollowPathCommand(follower, BBBAutoTrajectories.gardenStartToIntake()),
                    new SequentialCommandGroup(
                            new WaitCommand(1000),
                            new InstantCommand(bbbwedge::down))
            ));
            seq.add(new WaitCommand(1200));
            seq.add(new InstantCommand(bbbwedge::autoFlowerMove));
            seq.add(new ParallelCommandGroup(
                    new FollowPathCommand(follower, BBBAutoTrajectories.gardenIntakeToAudienceShoot()),
                    new SequentialCommandGroup(
                            new WaitCommand(2000),
                            new InstantCommand(bbbwedge::up)
                    )
            ));
            seq.add(new WaitCommand(800));
            seq.add(new ParallelCommandGroup(
                    new InstantCommand(() -> bbbshooter.setShortTarget()),
                    new TransferSequenceCommand(bbbtransfer, bbbintake))
            );
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.audienceShootToAudienceFlowerIntakeMidpoint()));
            seq.add(new InstantCommand(bbbwedge::down));
            seq.add(new ParallelCommandGroup(
                    new InstantCommand(bbbintake::in),
                    new SequentialCommandGroup(
                            new WaitCommand(200),
                            new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeMidpointToAudienceFlowerIntake())
                    )));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingLeft()));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerWigglingRight()));
            seq.add(new ParallelCommandGroup(
                    new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeToAudienceFlowerIntakeMidpoint()),
                    new ParallelCommandGroup(
                            new WaitCommand(500),
                            new InstantCommand(bbbwedge::up))));
            seq.add(new WaitCommand(300));
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.AudienceFlowerIntakeMidpointToShoot()));
            seq.add(new ParallelCommandGroup(
                            new InstantCommand(() -> bbbshooter.setShortTarget()),
                            new TransferSequenceCommand(bbbtransfer, bbbintake)
                    )
            );
            seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gaScoringPark()));
//TODO: check this selectable parking position
//            if (parkingChoice == BBBAuto.ParkingChoice.SCORING) {
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gaScoringPark()));
//            }
//            if (parkingChoice == BBBAuto.ParkingChoice.AUDIENCE) {
//                seq.add(new FollowPathCommand(follower, BBBAutoTrajectories.gaAudiencePark()));
//            }
        }


        return new SequentialCommandGroup(seq.toArray(new Command[0]));
    }

}
