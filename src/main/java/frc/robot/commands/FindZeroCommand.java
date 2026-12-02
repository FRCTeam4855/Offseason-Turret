package frc.robot.commands;

import frc.robot.Robot;
import frc.robot.RobotContainer;
import frc.robot.subsystems.TurretSubsystem;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;

public class FindZeroCommand extends Command {
  private final TurretSubsystem m_turretSubsystem;

  private boolean magnet;

  public FindZeroCommand(TurretSubsystem turretSubsystem) {
    m_turretSubsystem = turretSubsystem;
    addRequirements(m_turretSubsystem);
  }

  @Override
  public void initialize() {
    System.out.println("Finding Zero");
    m_turretSubsystem.spin(0.05);
  }

  @Override
  public void execute() {
    // Keep moving until the limit switch is triggered
    magnet = Robot.magnet;
    System.out.println("Magnet: " + magnet);
  }

  @Override
  public boolean isFinished() {
    if (magnet == false) {
      System.out.println("FOUND");
      m_turretSubsystem.spin(0);
      m_turretSubsystem.resetEncoder();
      return true;
    }
    return false;
  }

  @Override
  public void end(boolean interrupted) {

    if(!interrupted) {
      m_turretSubsystem.spin(0);
    }
  }

}
