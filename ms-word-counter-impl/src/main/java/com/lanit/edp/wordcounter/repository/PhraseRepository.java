package com.lanit.edp.wordcounter.repository;

import com.lanit.edp.wordcounter.entity.PhraseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhraseRepository extends JpaRepository<PhraseEntity, Long> {

}
