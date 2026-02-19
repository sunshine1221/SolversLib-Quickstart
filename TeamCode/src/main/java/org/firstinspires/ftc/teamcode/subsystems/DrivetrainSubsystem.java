package org.firstinspires.ftc.teamcode.subsystems;

import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.drivebase.MecanumDrive;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class DrivetrainSubsystem extends SubsystemBase {

    private final Motor fl, fr, bl, br;
    private final MecanumDrive drive;

    public DrivetrainSubsystem(HardwareMap hw) {
        // Motor names match current TeleOp:
        // fr, fl, br, bl
        fl = new Motor(hw, "fl");
        fr = new Motor(hw, "fr");
        bl = new Motor(hw, "bl");
        br = new Motor(hw, "br");

        // Current code reverses BOTH back motors:
        // br.setDirection(REVERSE); bl.setDirection(REVERSE);
        // In SolversLib motors wrapper, use setInverted(true).
        bl.setInverted(true);
        br.setInverted(true);

        // SolversLib mecanum expects the order: frontLeft, frontRight, backLeft, backRight.
        drive = new MecanumDrive(fl, fr, bl, br);
    }

    /**
     * Robot-centric drive: strafe (+ right), forward (+ forward), turn (+ CCW)
     */
    public void driveRobotCentric(double strafe, double forward, double turn) {
        drive.driveRobotCentric(strafe, forward, turn);
    }

    public void stop() {
        drive.stop(); // drivebase stop()
    }
}
