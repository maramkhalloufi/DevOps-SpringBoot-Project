package tn.esprit.asi.autoloc.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoggingTest {

    @Mock
    private JoinPoint joinPoint;

    @Mock
    private Signature signature;

    private final Logging logging = new Logging();

    @Test
    void logMethodEntry_litLeNomDeLaMethode() {
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.getName()).thenReturn("ajouterReservation");

        assertDoesNotThrow(() -> logging.logMethodEntry(joinPoint));

        verify(signature).getName();
    }

    @Test
    void logMethodExit_litLeNomDeLaMethode() {
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.getName()).thenReturn("supprimerReservation");

        assertDoesNotThrow(() -> logging.logMethodExit(joinPoint));

        verify(signature).getName();
    }
}