package com.primedrive.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "varient7747")
public class Variant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String variantName;
    private String variantDescription;
    private String modelNumber;
    private int year;
    private String fuelType;
    private String isAC;
    private int seatCapacity;
    private double rentPerDay;
    private String imagePath;

  
   
    private String company;

    public Variant() {}

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVariantName() {
        return variantName;
    }

    public void setVariantName(String variantName) {
        this.variantName = variantName;
    }

    public String getVariantDescription() {
        return variantDescription;
    }

    public void setVariantDescription(String variantDescription) {
        this.variantDescription = variantDescription;
    }

    public String getModelNumber() {
        return modelNumber;
    }

    public void setModelNumber(String modelNumber) {
        this.modelNumber = modelNumber;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getIsAC() {
        return isAC;
    }

    public void setIsAC(String isAC) {
        this.isAC = isAC;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }

    public void setSeatCapacity(int seatCapacity) {
        this.seatCapacity = seatCapacity;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public void setRentPerDay(double rentPerDay) {
        this.rentPerDay = rentPerDay;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

   

    
	public String getCompany() {
		return company;
	}

	@Override
	public String toString() {
		return "Variant [id=" + id + ", variantName=" + variantName + ", variantDescription=" + variantDescription
				+ ", modelNumber=" + modelNumber + ", year=" + year + ", fuelType=" + fuelType + ", isAC=" + isAC
				+ ", seatCapacity=" + seatCapacity + ", rentPerDay=" + rentPerDay + ", company=" + company + "]";
	}

	public void setCompany(String company) {
		this.company = company;
	}
}
