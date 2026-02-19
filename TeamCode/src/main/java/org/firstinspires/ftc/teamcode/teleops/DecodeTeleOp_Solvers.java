package org.firstinspires.ftc.teamcode.teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.commands.DefaultDriveCommand;
import org.firstinspires.ftc.teamcode.subsystems.DrivetrainSubsystem;

@TeleOp(name = "Decode TeleOp (SolversLib)")
public class DecodeTeleOp_Solvers extends CommandOpMode {

    private DrivetrainSubsystem drivetrain;
    private GamepadEx driver;

    // Keep your existing behavior
    private double cSpeed = 1.0;      // dpad up/down
    private double direction = 1.0;   // left stick button flips

    @Override
    public void initialize() {
        drivetrain = new DrivetrainSubsystem(hardwareMap);
        driver = new GamepadEx(gamepad1);

        // Default drive command (runs continuously). :contentReference[oaicite:7]{index=7}
        drivetrain.setDefaultCommand(new DefaultDriveCommand(
                drivetrain,
                () -> driver.getLeftX(),      // strafe
                () -> -driver.getLeftY(),     // forward (invert so push up = forward)
                () -> driver.getRightX(),     // turn (old code used right_stick_x)
                () -> cSpeed,
                () -> direction,
                0.05                          // deadband
        ));

        // Flip direction (your old: left_stick_button + sleep(200))
        driver.getGamepadButton(GamepadKeys.Button.LEFT_STICK_BUTTON)
                .whenPressed(new InstantCommand(() -> direction *= -1.0));

        // Speed presets (your old: dpad_up -> 1, dpad_down -> 0.5)
        driver.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(new InstantCommand(() -> cSpeed = 1.0));

        driver.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(new InstantCommand(() -> cSpeed = 0.5));
    }
}
