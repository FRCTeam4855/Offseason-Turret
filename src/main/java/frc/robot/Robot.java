// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.RunCommand;
import frc.robot.commands.FindZeroCommand;

public class Robot extends TimedRobot {

  public final DigitalInput magnetSensor = new DigitalInput(0);

  private Command m_autonomousCommand;

  private final RobotContainer m_robotContainer;

  public static boolean magnet;

  private static double ogSpeed = 2500;

  private static double ogAngle = 0;

  public static double customSpeed;
  public static double customAngle;



  public Robot() {
    m_robotContainer = new RobotContainer();
  }

  @Override
  public void robotInit() {

    SmartDashboard.putNumber("Custom Flywheel Speed", ogSpeed);

    SmartDashboard.putNumber("Custom Turret Angle", ogAngle);

  }

  @Override
  public void robotPeriodic() {

    magnet = magnetSensor.get();

    SmartDashboard.putNumber("Turret Angle", m_robotContainer.m_turretSubsystem.getAngle());
    SmartDashboard.putNumber("Flywheel Speed", m_robotContainer.m_shooterSubsystem.getSpeed());

    customSpeed = SmartDashboard.getNumber("Custom Flywheel Speed", ogSpeed);
    customAngle = SmartDashboard.getNumber("Custom Turret Angle", ogAngle);

    if (magnet == false) {
      m_robotContainer.m_turretSubsystem.resetEncoder();
    }

    CommandScheduler.getInstance().run();

  }

  @Override
  public void disabledInit() {
  }

  @Override
  public void disabledPeriodic() {
  }

  @Override
  public void disabledExit() {
  }

  @Override
  public void autonomousInit() {
    m_autonomousCommand = m_robotContainer.getAutonomousCommand();

    if (m_autonomousCommand != null) {
      CommandScheduler.getInstance().schedule(m_autonomousCommand);
    }
  }

  @Override
  public void autonomousPeriodic() {
  }

  @Override
  public void autonomousExit() {
  }

  @Override
  public void teleopInit() {

    // Reset the turret to zero position at the start of teleop and make sure the feeder and launcher are stopped
    // new FindZeroCommand(m_robotContainer.m_turretSubsystem);
    new RunCommand(() -> m_robotContainer.m_feederSubsystem.set(0), m_robotContainer.m_feederSubsystem).schedule();
    new RunCommand(() -> m_robotContainer.m_shooterSubsystem.set(0), m_robotContainer.m_shooterSubsystem).schedule();

    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  @Override
  public void teleopPeriodic() {
  }

  @Override
  public void teleopExit() {
  }

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {
  }

  @Override
  public void testExit() {
  }
}
