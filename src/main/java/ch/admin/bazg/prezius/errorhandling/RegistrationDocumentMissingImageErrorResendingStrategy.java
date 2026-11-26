package ch.admin.bazg.prezius.errorhandling;

import ch.admin.bit.jeap.errorhandling.domain.resend.strategy.ResendingStrategy;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.ErrorEventData;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.EventMessage;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.EventMetadata;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.Optional;

@Slf4j
@Component
public class RegistrationDocumentMissingImageErrorResendingStrategy implements ResendingStrategy {

    private static final int MAX_RETRIES = 90;

    public boolean isRegistrationDocumentMissingImageError(final EventMetadata errorEventMetadata, final ErrorEventData errorEventData) {
        return errorEventMetadata.getPublisher().getService().equals("prezius-document-service")
               && errorEventData.getStackTrace().contains("404 Not Found")
               && errorEventData.getStackTrace().contains("ShabRestApiAdapter");
    }

    @Override
    public Optional<ZonedDateTime> determineResend(final int errorCountForEvent,
                                                   final EventMetadata eventMetadata,
                                                   final EventMetadata errorEventMetadata,
                                                   final ErrorEventData errorEventData,
                                                   final EventMessage message) {
        if (errorCountForEvent < MAX_RETRIES) {
            final ZonedDateTime resendAt = ZonedDateTime.now().plus(Duration.ofDays(1));
            log.debug("Registration document creation - missing image error. Resend at {}", resendAt);
            return Optional.of(resendAt);
        } else {
            log.debug("Registration document creation - missing image error. Retries exceeded.");
            return Optional.empty();
        }
    }

}
