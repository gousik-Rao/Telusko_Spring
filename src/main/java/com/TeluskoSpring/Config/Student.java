package com.TeluskoSpring.Config;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity @Table(name = "student")
public class Student {

		@Id
		private int id;
		private String name;
		private long number;
		private Laptop laptop;
		
		public Laptop getLaptop() {
			return laptop;
		}
		public void setLaptop(Laptop laptop) {
			this.laptop = laptop;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public long getNumber() {
			return number;
		}
		public void setNumber(long number) {
			this.number = number;
		}
		@Override
		public String toString() {
			return "Student [id=" + id + ", name=" + name + ", number=" + number + ", laptop=" + laptop + "]";
		}
		
		
}
