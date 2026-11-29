package tp4.ex3;

public class MainLogger {

    public static void main(String[] args) {
        IAdvancedLogger nouvelleBibliotheque
                = new AdvancedLoggerImpl();

        ILogger logger = new LoggerAdapter(
                nouvelleBibliotheque,
                true,
                "application.log"
        );

        // L'ancien module continue à utiliser son interface habituelle.
        AncienModule module = new AncienModule(logger);
        module.executer();

        // Un nouveau module peut utiliser directement l'API avancée.
        nouvelleBibliotheque.log(
                AdvancedLoggerConstants.INFO,
                "Message émis directement par un nouveau module."
        );
    }
}
