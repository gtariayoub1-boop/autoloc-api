package tn.esprit.autoloc.autolocapi.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * SRP : centralise la journalisation. Si le mécanisme de log change
 * (console, fichier, outil externe), seule cette classe est modifiée.
 */
@Service
public class JournalisationService {

    private static final Logger log = LoggerFactory.getLogger(JournalisationService.class);

    public void journaliser(String message) {
        log.info(message);
    }
}
