package com.springcore2;

import java.util.List;
import java.util.Map;

public class standalone {
public List<String> course;
public Map<String,String> Id;

 

public Map<String, String> getId() {
	return Id;
}

public void setId(Map<String, String> id) {
	this.Id = id;
}


public List<String> getCourse() {
	return course;
}


public void setCourse(List<String> course) {
	this.course = course;
}

@Override
public String toString() {
	return "standalone [course=" + course + ", id=" + Id + "]";
}





}
