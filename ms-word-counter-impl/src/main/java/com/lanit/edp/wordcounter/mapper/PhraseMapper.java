package com.lanit.edp.wordcounter.mapper;

import com.lanit.edp.wordcounter.dto.Phrase;
import com.lanit.edp.wordcounter.entity.PhraseEntity;
import ma.glasnost.orika.MapperFactory;
import ma.glasnost.orika.impl.ConfigurableMapper;
import org.springframework.stereotype.Component;


@Component
public class PhraseMapper extends ConfigurableMapper {

  @Override
  public void configure(MapperFactory factory) {
    factory.classMap(Phrase.class, PhraseEntity.class)
      .field("id", "id")
      .field("sysCreateDate", "sysCreateDate")
      .field("text", "text")
      .byDefault()
      .register();
  }
}
