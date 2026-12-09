package de.bht.pr2.lab02.part1;

public class Student {

  // -------------------------------------------
  // Attribute
  private String name = "";

  // Matrikelnummer
  private int registrationNumber = 0;

  // Medieninformatik, Technische Informatik, Druck- und Medientechnik und Screen
  // Based Media
  private String courseOfStudies = "";

  // Rückmeldegebühr
  public static final int TUITION_FEE = 312;

  /**
   * This contructor parses a comma-separated row describing a student object.
   *
   * @param dataRow a comma-separated row describing a student object
   * @throws StudentParseException
   * @throws RegistrationNumberException
   * @throws WrongCourseOfStudiesException
   * @throws NotPaidTuitionFeeException
   */
  public Student(String dataRow) throws StudentParseException, RegistrationNumberException,
      WrongCourseOfStudiesException, NotPaidTuitionFeeException {

    if (dataRow == null || dataRow.isBlank()) {
      throw new IllegalArgumentException("Datenrow ist leer oder null");
    }

    String[] parts = dataRow.split(",");

    if (parts.length != 4) {
      throw new StudentParseException("Fehlerhafte Zeile: " + dataRow);
    }

    this.name = parts[0];

    try {
      this.registrationNumber = Integer.parseInt(parts[1]);
    } catch (NumberFormatException e) {
      throw new RegistrationNumberException(e.getMessage());
    }

    if (this.registrationNumber < 70000 || this.registrationNumber > 79999) {
      throw new RegistrationNumberException(this.name + " ist nicht im richtigen Format");
    }
    courseOfStudies = parts[2];

    if (!this.courseOfStudies.equalsIgnoreCase("Medieninformatik")
        && !this.courseOfStudies.equalsIgnoreCase("Technische Informatik")
        && !this.courseOfStudies.equalsIgnoreCase("Druck- und Medientechnik")
        && !this.courseOfStudies.equalsIgnoreCase("Screen Based Media")) {
      throw new WrongCourseOfStudiesException(this.courseOfStudies + " wird nicht angeboten.");
    }

    int fee = Integer.parseInt(parts[3]);
    if (TUITION_FEE - fee != 0) {
      int balance = TUITION_FEE - fee;
      throw new NotPaidTuitionFeeException("Es fehlen noch (" + balance + ") EURO.");
    }

  }

  public String getName() {
    return this.name;
  }

  public int getRegistrationNumber() {
    return this.registrationNumber;
  }

  public String getCourseOfStudies() {
    return this.courseOfStudies;
  }

  @Override
  public String toString() {
    return "Student [name=" + this.name + ", registrationNumber=" + this.registrationNumber + ", courseOfStudies="
        + this.courseOfStudies + "]";
  }
}
