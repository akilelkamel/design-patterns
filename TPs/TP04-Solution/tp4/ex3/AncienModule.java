package tp4.ex3;

public class AncienModule {

    private final ILogger logger;

    public AncienModule(ILogger logger) {
        this.logger = logger;
    }

    public void executer() {
        logger.info("Démarrage du traitement.");
        logger.warning("Espace disque bientôt insuffisant.");
        logger.error("Échec du traitement.");
    }
}
