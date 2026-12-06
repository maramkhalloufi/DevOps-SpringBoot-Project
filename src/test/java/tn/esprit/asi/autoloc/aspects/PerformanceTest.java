package tn.esprit.asi.autoloc.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class PerformanceTest {

    @Mock
    private ProceedingJoinPoint pjp;

    private final Performance performance = new Performance();

    @Test
    void performance_executeLaMethodeCiblee() throws Throwable {
        assertDoesNotThrow(() -> performance.performance(pjp));

        verify(pjp).proceed();
    }
}