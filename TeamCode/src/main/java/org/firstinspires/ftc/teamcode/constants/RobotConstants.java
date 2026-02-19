package org.firstinspires.ftc.teamcode.constants;

public class RobotConstants {
    //example rpm values for flywheel shooter from different shooting zones
    public static final double CLOSE_RPM = 4200;
    public static final double MID_RPM = 4700;
    public static final double FAR_RPM = 5200;

    //will discard small joystick values; prevents small twitches and drift
    public static final double DRIVE_DEADBAND = 0.05;
}
