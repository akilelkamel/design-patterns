package tp4.ex3;

public interface IAdvancedLogger {

    public void log(int level, String message);

    public void writeToFile(String filePath);

    public void enableTimestamp(boolean enabled);
}
