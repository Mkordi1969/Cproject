/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Business2;

 
 
public class Student2 {
    
   
  private String id;
  private String firstName;
  private String lastName;
  private char mi;
  private String phone;
  private String birthDate;
  private String street;
  private String zip; 
  private String deptld;

     

 public Student2( String id,String firstName,String lastName,String phone,String birthDate, String street,String zip ,String deptld ,char mi    ){
 this.id=id;
 this.firstName = firstName;
 this.lastName = lastName;
 this.phone = phone;
 this.birthDate=birthDate;
 this.street=street;
 this.zip=zip;
 this.deptld = deptld;
 this.mi = mi;
 
          
  
  }

   
     
  public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getStreet() {
        return street;
    }

    public void setStreat(String street) {
        this.street = street;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public String getDeptld() {
        return deptld;
    }

    public void setDeptld(String deptld) {
        this.deptld = deptld;
    }
    public char getMi() {
        return mi;
    }

    public void setMi(char mi) {
        this.mi = mi;
    }
  

  
}   
 
 