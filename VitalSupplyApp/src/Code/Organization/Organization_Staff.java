/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code.Organization;
import Code.Role.Role;
import Code.Role.Role_Staff;
import java.util.ArrayList;
/**
 *
 * @author Vaish
 */
public class Organization_Staff extends Organization {

    public Organization_Staff() {
        super(OrganizationType.Staff.getValue());
    }

    @Override
    public ArrayList<Role> getRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new Role_Staff());
        return roles;
    }
    
    @Override
    public String toString() {
        return this.getOrgName();
    }
    
}
