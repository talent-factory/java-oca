package _09inheritance.exercise.pp9_2;
//********************************************************************
//  Doctor.java       Authors: Lewis/Loftus
//
//  Solution to Programming Project 9.2 
//********************************************************************

@SuppressWarnings("unused")
public class Doctor extends HospitalEmployee {
    protected String specialty;

    //-----------------------------------------------------------------
    //  Sets up this doctor with the specified information.
    //-----------------------------------------------------------------
    public Doctor(String empName, int empNumber, String special) {
        super(empName, empNumber);
        specialty = special;
    }

    //-----------------------------------------------------------------
    //  Returns this doctor's specialty.
    //-----------------------------------------------------------------
    public String getSpecialty() {
        return specialty;
    }

    //-----------------------------------------------------------------
    //  Sets this doctor's specialty.
    //-----------------------------------------------------------------
    public void setSpecialty(String special) {
        specialty = special;
    }

    //-----------------------------------------------------------------
    //  Returns a description of this doctor as a string.
    //-----------------------------------------------------------------
    public String toString() {
        return super.toString() + "\t" + specialty;
    }

    //-----------------------------------------------------------------
    //  Prints a message appropriate for this doctor.
    //-----------------------------------------------------------------
    public void diagnose() {
        System.out.println(name + " is a(n) " + specialty + " doctor.");
    }
}
