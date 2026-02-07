package frc.robot;

import edu.wpi.first.math.util.Units;

public final class Constants {
    public static class DriveConstants {
        // 左前 (FL)
        public static final int kFLDriveID = 11;
        public static final int kFLSteerID = 21;
        public static final int kFLencoderID = 22;

        // 右前 (FR)
        public static final int kFRDriveID = 13;
        public static final int kFRSteerID = 23;
        public static final int kFRencoderID = 24;

        // 左後 (BL)
        public static final int kBLDriveID = 15;
        public static final int kBLSteerID = 25;
        public static final int kBLencoderID = 26;

        // 右後 (BR)
        public static final int kBRDriveID = 17;
        public static final int kBRSteerID = 27;
        public static final int kBRencoderID = 28;

        // 輪距與軸距 
        public static final double kTrackWidth = Units.inchesToMeters(24);
        public static final double kWheelBase = Units.inchesToMeters(24);
    }
    // 預留 Intake
    public static class IntakeConstants {
        public static final int kRollerID = 31;
        public static final int kReleaseID = 32;
    }

    // 預留 Shooter 
    public static class ShooterConstants {
        public static final int kLeftMotorID = 41;
        public static final int kRightMotorID = 42;
    }
}