package com.lanit.edp.wordcounter.service.impl;

import com.lanit.edp.wordcounter.dto.Phrase;
import com.lanit.edp.wordcounter.entity.PhraseEntity;
import com.lanit.edp.wordcounter.mapper.PhraseMapper;
import com.lanit.edp.wordcounter.repository.PhraseRepository;
import com.lanit.edp.wordcounter.service.PhraseService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PhraseServiceImpl implements PhraseService {

  private final PhraseRepository phraseRepository;
  private final PhraseMapper mapper;

  @Override
  public List<Phrase> getAllPhrase() {
    List<PhraseEntity> phraseEntities = phraseRepository.findAll();

    return mapper.mapAsList(phraseEntities, Phrase.class);
  }

  @Override
  public Phrase savePhrase(Phrase phaseDto) {
    PhraseEntity entity = mapper.map(phaseDto, PhraseEntity.class);
    PhraseEntity entitySaved = phraseRepository.save(entity);
    if (entitySaved != null) {
      return mapper.map(entitySaved, Phrase.class);
    }
    return new Phrase();
  }

}
