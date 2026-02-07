package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.hardware.CANcoder;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.math.controller.PIDController;

public class SwerveModule {
    private final TalonFX driveMotor;
    private final TalonFX steerMotor;
    private final CANcoder absoluteEncoder;
    
    // 將 P 值稍微調高一點點（0.5 改為 1.0），確保有足夠力量推動轉向
    private final PIDController steerPID = new PIDController(1.0, 0, 0);

    public SwerveModule(int driveID, int steerID, int encoderID) {
        driveMotor = new TalonFX(driveID);
        steerMotor = new TalonFX(steerID);
        absoluteEncoder = new CANcoder(encoderID);
        
        // 設定 PID 連續範圍，這對於圓形的旋轉非常重要
        steerPID.enableContinuousInput(-Math.PI, Math.PI);
    }

    public void setDesiredState(SwerveModuleState state) {
        // 【修正 1】單位轉換：CANcoder 預設是 Rotations (0~1)，需轉換為 Radians (-PI ~ PI)
        double currentAngleRadians = absoluteEncoder.getAbsolutePosition().getValueAsDouble() * 2.0 * Math.PI;
        
        // 【修正 2】優化轉向：使用 WPILib 內建功能，防止輪子旋轉超過 90 度
        // 它會自動判斷「直接轉過去」比較快，還是「反轉馬達並轉向反面」比較快
        SwerveModuleState optimizedState = SwerveModuleState.optimize(state, new Rotation2d(currentAngleRadians));

        // 計算 PID 輸出（計算結果為 -1.0 ~ 1.0 的百分比）
        double steerOutput = steerPID.calculate(currentAngleRadians, optimizedState.angle.getRadians());
        
        // 設定馬達輸出
        // 驅動馬達：將速度除以 5.0 (假設極速為 5m/s) 轉為百分比
        driveMotor.set(optimizedState.speedMetersPerSecond / 5.0);
        
        // 轉向馬達：輸出 PID 計算結果
        steerMotor.set(steerOutput);
    }
}