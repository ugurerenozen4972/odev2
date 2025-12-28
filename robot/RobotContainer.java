// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.mootorSubsytems;

public class RobotContainer {

   mootorSubsytems mootorSubsytems = new mootorSubsytems();

  public RobotContainer() {
    // Configure the trigger bindings
    configureBidings();
  }

  private void configureBidings() {}

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */

  public Command getAutonomousCommand() {

    return null;
  }
}