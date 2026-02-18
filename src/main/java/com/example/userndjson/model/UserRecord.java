
package com.example.userndjson.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserRecord {
    @JsonProperty("person_id")
    private int personId;

    @JsonProperty("first_name")
    private String firstName;

    @JsonProperty("last_name")
    private String lastName;

    @JsonProperty("address")
    private String address;

    @JsonProperty("street_number")
    private String streetNumber;

    // I output er dette en hash (BCrypt)
    @JsonProperty("password")
    private String password;

    @JsonProperty("enabled")
    private boolean enabled;

    public UserRecord() {}

    public UserRecord(int personId, String firstName, String lastName,
                      String address, String streetNumber, String password, boolean enabled) {
        this.personId = personId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.streetNumber = streetNumber;
        this.password = password;
        this.enabled = enabled;
    }

    // Convenience: kopi med ny adgangskode (hash)
    public UserRecord copyWithPassword(String newPassword) {
        return new UserRecord(this.personId, this.firstName, this.lastName,
                this.address, this.streetNumber, newPassword, this.enabled);
    }

    public int getPersonId() { return personId; }
    public void setPersonId(int personId) { this.personId = personId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getStreetNumber() { return streetNumber; }
    public void setStreetNumber(String streetNumber) { this.streetNumber = streetNumber; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
