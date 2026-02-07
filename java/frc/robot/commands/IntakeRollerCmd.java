/*
package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeSubsystem;
//這是一個繼承自 Command 的類別
//進球/吸球機構的滾輪控制命令，當啟動時會以指定速度運轉滾輪，直到命令結束或被中斷為止。
public class IntakeRollerCmd extends Command {
    private final IntakeSubsystem intake;
    private final double speed;//滾輪的速度，正值表示吸球，負值表示吐球，通常範圍在 -1.0 到 1.0 之間。

    public IntakeRollerCmd(IntakeSubsystem intake, double speed) {
        this.intake = intake;
        this.speed = speed;
        addRequirements(intake);//通知Command Scheduler（排程器）這個命令需要使用intake子系統，
        //確保在執行此命令時不會與其他同樣需要intake子系統的命令發生衝突。
    }

    @Override
    public void initialize() { intake.setRollerSpeed(speed); }//當命令被啟動時，這個方法會被呼叫一次，將滾輪的速度設定為指定值。
    @Override
    public void end(boolean interrupted) { intake.stopRoller(); }//當命令結束或被中斷時，這個方法會被呼叫一次，將滾輪停止運轉。
    @Override
    public boolean isFinished() { return false; }//這個命令永遠不會自動結束，除非被其他命令中斷或手動取消。
}
    */