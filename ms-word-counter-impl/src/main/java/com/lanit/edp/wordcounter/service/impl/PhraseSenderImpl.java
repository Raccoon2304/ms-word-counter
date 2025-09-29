package com.lanit.edp.wordcounter.service.impl;

import com.lanit.edp.wordcounter.dto.Phrase;
import com.lanit.edp.wordcounter.kafka.configuration.KafkaTopics;
import com.lanit.edp.wordcounter.service.PhraseSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PhraseSenderImpl implements PhraseSender {

  private static final String X_WORDCOUNTER_REQUEST_ID = "X-wordcounter-requestId";

  private final KafkaTopics kafkaTopics;
  private final KafkaTemplate<String, Phrase> kafkaTemplate;

  @Override
  public void send(Phrase phrase) {
    kafkaTemplate.send(buildPhraseMessage(kafkaTopics.getWordCounterRequest(), phrase));
    log.info("Phrase request was sent. RequestId: {}", phrase.getId());
  }

  private Message<?> buildPhraseMessage(String topic, Phrase phrase) {
    return MessageBuilder
      .withPayload(phrase)
      .setHeader(KafkaHeaders.CORRELATION_ID, phrase.getId())
      .setHeader(KafkaHeaders.TOPIC, topic)
      .setHeader(X_WORDCOUNTER_REQUEST_ID, phrase.getId())
      .build();
  }
}
