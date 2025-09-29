package com.lanit.edp.wordcounter.controllers;

import com.lanit.edp.wordcounter.dto.Phrase;
import com.lanit.edp.wordcounter.scenario.SendWordsScenario;
import com.lanit.edp.wordcounter.service.PhraseService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PhraseTestController {

  @Autowired
  private PhraseService service;

  @Autowired
  private SendWordsScenario sendWordsScenario;

  @GetMapping("/getAll")
  public List<Phrase> getAll() {
    return service.getAllPhrase();
  }

  @PostMapping("/savePhrase")
  public ResponseEntity<Phrase> savePhrase(@RequestBody Phrase phaseDto) {
    Phrase response = service.savePhrase(phaseDto);
    return ResponseEntity.ok(response);
  }


  @PostMapping("/sendPhrase")
  public ResponseEntity<List<Phrase>> sendPhrase() {
    List<Phrase> phrases = sendWordsScenario.execute();

    return ResponseEntity.ok(phrases);
  }

}
