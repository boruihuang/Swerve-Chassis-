package frc.robot;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.commands.IntakeRollerCmd;

public class RobotContainer {
    private final DriveSubsystem m_drive = new DriveSubsystem();
    private final IntakeSubsystem m_intake = new IntakeSubsystem();
    private final CommandXboxController m_controller = new CommandXboxController(0);

    public RobotContainer() {
        configureBindings();
        m_drive.setDefaultCommand(new RunCommand(() -> m_drive.drive(
            -m_controller.getLeftY() * 2,
            -m_controller.getLeftX() * 2,
            -m_controller.getRightX() * 2
        ), m_drive));
    }

    private void configureBindings() {
        m_controller.rightBumper().whileTrue(
            Commands.runOnce(() -> m_intake.setTargetAngle(120))
            .andThen(new IntakeRollerCmd(m_intake, 0.7))
        );
        m_controller.x().onTrue(Commands.runOnce(() -> m_intake.setTargetAngle(0)));
    }
}