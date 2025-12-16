package com.example.DigitalDairy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Diary_Service {
	
	@Autowired
	private Diary_Repo repository;
	
	//Saving the Data
	public Diary save(Diary diary) {
		return repository.save(diary);
	}
	
	//Read all data 
	public List<Diary> getAll(){
		return repository.findAll();
	}
	//Read by id
	public Diary getById(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	//update by id 
	public Diary update(Long id , Diary diary) {
		Diary existing = repository.findById(id).orElse(null);
		
		if(existing !=null) {
		
			existing.setMood(diary.getMood());
			existing.setTitle(diary.getTitle());
			existing.setContent(diary.getContent());
			return repository.save(existing);
		}
		
		return null;
	}
	//Delete by id
	public void  delete(Long id) {
		repository.deleteById(id);
	}

	}

