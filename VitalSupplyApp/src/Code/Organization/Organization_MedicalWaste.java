/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code.Organization;

import Code.MedicalWaste;
import Code.Role.Role;
import Code.Role.Role_MedicalWaste;
import java.util.ArrayList;

/**
 *
 * @author Vaish
 */
public class Organization_MedicalWaste extends Organization {

    private ArrayList<MedicalWaste> medicalWasteList = new ArrayList<>();

    public Organization_MedicalWaste() {
        super(Organization.OrganizationType.MedicalWaste.getValue());
    }

    @Override
    public ArrayList<Role> getRole() {
        ArrayList<Role> list = new ArrayList<>();
        list.add(new Role_MedicalWaste());
        return list;
    }

    public ArrayList<MedicalWaste> getMedicalWasteList() {
        return medicalWasteList;
    }

    public void setMedicalWasteList(ArrayList<MedicalWaste> medicalWasteList) {
        this.medicalWasteList = medicalWasteList;
    }

    @Override
public String toString() {
    return this.getOrgName();
}
}
