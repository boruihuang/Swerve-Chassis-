package frc.robot.subsystems;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;

public class DriveSubsystem extends SubsystemBase {//繼承 SubsystemBase 才能被加入到 RobotContainer 裡面並被 Command 使用。
    private final SwerveModule m_frontLeft = new SwerveModule(DriveConstants.kFLDriveID, DriveConstants.kFLSteerID, DriveConstants.kFLencoderID);
    private final SwerveModule m_frontRight = new SwerveModule(DriveConstants.kFRDriveID, DriveConstants.kFRSteerID, DriveConstants.kFRencoderID);
    private final SwerveModule m_backLeft = new SwerveModule(DriveConstants.kBLDriveID, DriveConstants.kBLSteerID, DriveConstants.kBLencoderID);
    private final SwerveModule m_backRight = new SwerveModule(DriveConstants.kBRDriveID, DriveConstants.kBRSteerID, DriveConstants.kBRencoderID);
//分別代表機器人的四個角落的模組
    private final SwerveDriveKinematics m_kinematics = new SwerveDriveKinematics(
        new Translation2d(DriveConstants.kWheelBase / 2, DriveConstants.kTrackWidth / 2),//前左 x正y正
        new Translation2d(DriveConstants.kWheelBase / 2, -DriveConstants.kTrackWidth / 2),//前右 x正y負
        new Translation2d(-DriveConstants.kWheelBase / 2, DriveConstants.kTrackWidth / 2),//後左 x負y正
        new Translation2d(-DriveConstants.kWheelBase / 2, -DriveConstants.kTrackWidth / 2)//後右 x負y負
    );

    public void drive(double xSpeed, double ySpeed, double rot) {//Joystick呼叫的主要函式
        SwerveModuleState[] states = m_kinematics.toSwerveModuleStates(new ChassisSpeeds(xSpeed, ySpeed, rot));/*先把三個速度包成一個 ChassisSpeeds 物件
→ 代表機器人整體想要的運動（vx, vy, ω）*/
        m_frontLeft.setDesiredState(states[0]);//前左
        m_frontRight.setDesiredState(states[1]);//前右
        m_backLeft.setDesiredState(states[2]);//後左
        m_backRight.setDesiredState(states[3]);//後右
    }
}