package com.OOPSprograms;

abstract class Employee {
	int id;
	String name;
	
	public Employee(String name, int id) {
		this.name=name;
		this.id=id;
	}

	abstract void caluclateSalary();

	void display() {
		System.out.println("employee details+: id ");
		System.out.println("employee details+: string");
	}

	class fulltimeEmployee extends Employee {
	
		public fulltimeEmployee(String name, int id) {
			super(name, id);
			// TODO Auto-generated constructor stub
		}

		@Override
		double caluclateSalary() {
			return monthlysalary;
		}
	}

	class ParttimeEmplyoee extends Employee {
		public ParttimeEmplyoee(String name, int id) {
			super(name, id);
			// TODO Auto-generated constructor stub
		}

		@Override
		double caluclateSalary() {
			return hourlytrate;

		}

	}

	public static void main(String[] args) {
		Employee e= new Employee();
		
		

	}

}
