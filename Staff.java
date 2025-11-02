package org.example;

public class Staff {
    //Data Members
    private static int nextId = 1;
    private String id;
    private String name;
    private int educationLevel;
    private int experienceLevel;
    private double salary;
    private Address address;

    //Constructor w Name
    public Staff(String name) {
        this.id = String.format("%05d", nextId++);
        this.name = name;
        this.educationLevel = 0;
        this.experienceLevel = 0;
        this.address = null;
        calcSalary();
    }

    //Constructor w Name, Education Level, Experience Level and Address
    public Staff(String name, int educationLevel, int experienceLevel, Address address) {
        this.id = String.format("0.5%d", nextId++);
        this.name = name;
        this.educationLevel = Math.max(0, Math.min(10, educationLevel));
        this.experienceLevel = Math.max(0, Math.min(10, experienceLevel));
        this.address = address;
        calcSalary();
    }

    //CalcSalary
    private void calcSalary(){
        this.salary = 50000 + (educationLevel + experienceLevel) * 2300;
    }

    //Increase Education Lvl
    public void increaseEducationLevel() {
        educationLevel = Math.min(10, educationLevel + 1);
        calcSalary();
    }

    //Increase Experience Lvl
    public void increaseExperienceLevel() {
        experienceLevel = Math.min(10, experienceLevel + 1);
        calcSalary();
    }

    //ToStrings
    @Override
    public String toString() {
        return String.format("Staff [ID=%s, Name=%s, Education=%d, Experience=%d, Salary=%.2f, %s}",
                id, name, educationLevel, experienceLevel, salary,
                (address == null ? "Address=null" : address.toString()));
    }

    //Equals
    @Override
    public boolean equals(Object ob) {
        if (this ==ob) return true;
        if (!(ob instanceof Staff)) return false;
        Staff other = (Staff) ob;
        return id.equals(other.id) &&
                name.equals(other.name) &&
                educationLevel == other.educationLevel &&
                experienceLevel == other.experienceLevel &&
                ((address == null && other. address == null) ||
                (address != null && address.toString().equals(other.address.toString())));
    }

    //Getters
    public String getId() { return id;}
    public String getName() {return name;}
    public int getEducationLevel() {return educationLevel;}
    public int getExperienceLevel() {return experienceLevel;}
    public double getSalary() {return salary;}
    public Address getAddress(){return address;}

    //Setters
    public void setName(String name) {this.name = name;}
    public void setEducationLevel(int educationLevel){
        this.educationLevel = Math.max(0, Math.min(10, educationLevel));
        calcSalary();
    }
    public void setExperienceLevel(int experienceLevel) {
        this.experienceLevel = Math.max(0, Math.min(10, experienceLevel));
        calcSalary();
    }
    public void setAddress(Address address) { this.address = address;}

    //ADDRESS CLASS
    public static class Address {
        private String apartmentNumber;
        private String streetNumber;
        private String street;
        private String city;
        private String province;
        private String postcode;

        public Address(String apartmentNumber, String streetNumber, String street, String city,
                       String province, String postcode){
            this.apartmentNumber = apartmentNumber;
            this.streetNumber = streetNumber;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postcode = postcode;
        }

        //ADDRESS TO STRING
        @Override
        public String toString() {
            return String.format("Address [Apt %s, %s %s, %s, %s, %s]",
                    apartmentNumber, streetNumber, street, city, province, postcode);
        }

        //ADDRESS GETTERS
        public String getApartmentNumber() {return apartmentNumber;}
        public String getStreetNumber() {return streetNumber;}
        public String getStreet() {return street;}
        public String getCity() {return city;}
        public String getProvince() {return province;}
        public String getPostcode() {return postcode;}

        //ADDRESS SETTERS

        public void setApartmentNumber(String apartmentNumber) {this.apartmentNumber = apartmentNumber;}
        public void setStreetNumber(String streetNumber) {this.streetNumber = streetNumber;}
        public void setStreet(String street) {this.street = street;}
        public void setCity(String city) {this.city = city;}
        public void setProvince(String province) {this.province = province;}
        public void setPostcode(String postcode) {this.postcode = postcode;}
    }
}
