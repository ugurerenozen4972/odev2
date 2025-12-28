package frc.robot.subsystems;

import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class mootorSubsytems extends SubsystemBase {
  TalonFX kraken = new TalonFX(10); 
  VoltageOut vOut = new VoltageOut(0);

  
  /** Creates a new krakenSubsytem. */
  public mootorSubsytems() {}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void setVoltage(double volts){
    kraken.setControl(vOut.withOutput(volts));
  }
}