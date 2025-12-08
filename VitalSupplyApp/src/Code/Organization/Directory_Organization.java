/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code.Organization;

import Code.Organization.Organization.OrganizationType;
import java.util.ArrayList;

/**
 *
 * @author Srija
 */
public class Directory_Organization {

    private ArrayList<Organization> organizations;

    public Directory_Organization() {
        organizations = new ArrayList<>();
    }

    public ArrayList<Organization> getOrganizations() {
        return organizations;
    }

    public void setOrganizations(ArrayList<Organization> organizations) {
        this.organizations = organizations;
    }

    public Organization addOrg(OrganizationType t) {

        Organization org = null;
        if (OrganizationType.Doctor.getValue().equalsIgnoreCase(t.getValue())) {
            org = new Organization_Doctor();
            organizations.add(org);
        } else if (OrganizationType.Pharmacy.getValue().equalsIgnoreCase(t.getValue())) {
            org = new Organization_Pharmacy();
            organizations.add(org);
        } else if (OrganizationType.Supplier.getValue().equalsIgnoreCase(t.getValue())) {
            org = new Organization_Supplier();
            organizations.add(org);
        } else if (OrganizationType.MedicalEquipment.getValue().equalsIgnoreCase(t.getValue())) {
            org = new Organization_EquipmentHandling();
            organizations.add(org);
        } else if (OrganizationType.Transport.getValue().equalsIgnoreCase(t.getValue())) {
            org = new Organization_Transport();
            organizations.add(org);
        } else if (OrganizationType.Staff.getValue().equalsIgnoreCase(t.getValue())) {
        // "Staff Role"
        org = new Organization_Staff();
        organizations.add(org);
        }else if (OrganizationType.MedicalWaste.getValue().equalsIgnoreCase(t.getValue())) {
        // "Medical Waste Role"
        org = new Organization_MedicalWaste();
        organizations.add(org);
        }
        return org;
    }
}
