package com.example.DigitalDairy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/diary")
public class Diary_Controller {
	
	@Autowired
	private Diary_Service service;
	
	//CREATE
	@PostMapping("/add")
	public Diary addDiary( @RequestBody Diary diary) {
		return service.save(diary);
	}
	
	//READ ALL
	@GetMapping("/all")
	public List <Diary> getAlldiaries() {
		return service.getAll();
	}
	
	//READ BY ID
	@GetMapping("/{id}")
	public Diary getDiary(@PathVariable Long Date) {
		return service.getById(Date);
	}
	
	//UPDATE BY ID
	@PutMapping("/update/{id}")
	public Diary updateDiary(@PathVariable Long Date, @RequestBody Diary diary) {
		return service.update(Date, diary);
	}
	
	//DELETE BY ID
	@DeleteMapping("/delete/{id}")
	public String deletedairy(@PathVariable Long id) {
		service.delete(id);
		return "Content Deleted Sucessfully";
	}

}
