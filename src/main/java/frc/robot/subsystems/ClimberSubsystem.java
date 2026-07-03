package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ClimberSubsystem extends SubsystemBase {

    // Limit Switch Simülasyonu
    private boolean topLimitPressed = false;
    private boolean bottomLimitPressed = false;

    // Encoder Simülasyonu
    private int encoderPosition = 0;

    private static final int MAX_HEIGHT = 100;
    private static final int MIN_HEIGHT = 0;

    public ClimberSubsystem() {
    }

    public void climbUp() {

        if (topLimitPressed || encoderPosition >= MAX_HEIGHT) {
            System.out.println("Üst limite ulaşıldı.");
            stop();
            return;
        }

        encoderPosition++;

        System.out.println("Climber yukarı çıkıyor. Konum: " + encoderPosition);
    }

    public void climbDown() {

        if (bottomLimitPressed || encoderPosition <= MIN_HEIGHT) {
            System.out.println("Alt limite ulaşıldı.");
            stop();
            return;
        }

        encoderPosition--;

        System.out.println("Climber aşağı iniyor. Konum: " + encoderPosition);
    }

    public void stop() {
        System.out.println("Climber durdu.");
    }

    public void setTopLimit(boolean pressed) {
        topLimitPressed = pressed;
    }

    public void setBottomLimit(boolean pressed) {
        bottomLimitPressed = pressed;
    }

    @Override
    public void periodic() {
    }
}