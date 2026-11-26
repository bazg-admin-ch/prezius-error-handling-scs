package ch.admin.bazg.prezius.errorhandling;

import ch.admin.bit.jeap.errorhandling.domain.resend.strategy.DefaultResendingStrategy;
import ch.admin.bit.jeap.errorhandling.domain.resend.strategy.ResendingStrategy;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.ErrorEventData;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.EventMessage;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.EventMetadata;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.util.Optional;

@Primary
@Component
@RequiredArgsConstructor
public class CompositeResendingStrategy implements ResendingStrategy {

    private final DefaultResendingStrategy defaultResendingStrategy;
    private final RegistrationDocumentMissingImageErrorResendingStrategy registrationDocumentMissingImageErrorResendingStrategy;

    @Override
    public Optional<ZonedDateTime> determineResend(final int errorCountForEvent,
                                                   final EventMetadata eventMetadata,
                                                   final EventMetadata errorEventMetadata,
                                                   final ErrorEventData errorEventData,
                                                   final EventMessage message) {
        if (registrationDocumentMissingImageErrorResendingStrategy.isRegistrationDocumentMissingImageError(errorEventMetadata, errorEventData)) {
            return registrationDocumentMissingImageErrorResendingStrategy.determineResend(errorCountForEvent, eventMetadata, errorEventMetadata, errorEventData, message);
        }
        return defaultResendingStrategy.determineResend(errorCountForEvent, eventMetadata, errorEventMetadata, errorEventData, message);
    }
}

