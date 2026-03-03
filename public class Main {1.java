public class Main {
    import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitUntilCommand;
import edu.wpi.first.wpilibj2.command.InstantCommand;

public class ShootSequenceCommand extends SequentialCommandGroup {
    public ShootSequenceCommand(ShooterSubsystem shooter, IndexerSubsystem indexer, IntakeSubsystem intake) {
        addCommands(
            // 1. Intake çalışsın (topu alsın)
            new RunIntakeCommand(intake, 0.8).withTimeout(2),

            // 2. Indexer çalışsın (topu shooter’a hazırlasın)
            new FeedIndexerCommand(indexer, 0.6).withTimeout(1),

            // 3. Shooter RPM’e çıksın
            new ShootCommand(shooter, 3000),

            // 4. Shooter hazır olana kadar bekle
            new WaitUntilCommand(() -> shooter.getCurrentRPM() > 2900),

            // 5. Indexer tekrar çalışsın (topu beslesin)
            new FeedIndexerCommand(indexer, 0.6).withTimeout(2),

            // 6. Motorları durdur
            new InstantCommand(() -> {
                shooter.stop();
                indexer.stop();
                intake.stop();
            })
        );
    }
}
}
