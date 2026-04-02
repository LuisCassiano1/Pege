package com.br.Pege.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.br.Pege.model.SequenceModel;
@Repository
public interface SequenceRepository extends JpaRepository<SequenceModel,Long> {

}
