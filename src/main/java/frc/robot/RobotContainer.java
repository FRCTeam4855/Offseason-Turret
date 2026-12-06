// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.util.Set;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.Constants.OperatorConstants;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.RPM;

import frc.robot.subsystems.TurretSubsystem;
import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.FeederSubsystem;
import frc.robot.commands.FindZeroCommand;

public class RobotContainer {

  // Subsystems
  public final TurretSubsystem m_turretSubsystem;
  public final ShooterSubsystem m_shooterSubsystem;
  public final FeederSubsystem m_feederSubsystem;

  // Operator Controller
  private final GenericHID m_controller = new GenericHID(OperatorConstants.kOperatorControllerPort);

  public RobotContainer() {
    m_turretSubsystem = new TurretSubsystem();
    m_shooterSubsystem = new ShooterSubsystem();
    m_feederSubsystem = new FeederSubsystem();
    configureBindings();

    // Default Commands
    m_shooterSubsystem.setDefaultCommand(new RunCommand(
        () -> m_shooterSubsystem.set(0), m_shooterSubsystem));

    m_feederSubsystem.setDefaultCommand(new RunCommand(
        () -> m_feederSubsystem.set(0), m_feederSubsystem));
  }

  private void configureBindings() {

    // Turret Commands
    new JoystickButton(m_controller, 1).onTrue(m_turretSubsystem.runTo(Degrees.of(90), Degrees.of(2)));
    new JoystickButton(m_controller, 2).onTrue(m_turretSubsystem.runTo(Degrees.of(180), Degrees.of(2)));
    new JoystickButton(m_controller, 3).onTrue(m_turretSubsystem.runTo(Degrees.of(-90), Degrees.of(2)));
    new JoystickButton(m_controller, 4).onTrue(m_turretSubsystem.runTo(Degrees.of(-180), Degrees.of(2)));
    new JoystickButton(m_controller, 5).onTrue(m_turretSubsystem.runTo(Degrees.of(0), Degrees.of(2)));
    new JoystickButton(m_controller, 18).onTrue(new FindZeroCommand(m_turretSubsystem));
    new JoystickButton(m_controller, 15).onTrue(Commands.defer(
        () -> m_turretSubsystem.runTo(Degrees.of(Robot.customAngle), Degrees.of(2)), Set.of(m_turretSubsystem)));
        
    // Launcher Commands
    new JoystickButton(m_controller, 21).onTrue(m_shooterSubsystem.run(RPM.of(1250)));
    new JoystickButton(m_controller, 22).onTrue(m_shooterSubsystem.run(RPM.of(0)));
    new JoystickButton(m_controller, 19).onTrue(m_shooterSubsystem.run(RPM.of(2500)));
    new JoystickButton(m_controller, 20).onTrue(m_shooterSubsystem.run(RPM.of(2750)));
    new JoystickButton(m_controller, 14).onTrue(Commands.defer(
        () -> m_shooterSubsystem.run(RPM.of(Robot.customSpeed)), Set.of(m_shooterSubsystem)));

    // Feeder Commands
    new JoystickButton(m_controller, 13).whileTrue(m_feederSubsystem.run(RPM.of(1500)));
    new JoystickButton(m_controller, 13).whileFalse(m_feederSubsystem.run(RPM.of(0)));
  }

  public Command getAutonomousCommand() {
    return null;
  }
}
