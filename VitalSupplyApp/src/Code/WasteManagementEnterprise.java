/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

import Code.Role.Role;
import Code.Role.Role_MedicalWaste;
import java.util.ArrayList;

/**
 *
 * @author Vaish
 */
public class WasteManagementEnterprise extends EnterPrise{

    public WasteManagementEnterprise(String name) {
        super(name, EntType.WasteManagement);
        getOrgaDirectory().addOrg(OrganizationType.MedicalWaste);
    }
    
    @Override
    public ArrayList<Role> getRole() {
        ArrayList<Role> roles = new ArrayList<>();
        // Admin-type role for this enterprise
        roles.add(new Role_MedicalWaste());
        return roles;
    }
    
}
