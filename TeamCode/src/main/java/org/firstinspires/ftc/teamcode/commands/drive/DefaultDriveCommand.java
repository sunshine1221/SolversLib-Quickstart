package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.subsystems.DrivetrainSubsystem;

import java.util.function.DoubleSupplier;

public class DefaultDriveCommand extends CommandBase {

    private final DrivetrainSubsystem dt;

    private final DoubleSupplier strafe;
    private final DoubleSupplier forward;
    private final DoubleSupplier turn;

    private final DoubleSupplier speedScale;   // 1.0 or 0.5
    private final DoubleSupplier direction;    // 1.0 or -1.0

    private final double deadband;

    public DefaultDriveCommand(
            DrivetrainSubsystem dt,
            DoubleSupplier strafe,
            DoubleSupplier forward,
            DoubleSupplier turn,
            DoubleSupplier speedScale,
            DoubleSupplier direction,
            double deadband
    ) {
        this.dt = dt;
        this.strafe = strafe;
        this.forward = forward;
        this.turn = turn;
        this.speedScale = speedScale;
        this.direction = direction;
        this.deadband = deadband;

        addRequirements(dt);
    }

    @Override
    public void execute() {
        double x = applyDeadband(strafe.getAsDouble(), deadband);
        double y = applyDeadband(forward.getAsDouble(), deadband);
        double r = applyDeadband(turn.getAsDouble(), deadband);

        double scale = speedScale.getAsDouble();
        double dir = direction.getAsDouble();

        dt.driveRobotCentric(
                x * scale * dir,
                y * scale * dir,
                r * scale
        );
    }

    @Override
    public void end(boolean interrupted) {
        dt.stop();
    }

    private static double applyDeadband(double v, double db) {
        return (Math.abs(v) < db) ? 0.0 : v;
    }
}
