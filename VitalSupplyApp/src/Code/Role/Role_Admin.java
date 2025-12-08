/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code.Role;

import Code.Account;
import Code.EcoSystem;
import Code.EnterPrise;
import Code.Network;
import Code.EnterPrise.EntType;
import Code.Organization.Organization;
import Code.Organization.Organization_MedicalWaste;
import Code.Organization.Organization_Staff;
import UI.Admin.AdminWorkAreaJPanel;
import UI.EquipmentAdmin.EquipmentAdminWorkArea;
import UI.MedicalWasteManagement.WasteAdminWorkAreaJPanel;
import UI.Staff.StaffAdminWorkAreaJPanel;
import javax.swing.JPanel;

/**
 *
 * @author Pradyumna
 */
public class Role_Admin extends Role {

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer,
                                 Account account,
                                 Organization organization,
                                 EnterPrise enterprise,
                                 EcoSystem business,
                                 Network network) {

        
        if (enterprise == null || enterprise.getEnterprise_type() == null) {
            return new AdminWorkAreaJPanel(userProcessContainer, enterprise);
        }

        
        if (enterprise.getEnterprise_type() == EntType.MedicalEquiPantry) {
            
            return new EquipmentAdminWorkArea(userProcessContainer, enterprise);
        }
        
        EntType type = enterprise.getEnterprise_type();
        
        if (type == EntType.WasteManagement) {

            
            Organization_MedicalWaste wasteOrg = null;

            if (enterprise.getOrgaDirectory() != null &&
                enterprise.getOrgaDirectory().getOrganizations() != null) {

                for (Organization org : enterprise.getOrgaDirectory().getOrganizations()) {
                    if (org instanceof Organization_MedicalWaste) {
                        wasteOrg = (Organization_MedicalWaste) org;
                        break;
                    }
                }
            }

            return new WasteAdminWorkAreaJPanel(
                    userProcessContainer,
                    business,
                    account,
                    wasteOrg
            );
        }

        
        if (type == EntType.StaffEnterprise) {

            Organization_Staff staffOrg = null;

            if (enterprise.getOrgaDirectory() != null &&
                enterprise.getOrgaDirectory().getOrganizations() != null) {

                for (Organization org : enterprise.getOrgaDirectory().getOrganizations()) {
                    if (org instanceof Organization_Staff) {
                        staffOrg = (Organization_Staff) org;
                        break;
                    }
                }
            }

            return new StaffAdminWorkAreaJPanel(
                    userProcessContainer,
                    account,
                    enterprise,
                    staffOrg,
                    network,
                    business
            );
        }

        
        return new AdminWorkAreaJPanel(userProcessContainer, enterprise);
    }
    /*@Override
    public JPanel createWorkArea(JPanel userProcessContainer, Account account, Organization organization, EnterPrise enterprise, EcoSystem business, Network network) {
        return new AdminWorkAreaJPanel(userProcessContainer, enterprise);
    }*/

    @Override
    public String toString() {
        return "Admin Role";
    }
}
