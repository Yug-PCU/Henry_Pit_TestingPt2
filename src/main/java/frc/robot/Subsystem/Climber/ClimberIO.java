package frc.robot.Subsystem.Climber;

public interface ClimberIO {

    class ClimberIOInputs {
        public double  rightAppliedVolts = 0.0;
        public double  leftAppliedVolts  = 0.0;
        public boolean hookEngaged       = false;
    }

    void updateInputs(ClimberIOInputs inputs);
    void setWinchSpeed(double percent);
    void engageHook();
    void releaseHook();
}