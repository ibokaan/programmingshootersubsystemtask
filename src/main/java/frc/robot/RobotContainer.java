package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.IntakeCommand;
import frc.robot.commands.OuttakeCommand;
import frc.robot.commands.ShootCommand;

import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.IntakeSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class RobotContainer {

  private final ShooterSubsystem m_shooterSubsystem = new ShooterSubsystem();
  private final IntakeSubsystem m_intakeSubsystem = new IntakeSubsystem();

  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  
  private final ShootCommand shootCommand =
      new ShootCommand(m_shooterSubsystem);

  private final IntakeCommand intakeCommand =
      new IntakeCommand(m_intakeSubsystem);

  private final OuttakeCommand outtakeCommand =
      new OuttakeCommand(m_intakeSubsystem);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {

    // Shooter
    m_driverController.b()
        .whileTrue(shootCommand);

    // Intake
    m_driverController.a()
        .whileTrue(intakeCommand);

    // Outtake
    m_driverController.x()
        .whileTrue(outtakeCommand);
  }

  public Command getAutonomousCommand() {
    return null; 
  }
}