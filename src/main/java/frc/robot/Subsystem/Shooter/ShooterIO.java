package frc.robot.Subsystem.Shooter;

public interface ShooterIO {

    class ShooterIOInputs {
        public double  velocityRPM        = 0.0;
        public double  leaderAppliedVolts = 0.0;
        public double  leaderCurrentAmps  = 0.0;
        public double  leaderTempCelsius  = 0.0;
        public boolean hoodUp             = false;
    }

    void updateInputs(ShooterIOInputs inputs);
    void setPercent(double percent);
    void setVelocityRPM(double targetRPM);
    void hoodUp();
    void hoodDown();
}