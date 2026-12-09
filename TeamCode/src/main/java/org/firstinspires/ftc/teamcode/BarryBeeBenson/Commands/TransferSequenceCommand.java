package org.firstinspires.ftc.teamcode.BarryBeeBenson.Commands;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBIntake;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBShooter;
import org.firstinspires.ftc.teamcode.BarryBeeBenson.BBBSubsystems.BBBTransfer;

public class TransferSequenceCommand extends SequentialCommandGroup {
    public TransferSequenceCommand(BBBTransfer bbbtransfer, BBBIntake bbbIntake) {
        addCommands(
                //TODO Check the waits and sequence
                new InstantCommand(()-> bbbtransfer.autoWindmill = true),
                new ParallelCommandGroup(
                        new InstantCommand(bbbtransfer::on),
                        new WaitCommand(1200),//4000 in total
                        new InstantCommand(bbbIntake::motorIn)
                ),
                new InstantCommand(bbbtransfer::stop),
                new WaitCommand(1500),
                new ParallelCommandGroup(
                        new InstantCommand(bbbtransfer::on),
                        new WaitCommand(1200)//4000
                ),
                new InstantCommand(()-> bbbtransfer.autoWindmill = false),
                new InstantCommand(bbbIntake::stop),
                new InstantCommand(bbbtransfer::stop));

    }
}
//                    new SequentialCommandGroup(
//                            new InstantCommand(()-> bbbtransfer.autoWindmill = true),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(400),
//                                    new InstantCommand(bbbtransfer::on)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(900),
//                                    new InstantCommand(bbbtransfer::stop)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(400),
//                                    new InstantCommand(bbbtransfer::on)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(900),
//                                    new InstantCommand(bbbtransfer::stop)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(400),
//                                    new InstantCommand(bbbtransfer::on)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(900),
//                                    new InstantCommand(bbbtransfer::stop)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(400),
//                                    new InstantCommand(bbbtransfer::on)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(900),
//
//                                    new InstantCommand(bbbtransfer::stop)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(400),
//                                    new InstantCommand(bbbtransfer::on)
//                            ),
//                            new ParallelCommandGroup(
//                                    new WaitCommand(900),
//                                    new InstantCommand(bbbtransfer::stop)
//                            ),
//            new InstantCommand(()-> bbbtransfer.autoWindmill = false)






