package com.lanit.edp.wordcounter.service;

import com.lanit.edp.wordcounter.dto.Phrase;
import java.util.List;

public interface PhraseService {

  List<Phrase> getAllPhrase();

  Phrase savePhrase(Phrase phaseDto);

}
