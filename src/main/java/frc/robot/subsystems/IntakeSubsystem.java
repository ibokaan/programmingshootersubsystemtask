package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {

    // gerçek robotta buraya motor eklersin
    // private final CANSparkMax motor = new CANSparkMax(id, MotorType.kBrushless);

    public IntakeSubsystem() {}

    public void intake() {
        // motor.set(1.0);
        System.out.println("Intake: obje alınıyor");
    }

    public void outtake() {
        // motor.set(-1.0);
        System.out.println("Intake: obje bırakılıyor");
    }

    public void stop() {
        // motor.stopMotor();
        System.out.println("Intake: durdu");
    }

    @Override
    public void periodic() {}
}