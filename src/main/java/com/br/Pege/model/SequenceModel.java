package com.br.Pege.model;
import java.util.List;

import jakarta.persistence.*;
@Entity
public class SequenceModel {
	@Column(name="id")
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ElementCollection 
    private List<Integer> pg;
		
		public SequenceModel() { }
	
		public SequenceModel(List<Integer> pg ) {
			this.pg = pg;
		}

		public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public List<Integer> getPg() { return pg; }
	    public void setPg(List<Integer> pg) { this.pg = pg; }
		
		
	
}
