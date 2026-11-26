package ch.admin.bazg.prezius.errorhandling;

import ch.admin.bit.jeap.errorhandling.domain.resend.strategy.DefaultResendingStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CompositeResendingStrategyTest {

    @Mock
    DefaultResendingStrategy defaultResendingStrategy;
    @Mock
    RegistrationDocumentMissingImageErrorResendingStrategy registrationDocumentMissingImageErrorResendingStrategy;

    @InjectMocks
    CompositeResendingStrategy compositeResendingStrategy;

    @Test
    void determineResend_whenRegistrationDocumentCreationError_thenUseRegistrationDocumentCreationErrorResendStrategy() {
        // arrange
        when(registrationDocumentMissingImageErrorResendingStrategy.isRegistrationDocumentMissingImageError(any(), any())).thenReturn(true);

        // act
        compositeResendingStrategy.determineResend(3, mock(), mock(), mock(), mock());

        // verify
        verify(registrationDocumentMissingImageErrorResendingStrategy).determineResend(anyInt(), any(), any(), any(), any());
        verify(defaultResendingStrategy, never()).determineResend(anyInt(), any(), any(), any(), any());
    }

    @Test
    void determineResend_whenNotRegistrationDocumentCreationError_thenUseDefaultResendStrategy() {
        // arrange
        when(registrationDocumentMissingImageErrorResendingStrategy.isRegistrationDocumentMissingImageError(any(), any())).thenReturn(false);

        // act
        compositeResendingStrategy.determineResend(3, mock(), mock(), mock(), mock());

        // verify
        verify(registrationDocumentMissingImageErrorResendingStrategy, never()).determineResend(anyInt(), any(), any(), any(), any());
        verify(defaultResendingStrategy).determineResend(anyInt(), any(), any(), any(), any());
    }

}
