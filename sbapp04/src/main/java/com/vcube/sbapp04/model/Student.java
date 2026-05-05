package com.vcube.sbapp04.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("101")
	String sid;
	@Value("Shafahad")
	String sname;
	Computer computer;

	public String getSid() {
		return sid;
	}
	
	public void setSid(String sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}
	
	public void setSname(String sname) {
		this.sname = sname;
	}

	public Computer getComputer() {
		return computer;
	}
	@Autowired
	@Qualifier("Desktop")
	public void setComputer(Computer computer) {
		this.computer = computer;
	}
	
	public void display() {
		computer.show();
	}

}
