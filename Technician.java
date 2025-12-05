import java.sql.*;

/**
 * Represents a technician in the IT support system
 * Updated for JDK 11 with modern practices
 */
public class Technician {
   // Attributes
   private int technicianID;
   private String firstName;
   private String lastName;
   private String phoneNumber;
   private String emailAddress;
   private int officeLocation;
   private boolean currentlyHired;
   private boolean isAdmin;
   private String specialty;
   private int experienceLevel;
   private String password;
   
   // No-arg constructor
   public Technician() {
      this.technicianID = -1;
      this.firstName = "not_loaded";
      this.lastName = "not_loaded";
      this.phoneNumber = "not_loaded";
      this.emailAddress = "not_loaded";
      this.officeLocation = -1;
      this.currentlyHired = false;
      this.isAdmin = false;
      this.specialty = "not_loaded";
      this.experienceLevel = -1;
      this.password = "not_loaded";
   }
   
   // Full arg constructor with validation
   public Technician(int technicianID, String firstName, String lastName, String phoneNumber,
                     String emailAddress, int officeLocation, boolean currentlyHired, 
                     boolean isAdmin, String specialty, int experienceLevel, String password) {
      if (technicianID < 0) {
         throw new IllegalArgumentException("Technician ID must be positive");
      }
      if (!InputValidator.isValidExperienceLevel(experienceLevel)) {
         throw new IllegalArgumentException("Experience level must be 1, 2, or 3");
      }
      
      this.technicianID = technicianID;
      this.firstName = firstName;
      this.lastName = lastName;
      this.phoneNumber = phoneNumber;
      this.emailAddress = emailAddress;
      this.officeLocation = officeLocation;
      this.currentlyHired = currentlyHired;
      this.isAdmin = isAdmin;
      this.specialty = specialty;
      this.experienceLevel = experienceLevel;
      this.password = password;
   }
   
   // Getters
   public int getTechnicianID() {
      return this.technicianID;
   }
   
   public String getFirstName() {
      return this.firstName;
   }
   
   public String getLastName() {
      return this.lastName;
   }
   
   public String getPhoneNumber() {
      return this.phoneNumber;
   }
   
   public String getEmailAddress() {
      return this.emailAddress;
   }
   
   public int getOfficeLocation() {
      return this.officeLocation;
   }
   
   public boolean getCurrentlyHired() {
      return this.currentlyHired;
   }
   
   // Booleans are stored as tinyint in MySQL
   public int getCurrentlyHiredAsInt() {
      return this.currentlyHired ? 1 : 0;
   }
   
   public boolean getIsAdmin() {
      return this.isAdmin;
   }
   
   public int getIsAdminAsInt() {
      return this.isAdmin ? 1 : 0;
   }
   
   public String getSpecialty() {
      return this.specialty;
   }
   
   public int getExperienceLevel() {
      return this.experienceLevel;
   }
   
   public String getPassword() {
      return this.password;
   }
   
   // Setters
   public void setTechnicianID(int technicianID) {
      this.technicianID = technicianID;
   }
   
   public void setFirstName(String firstName) {
      this.firstName = firstName;
   }
   
   public void setLastName(String lastName) {
      this.lastName = lastName;
   }
   
   public void setPhoneNumber(String phoneNumber) {
      this.phoneNumber = phoneNumber;
   }
   
   public void setEmailAddress(String emailAddress) {
      this.emailAddress = emailAddress;
   }
   
   public void setOfficeLocation(int officeLocation) {
      this.officeLocation = officeLocation;
   }
   
   public void setCurrentlyHired(boolean currentlyHired) {
      this.currentlyHired = currentlyHired;
   }
   
   // Booleans are stored as tinyint(1) in MySQL
   public void setCurrentlyHiredFromInt(int currentlyHired) {
      this.currentlyHired = (currentlyHired == 1);
   }
   
   public void setIsAdmin(boolean isAdmin) {
      this.isAdmin = isAdmin;
   }
   
   public void setIsAdminFromInt(int isAdmin) {
      this.isAdmin = (isAdmin == 1);
   }
   
   public void setSpecialty(String specialty) {
      this.specialty = specialty;
   }
   
   public void setExperienceLevel(int experienceLevel) {
      this.experienceLevel = experienceLevel;
   }
   
   public void setPassword(String password) {
      this.password = password;
   }
   
   // Update one attribute from the database to the object
   public void updateOne(String columnToUpdate, Statement stmt) {
      // Updates FROM the database TO the java client
      String updateColumnQuery = "SELECT " + columnToUpdate + " FROM Technician WHERE technicianID = " + getTechnicianID();
      try {
         ResultSet newColumnRS = stmt.executeQuery(updateColumnQuery);
         if (newColumnRS.next()) {
            String newValue = newColumnRS.getString(columnToUpdate);
            switch(columnToUpdate) {
               case "firstName":
                  setFirstName(newValue);
                  break;
               case "lastName":
                  setLastName(newValue);
                  break;
               case "phoneNumber":
                  setPhoneNumber(newValue);
                  break;
               case "emailAddress":
                  setEmailAddress(newValue);
                  break;
               case "officeLocation":
                  setOfficeLocation(Integer.parseInt(newValue));
                  break;
               case "specialty":
                  setSpecialty(newValue);
                  break;
               case "experienceLevel":
                  setExperienceLevel(Integer.parseInt(newValue));
                  break;
               case "password":
                  setPassword(newValue);
                  break;
               default:
                  System.out.println("invalid arg");
                  break;
            }
         }
      } catch (SQLException e) {
         e.printStackTrace();
      }
   }
   
   // Edge-case for boolean fields stored as integers in MySQL
   // Only needed for isAdmin and currentlyHired boolean attributes
   public void updateOneIntToBool(String columnToUpdate, Statement stmt) {
      // Updates FROM the database TO the java client
      String updateColumnQuery = "SELECT " + columnToUpdate + " FROM Technician WHERE technicianID = " + getTechnicianID();
      try {
         ResultSet newColumnRS = stmt.executeQuery(updateColumnQuery);
         if (newColumnRS.next()) {
            int newValue = newColumnRS.getInt(columnToUpdate);
            switch(columnToUpdate) {
               case "currentlyHired":
                  setCurrentlyHired(newValue == 1);
                  break;
               case "isAdmin":
                  setIsAdmin(newValue == 1);
                  break;
               default:
                  System.out.println("invalid arg");
                  break;
            }
         }
      } catch (SQLException e) {
         e.printStackTrace();
      }
   }
   
   // Returns all attributes, useful for testing/debugging
   @Override
   public String toString() {
      return String.format("TechID: %d | Name: %s %s | Phone: %s | Email: %s | Room: %d | " +
                          "Hired: %b | Admin: %b | Specialty: %s | Experience: %d",
                          technicianID, firstName, lastName, phoneNumber, emailAddress,
                          officeLocation, currentlyHired, isAdmin, specialty, experienceLevel);
   }
   
   // Update all object attributes from the SQL columns
   // Important for consistency in case the technician was changed in the database
   // while the program is still running
   public void updateAll(Statement stmt) {
      // Updates FROM the database TO the java client
      try { 
         String checkIfMyAccountStillExists = "SELECT COUNT(technicianID) AS techExists FROM Technician WHERE technicianID = " + getTechnicianID();
         ResultSet accountStillExistsRS = stmt.executeQuery(checkIfMyAccountStillExists);
         if (accountStillExistsRS.next()) {
            int stillExists = accountStillExistsRS.getInt("techExists");
            // If an admin deletes your account while you're logged in, you get logged out
            if (stillExists == 0) {
               System.out.println("Your account has been deleted and now you will be logged out.");
               System.exit(1);
            }
         } else {
            // Query response issue
            System.out.println("checkIfMyAccountStillExists error");
            System.exit(1);
         }
         // Getting here means your account still exists
         // Proceeding to update the Technician object with the latest values from the database
         
         // Update firstName
         updateOne("firstName", stmt);         
         
         // Update last name
         updateOne("lastName", stmt);  
         
         // Update phone number
         updateOne("phoneNumber", stmt);
         
         // Update email address
         updateOne("emailAddress", stmt);
         
         // Update office location
         updateOne("officeLocation", stmt);
         
         // If you get changed from admin to regular technician or vice versa,
         // you get logged out but can log back in, and will have a different menu
         boolean oldAdminStatus = getIsAdmin();
         updateOneIntToBool("isAdmin", stmt);
         if (oldAdminStatus != getIsAdmin()) {
            System.out.println("Your account type has changed. You will need to log back in");
            System.exit(1);
         }
         
         // Update currentlyHired
         updateOneIntToBool("currentlyHired", stmt);
         // If you get fired by an admin while you're logged in, you get logged out
         // and can't log back in
         if (!getCurrentlyHired()) {
            System.out.println("Your technician account has been disabled.");
            System.exit(1);
         }
         
         // Update specialty
         updateOne("specialty", stmt);
         
         // Update experience level
         updateOne("experienceLevel", stmt);
         
         // Update password
         updateOne("password", stmt);
         
      } catch (SQLException s) {
         s.printStackTrace();
      }
   }
}
