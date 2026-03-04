package frc.robot.Subsystem.Intake;

public interface IntakeIO {

    class IntakeIOInputs {
        public double  rightAppliedVolts = 0.0;
        public double  leftAppliedVolts  = 0.0;
        public boolean deployed          = false;
        public boolean highGear          = false;
        public boolean compressorRunning = false;
        public double  compressorCurrent = 0.0;
    }

    void updateInputs(IntakeIOInputs inputs);
    void setRollerSpeed(double percent);
    void deploy();
    void retract();
    void shiftHighGear();
    void shiftLowGear();
    void enableCompressor();
    void disableCompressor();
}