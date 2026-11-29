package tp4.ex3;

public class AdvancedLoggerImpl implements IAdvancedLogger {

    @Override
    public void log(int level, String message) {
        String niveau;
        switch (level) {
            case AdvancedLoggerConstants.INFO:
                niveau = "INFO";
                break;
            case AdvancedLoggerConstants.WARNING:
                niveau = "WARNING";
                break;
            case AdvancedLoggerConstants.ERROR:
                niveau = "ERROR";
                break;
            default:
                niveau = "UNKNOWN";
        }
        System.out.println("[" + niveau + "] " + message);
    }

    @Override
    public void writeToFile(String filePath) {
        System.out.println("Journaux enregistrés dans : " + filePath);
    }

    @Override
    public void enableTimestamp(boolean enabled) {
        System.out.println("Horodatage activé : " + enabled);
    }
}
