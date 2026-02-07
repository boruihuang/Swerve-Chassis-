/*
package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.RelativeEncoder;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;

public class IntakeSubsystem extends SubsystemBase {
    private final SparkMax rollerMotor = new SparkMax(IntakeConstants.kRollerID, MotorType.kBrushless);//吸球滾輪馬達
    private final SparkMax releaseMotor = new SparkMax(IntakeConstants.kReleaseID, MotorType.kBrushless);//手臂馬達
    private final RelativeEncoder releaseEncoder = releaseMotor.getEncoder();//手臂編碼器，讀取手臂即時角度
    private final PIDController releasePID = new PIDController(0.01, 0, 0);// PID 控制器，只用很小的 P 項（0.01），目前沒有 I 和 D，所以動作會比較慢、溫和
    // 主要是為了避免手臂抖來抖去或太大力撞東西
    private double targetAngleDegrees = 0;

    public IntakeSubsystem() {
        releaseEncoder.setPosition(0);
    }

    @Override
    public void periodic() {
        double currentDegrees = releaseEncoder.getPosition() * (360.0 / 100.0);
        double output = releasePID.calculate(currentDegrees, targetAngleDegrees);
        releaseMotor.set(MathUtil.clamp(output, -0.4, 0.4));
    }

    public void setRollerSpeed(double speed) { rollerMotor.set(speed); }
    public void stopRoller() { rollerMotor.set(0); }
    public void setTargetAngle(double deg) { targetAngleDegrees = deg; }
}
    */