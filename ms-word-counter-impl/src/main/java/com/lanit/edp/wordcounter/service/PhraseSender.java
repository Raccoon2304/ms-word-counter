package com.lanit.edp.wordcounter.service;

import com.lanit.edp.wordcounter.dto.Phrase;

public interface PhraseSender {

  void send(Phrase phrase);

}
