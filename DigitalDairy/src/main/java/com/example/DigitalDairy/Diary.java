package com.example.DigitalDairy;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Diary {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private  String Mood;
	private  String Title;
	private   String Content;
	
	public  String getMood() {
		return Mood;
	}

	public void setMood(String mood) {
		Mood = mood;
	}

	public  String getTitle() {
		return Title;
	}

	public void setTitle(String title) {
		Title = title;
	}

	public  String getContent() {
		return Content;
	}

	public void setContent(String content) {
		Content = content;
	}

	public Diary() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Diary [ Mood=" + Mood + ", Title=" + Title + ", Content=" + Content + "]";
	}
	
	

}
