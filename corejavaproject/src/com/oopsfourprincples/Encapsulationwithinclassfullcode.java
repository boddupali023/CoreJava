package com.oopsfourprincples;

public class Encapsulationwithinclassfullcode {
	private int id;
	private String name;
	
	public void setid(int id) {
		this.id=id;
	}
	public int getid() {
		return id;
	}
	public void setname(String name) {
		this.name=name;
	}
	public String getname() {
		return name;
	}

	public static void main(String[] args) {
		Encapsulationwithinclassfullcode s = new Encapsulationwithinclassfullcode();
		s.setid(140);
		s.setname("teja");
		System.out.println(s.getid());
		System.out.println(s.getname());
	}

}
