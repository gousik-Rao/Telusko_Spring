package com.TeluskoSpring.Config;

import jakarta.persistence.Embeddable;

@Embeddable
public class Laptop {

	private String lapName;
	private String model;
	private int ram;
	private String graphicsCard;
	
	public String getLapName() {
		return lapName;
	}
	public void setLapName(String name) {
		this.lapName = name;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public String getGraphicsCard() {
		return graphicsCard;
	}
	public void setGraphicsCard(String graphicsCard) {
		this.graphicsCard = graphicsCard;
	}
	@Override
	public String toString() {
		return "Laptop [name=" + lapName + ", model=" + model + ", ram=" + ram + ", graphicsCard=" + graphicsCard + "]";
	}
	
	
}
