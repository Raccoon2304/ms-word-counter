package com.lanit.edp.wordcounter.scenario;

import com.lanit.edp.wordcounter.dto.Phrase;
import com.lanit.edp.wordcounter.service.PhraseSender;
import com.lanit.edp.wordcounter.service.PhraseService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SendWordsScenario {

  private final PhraseSender phraseSender;
  private final PhraseService phraseService;

  public List<Phrase> execute() {
    List<Phrase> phrases = phraseService.getAllPhrase();

    phrases.forEach(phraseSender::send);

    return phrases;
  }
}
