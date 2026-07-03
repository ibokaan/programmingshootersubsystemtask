package frc.robot;

import frc.robot.Constants.OperatorConstants;

import frc.robot.commands.ClimbDownCommand;
import frc.robot.commands.ClimberCommand;
import frc.robot.commands.IntakeCommand;
import frc.robot.commands.OuttakeCommand;
import frc.robot.commands.ShootCommand;

import frc.robot.subsystems.ClimberSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.ShooterSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class RobotContainer {

  // Subsystems
  private final ShooterSubsystem m_shooterSubsystem = new ShooterSubsystem();
  private final IntakeSubsystem m_intakeSubsystem = new IntakeSubsystem();
  private final ClimberSubsystem m_climberSubsystem = new ClimberSubsystem();

  // Controller
  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  // Commands
  private final ShootCommand shootCommand =
      new ShootCommand(m_shooterSubsystem);

  private final IntakeCommand intakeCommand =
      new IntakeCommand(m_intakeSubsystem);

  private final OuttakeCommand outtakeCommand =
      new OuttakeCommand(m_intakeSubsystem);

  private final ClimberCommand climberCommand =
      new ClimberCommand(m_climberSubsystem);

  private final ClimbDownCommand climbDownCommand =
      new ClimbDownCommand(m_climberSubsystem);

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

    // Climber Up
    m_driverController.y()
        .whileTrue(climberCommand);

    // Climber Down
    m_driverController.leftBumper()
        .whileTrue(climbDownCommand);
  }

  public Command getAutonomousCommand() {
    return null;
  }
}