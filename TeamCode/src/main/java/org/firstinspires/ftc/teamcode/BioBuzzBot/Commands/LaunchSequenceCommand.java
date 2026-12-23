package org.firstinspires.ftc.teamcode.BioBuzzBot.Commands;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.BioBuzzBot.Subsystems.Gate;

public class LaunchSequenceCommand extends SequentialCommandGroup {
    public LaunchSequenceCommand(Intake intake, Gate gate) {
        addCommands(
                //TODO Check the waits and sequence
                new SequentialCommandGroup(
                        new InstantCommand(intake::enableAuto),
                        new InstantCommand(gate::open),
                        new InstantCommand(intake::stop),
                        new WaitCommand(100),
                        new InstantCommand(() -> Shooter.bangBangActive = true),
                        new InstantCommand(intake::in),
                        new WaitCommand(800),
                        new InstantCommand(gate::close),
                        new InstantCommand(intake::stop),
                        new InstantCommand(intake::disableAuto)//,
                       // new InstantCommand(() -> Shooter.bangBangActive = false)
                )
        );
    }

}




