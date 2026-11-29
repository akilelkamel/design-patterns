package tp4.ex3;

public class LoggerAdapter implements ILogger {

    private final IAdvancedLogger adaptee;

    public LoggerAdapter(IAdvancedLogger adaptee,
            boolean timestampEnabled,
            String filePath) {
        this.adaptee = adaptee;

        // Configuration des fonctionnalités propres à la nouvelle API.
        this.adaptee.enableTimestamp(timestampEnabled);

        if (filePath != null && !filePath.isEmpty()) {
            this.adaptee.writeToFile(filePath);
        }
    }

    @Override
    public void info(String message) {
        adaptee.log(AdvancedLoggerConstants.INFO, message);
    }

    @Override
    public void warning(String message) {
        adaptee.log(AdvancedLoggerConstants.WARNING, message);
    }

    @Override
    public void error(String message) {
        adaptee.log(AdvancedLoggerConstants.ERROR, message);
    }
}
