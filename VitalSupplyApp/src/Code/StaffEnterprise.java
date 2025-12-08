/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

import Code.Organization.Organization;
import Code.Role.Role;
import Code.Role.Role_Staff;
import java.util.ArrayList;

/**
 *
 * @author Vaish
 */
public class StaffEnterprise extends EnterPrise {

    public StaffEnterprise(String name){
        super(name, EntType.StaffEnterprise);
        getOrgaDirectory().addOrg(Organization.OrganizationType.Staff);
    }

    @Override
    public ArrayList<Role> getRole() {
        ArrayList<Role> roles = new ArrayList<>();
        // This is the admin role for this enterprise
        roles.add(new Role_Staff());
        return roles;
    }
    
}
