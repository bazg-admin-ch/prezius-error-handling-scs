package ch.admin.bazg.prezius.errorhandling;


import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.ErrorEventData;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.EventMetadata;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.EventPublisher;
import ch.admin.bit.jeap.errorhandling.infrastructure.persistence.EventType;
import lombok.Cleanup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class RegistrationDocumentMissingImageErrorResendingStrategyTest {

    @InjectMocks
    RegistrationDocumentMissingImageErrorResendingStrategy resendingStrategyUnderTest;

    @Test
    void isRegistrationDocumentMissingImageError_whenRegistrationMissingImageError_thenReturnTrue() {
        final EventMetadata mockedErrorEventMetadata = EventMetadata.builder()
                                                                    .id("whatever")
                                                                    .idempotenceId("whatever")
                                                                    .created(ZonedDateTime.now())
                                                                    .type(EventType.builder()
                                                                                   .name("whatever")
                                                                                   .version("v12347")
                                                                                   .build())
                                                                    .publisher(EventPublisher.builder()
                                                                                             .service("prezius-document-service")
                                                                                             .system("PREZIUS")
                                                                                             .build())
                                                                    .build();
        final ErrorEventData mockedErrorEventData = ErrorEventData.builder()
                                                                  .code("whatever")
                                                                  .temporality(ErrorEventData.Temporality.TEMPORARY)
                                                                  .message("whatever")
                                                                  .stackTrace("""
                                                                                      ch.admin.bazg.prezius.common.exceptions.MessageProcessingException: 404 Not Found: "<!DOCTYPE HTML PUBLIC "-//IETF//DTD HTML 2.0//EN"><EOL><html><head><EOL><title>404 Not Found</title><EOL></head><body><EOL><h1>Not Found</h1><EOL><p>The requested URL was not found on this server.</p><EOL></body></html><EOL>"
                                                                                      	at ch.admin.bazg.prezius.common.kafka.consumer.PreziusMessageConsumer.throwMessageProcessingException(PreziusMessageConsumer.java:50)
                                                                                      	at ch.admin.bazg.prezius.common.kafka.consumer.PreziusMessageConsumer.consumeWithErrorHandling(PreziusMessageConsumer.java:41)
                                                                                      	at ch.admin.bazg.prezius.document.adapter.in.kafka.KafkaEventConsumer.consume(KafkaEventConsumer.java:57)
                                                                                      	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
                                                                                      	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
                                                                                      	at org.springframework.messaging.handler.invocation.InvocableHandlerMethod.doInvoke(InvocableHandlerMethod.java:169)
                                                                                      	at org.springframework.kafka.listener.adapter.KotlinAwareInvocableHandlerMethod.doInvoke(KotlinAwareInvocableHandlerMethod.java:45)
                                                                                      	at org.springframework.messaging.handler.invocation.InvocableHandlerMethod.invoke(InvocableHandlerMethod.java:119)
                                                                                      	at org.springframework.kafka.listener.adapter.HandlerAdapter.invoke(HandlerAdapter.java:78)
                                                                                      	at org.springframework.kafka.listener.adapter.MessagingMessageListenerAdapter.invokeHandler(MessagingMessageListenerAdapter.java:475)
                                                                                      	at org.springframework.kafka.listener.adapter.MessagingMessageListenerAdapter.invoke(MessagingMessageListenerAdapter.java:421)
                                                                                      	at org.springframework.kafka.listener.adapter.RecordMessagingMessageListenerAdapter.onMessage(RecordMessagingMessageListenerAdapter.java:85)
                                                                                      	at org.springframework.kafka.listener.adapter.RecordMessagingMessageListenerAdapter.onMessage(RecordMessagingMessageListenerAdapter.java:50)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.doInvokeOnMessage(KafkaMessageListenerContainer.java:2887)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.invokeOnMessage(KafkaMessageListenerContainer.java:2865)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.doInvokeRecordListener(KafkaMessageListenerContainer.java:2777)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.doInvokeWithRecords(KafkaMessageListenerContainer.java:2614)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.invokeRecordListener(KafkaMessageListenerContainer.java:2503)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.invokeListener(KafkaMessageListenerContainer.java:2152)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.invokeIfHaveRecords(KafkaMessageListenerContainer.java:1528)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.pollAndInvoke(KafkaMessageListenerContainer.java:1466)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.run(KafkaMessageListenerContainer.java:1335)
                                                                                      	at java.base/java.util.concurrent.CompletableFuture$AsyncRun.run(CompletableFuture.java:1804)
                                                                                      	at java.base/java.lang.Thread.run(Thread.java:1583)
                                                                                      Caused by: org.springframework.web.client.HttpClientErrorException$NotFound: 404 Not Found: "<!DOCTYPE HTML PUBLIC "-//IETF//DTD HTML 2.0//EN"><EOL><html><head><EOL><title>404 Not Found</title><EOL></head><body><EOL><h1>Not Found</h1><EOL><p>The requested URL was not found on this server.</p><EOL></body></html><EOL>"
                                                                                      	at org.springframework.web.client.HttpClientErrorException.create(HttpClientErrorException.java:112)
                                                                                      	at org.springframework.web.client.StatusHandler.lambda$defaultHandler$3(StatusHandler.java:86)
                                                                                      	at org.springframework.web.client.StatusHandler.handle(StatusHandler.java:146)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.applyStatusHandlers(DefaultRestClient.java:831)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.lambda$readBody$4(DefaultRestClient.java:820)
                                                                                      	at org.springframework.web.client.DefaultRestClient.readWithMessageConverters(DefaultRestClient.java:216)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.readBody(DefaultRestClient.java:819)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.lambda$body$0(DefaultRestClient.java:750)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultRequestBodyUriSpec.exchangeInternal(DefaultRestClient.java:579)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultRequestBodyUriSpec.exchange(DefaultRestClient.java:533)
                                                                                      	at org.springframework.web.client.RestClient$RequestHeadersSpec.exchange(RestClient.java:680)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.executeAndExtract(DefaultRestClient.java:814)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.body(DefaultRestClient.java:750)
                                                                                      	at ch.admin.bazg.prezius.document.adapter.out.rest.shab.ShabRestApiAdapter.downloadImageAsBase64Bytes(ShabRestApiAdapter.java:24)
                                                                                      	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
                                                                                      	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
                                                                                      	at org.springframework.aop.support.AopUtils.invokeJoinpointUsingReflection(AopUtils.java:359)
                                                                                      	at org.springframework.aop.framework.ReflectiveMethodInvocation.invokeJoinpoint(ReflectiveMethodInvocation.java:196)
                                                                                      	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:163)
                                                                                      	at org.springframework.retry.interceptor.RetryOperationsInterceptor$1.doWithRetry(RetryOperationsInterceptor.java:114)
                                                                                      	at org.springframework.retry.support.RetryTemplate.doExecute(RetryTemplate.java:357)
                                                                                      	at org.springframework.retry.support.RetryTemplate.execute(RetryTemplate.java:246)
                                                                                      	at org.springframework.retry.interceptor.RetryOperationsInterceptor.invoke(RetryOperationsInterceptor.java:135)
                                                                                      	at org.springframework.retry.annotation.AnnotationAwareRetryOperationsInterceptor.invoke(AnnotationAwareRetryOperationsInterceptor.java:162)
                                                                                      	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:184)
                                                                                      	at org.springframework.aop.framework.CglibAopProxy$DynamicAdvisedInterceptor.intercept(CglibAopProxy.java:728)
                                                                                      	at ch.admin.bazg.prezius.document.adapter.out.rest.shab.ShabRestApiAdapter$$SpringCGLIB$$0.downloadImageAsBase64Bytes(<generated>)
                                                                                      	at ch.admin.bazg.prezius.document.application.implementation.createregistrationdocument.CreateRegistrationDocumentHandler.process(CreateRegistrationDocumentHandler.java:32)
                                                                                      	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
                                                                                      	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
                                                                                      	at org.springframework.aop.support.AopUtils.invokeJoinpointUsingReflection(AopUtils.java:359)
                                                                                      	at org.sprin...
                                                                                      """)
                                                                  .build();
        assertThat(resendingStrategyUnderTest.isRegistrationDocumentMissingImageError(mockedErrorEventMetadata, mockedErrorEventData)).isTrue();

    }

    @Test
    void isRegistrationDocumentMissingImageError_whenPublisherNotPreziusDocumentService_thenReturnFalse() {
        final EventMetadata mockedErrorEventMetadata = EventMetadata.builder()
                                                                    .id("whatever")
                                                                    .idempotenceId("whatever")
                                                                    .created(ZonedDateTime.now())
                                                                    .type(EventType.builder()
                                                                                   .name("whatever")
                                                                                   .version("v12347")
                                                                                   .build())
                                                                    .publisher(EventPublisher.builder()
                                                                                             .service("whatever-whatever-service")
                                                                                             .system("WHATEVER")
                                                                                             .build())
                                                                    .build();
        final ErrorEventData mockedErrorEventData = ErrorEventData.builder()
                                                                  .code("whatever")
                                                                  .temporality(ErrorEventData.Temporality.TEMPORARY)
                                                                  .message("whatever")
                                                                  .stackTrace("""
                                                                                      ch.admin.bazg.prezius.common.exceptions.MessageProcessingException: 404 Not Found: "<!DOCTYPE HTML PUBLIC "-//IETF//DTD HTML 2.0//EN"><EOL><html><head><EOL><title>404 Not Found</title><EOL></head><body><EOL><h1>Not Found</h1><EOL><p>The requested URL was not found on this server.</p><EOL></body></html><EOL>"
                                                                                      	at ch.admin.bazg.prezius.common.kafka.consumer.PreziusMessageConsumer.throwMessageProcessingException(PreziusMessageConsumer.java:50)
                                                                                      	at ch.admin.bazg.prezius.common.kafka.consumer.PreziusMessageConsumer.consumeWithErrorHandling(PreziusMessageConsumer.java:41)
                                                                                      	at ch.admin.bazg.prezius.document.adapter.in.kafka.KafkaEventConsumer.consume(KafkaEventConsumer.java:57)
                                                                                      	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
                                                                                      	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
                                                                                      	at org.springframework.messaging.handler.invocation.InvocableHandlerMethod.doInvoke(InvocableHandlerMethod.java:169)
                                                                                      	at org.springframework.kafka.listener.adapter.KotlinAwareInvocableHandlerMethod.doInvoke(KotlinAwareInvocableHandlerMethod.java:45)
                                                                                      	at org.springframework.messaging.handler.invocation.InvocableHandlerMethod.invoke(InvocableHandlerMethod.java:119)
                                                                                      	at org.springframework.kafka.listener.adapter.HandlerAdapter.invoke(HandlerAdapter.java:78)
                                                                                      	at org.springframework.kafka.listener.adapter.MessagingMessageListenerAdapter.invokeHandler(MessagingMessageListenerAdapter.java:475)
                                                                                      	at org.springframework.kafka.listener.adapter.MessagingMessageListenerAdapter.invoke(MessagingMessageListenerAdapter.java:421)
                                                                                      	at org.springframework.kafka.listener.adapter.RecordMessagingMessageListenerAdapter.onMessage(RecordMessagingMessageListenerAdapter.java:85)
                                                                                      	at org.springframework.kafka.listener.adapter.RecordMessagingMessageListenerAdapter.onMessage(RecordMessagingMessageListenerAdapter.java:50)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.doInvokeOnMessage(KafkaMessageListenerContainer.java:2887)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.invokeOnMessage(KafkaMessageListenerContainer.java:2865)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.doInvokeRecordListener(KafkaMessageListenerContainer.java:2777)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.doInvokeWithRecords(KafkaMessageListenerContainer.java:2614)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.invokeRecordListener(KafkaMessageListenerContainer.java:2503)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.invokeListener(KafkaMessageListenerContainer.java:2152)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.invokeIfHaveRecords(KafkaMessageListenerContainer.java:1528)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.pollAndInvoke(KafkaMessageListenerContainer.java:1466)
                                                                                      	at org.springframework.kafka.listener.KafkaMessageListenerContainer$ListenerConsumer.run(KafkaMessageListenerContainer.java:1335)
                                                                                      	at java.base/java.util.concurrent.CompletableFuture$AsyncRun.run(CompletableFuture.java:1804)
                                                                                      	at java.base/java.lang.Thread.run(Thread.java:1583)
                                                                                      Caused by: org.springframework.web.client.HttpClientErrorException$NotFound: 404 Not Found: "<!DOCTYPE HTML PUBLIC "-//IETF//DTD HTML 2.0//EN"><EOL><html><head><EOL><title>404 Not Found</title><EOL></head><body><EOL><h1>Not Found</h1><EOL><p>The requested URL was not found on this server.</p><EOL></body></html><EOL>"
                                                                                      	at org.springframework.web.client.HttpClientErrorException.create(HttpClientErrorException.java:112)
                                                                                      	at org.springframework.web.client.StatusHandler.lambda$defaultHandler$3(StatusHandler.java:86)
                                                                                      	at org.springframework.web.client.StatusHandler.handle(StatusHandler.java:146)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.applyStatusHandlers(DefaultRestClient.java:831)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.lambda$readBody$4(DefaultRestClient.java:820)
                                                                                      	at org.springframework.web.client.DefaultRestClient.readWithMessageConverters(DefaultRestClient.java:216)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.readBody(DefaultRestClient.java:819)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.lambda$body$0(DefaultRestClient.java:750)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultRequestBodyUriSpec.exchangeInternal(DefaultRestClient.java:579)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultRequestBodyUriSpec.exchange(DefaultRestClient.java:533)
                                                                                      	at org.springframework.web.client.RestClient$RequestHeadersSpec.exchange(RestClient.java:680)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.executeAndExtract(DefaultRestClient.java:814)
                                                                                      	at org.springframework.web.client.DefaultRestClient$DefaultResponseSpec.body(DefaultRestClient.java:750)
                                                                                      	at ch.admin.bazg.prezius.document.adapter.out.rest.shab.ShabRestApiAdapter.downloadImageAsBase64Bytes(ShabRestApiAdapter.java:24)
                                                                                      	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
                                                                                      	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
                                                                                      	at org.springframework.aop.support.AopUtils.invokeJoinpointUsingReflection(AopUtils.java:359)
                                                                                      	at org.springframework.aop.framework.ReflectiveMethodInvocation.invokeJoinpoint(ReflectiveMethodInvocation.java:196)
                                                                                      	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:163)
                                                                                      	at org.springframework.retry.interceptor.RetryOperationsInterceptor$1.doWithRetry(RetryOperationsInterceptor.java:114)
                                                                                      	at org.springframework.retry.support.RetryTemplate.doExecute(RetryTemplate.java:357)
                                                                                      	at org.springframework.retry.support.RetryTemplate.execute(RetryTemplate.java:246)
                                                                                      	at org.springframework.retry.interceptor.RetryOperationsInterceptor.invoke(RetryOperationsInterceptor.java:135)
                                                                                      	at org.springframework.retry.annotation.AnnotationAwareRetryOperationsInterceptor.invoke(AnnotationAwareRetryOperationsInterceptor.java:162)
                                                                                      	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:184)
                                                                                      	at org.springframework.aop.framework.CglibAopProxy$DynamicAdvisedInterceptor.intercept(CglibAopProxy.java:728)
                                                                                      	at ch.admin.bazg.prezius.document.adapter.out.rest.shab.ShabRestApiAdapter$$SpringCGLIB$$0.downloadImageAsBase64Bytes(<generated>)
                                                                                      	at ch.admin.bazg.prezius.document.application.implementation.createregistrationdocument.CreateRegistrationDocumentHandler.process(CreateRegistrationDocumentHandler.java:32)
                                                                                      	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
                                                                                      	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
                                                                                      	at org.springframework.aop.support.AopUtils.invokeJoinpointUsingReflection(AopUtils.java:359)
                                                                                      	at org.sprin...
                                                                                      """)
                                                                  .build();
        assertThat(resendingStrategyUnderTest.isRegistrationDocumentMissingImageError(mockedErrorEventMetadata, mockedErrorEventData)).isFalse();
    }

    @Test
    void isRegistrationDocumentMissingImageError_whenErrorIsNotMissingImageInShab_thenReturnFalse() {
        final EventMetadata mockedErrorEventMetadata = EventMetadata.builder()
                                                                    .id("whatever")
                                                                    .idempotenceId("whatever")
                                                                    .created(ZonedDateTime.now())
                                                                    .type(EventType.builder()
                                                                                   .name("whatever")
                                                                                   .version("v12347")
                                                                                   .build())
                                                                    .publisher(EventPublisher.builder()
                                                                                             .service("prezius-document-service")
                                                                                             .system("PREZIUS")
                                                                                             .build())
                                                                    .build();
        final ErrorEventData mockedErrorEventData = ErrorEventData.builder()
                                                                  .code("whatever")
                                                                  .temporality(ErrorEventData.Temporality.TEMPORARY)
                                                                  .message("whatever")
                                                                  .stackTrace("""
                                                                                      Whatever whatever whatever
                                                                                      Boundary is a structure that determines what will exist and what will not
                                                                                      """)
                                                                  .build();
        assertThat(resendingStrategyUnderTest.isRegistrationDocumentMissingImageError(mockedErrorEventMetadata, mockedErrorEventData)).isFalse();

    }

    @Test
    void determineResend_whenRetriesLeft_thenReturnOneDayDelay() {
        @Cleanup
        MockedStatic<ZonedDateTime> mockedStatic = Mockito.mockStatic(ZonedDateTime.class, Mockito.CALLS_REAL_METHODS);
        final ZonedDateTime fixedTimeNow = ZonedDateTime.of(2025, 4, 20, 0, 0, 0, 0, ZoneId.systemDefault());
        mockedStatic.when(ZonedDateTime::now).thenReturn(fixedTimeNow);

        assertThat(resendingStrategyUnderTest.determineResend(0, mock(), mock(), mock(), mock())).get()
                                                                                                 .isEqualTo(ZonedDateTime.of(2025, 4, 21, 0, 0, 0, 0, ZoneId.systemDefault()));
    }

    @Test
    void determineResend_whenNoRetriesLeft_thenReturnEmpty() {
        assertThat(resendingStrategyUnderTest.determineResend(200, mock(), mock(), mock(), mock())).isEmpty();
    }

}
