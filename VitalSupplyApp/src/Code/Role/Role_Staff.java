/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code.Role;

import Code.Account;
import Code.EcoSystem;
import Code.EnterPrise;
import Code.Network;
import Code.Organization.Organization;
import Code.Organization.Organization.OrganizationType;
import Code.Organization.Organization_Staff;
import UI.Staff.StaffAdminWorkAreaJPanel;
import javax.swing.JPanel;

/**
 *
 * @author Vaish
 */
public class Role_Staff extends Role {

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer,
                                 Account account,
                                 Organization organization,
                                 EnterPrise enterprise,
                                 EcoSystem business,
                                 Network network) {
        
        Organization_Staff staffOrg = null;

        
        if (organization instanceof Organization_Staff) {
            staffOrg = (Organization_Staff) organization;
        }

        
        if (staffOrg == null && enterprise != null
                && enterprise.getOrgaDirectory() != null
                && enterprise.getOrgaDirectory().getOrganizations() != null) {

            for (Organization org : enterprise.getOrgaDirectory().getOrganizations()) {
                if (org instanceof Organization_Staff) {
                    staffOrg = (Organization_Staff) org;
                    break;
                }
            }
        }

        
        if (staffOrg == null && enterprise != null
                && enterprise.getOrgaDirectory() != null) {

            staffOrg = (Organization_Staff)
                    enterprise.getOrgaDirectory().addOrg(OrganizationType.Staff);
        }

        return new UI.Staff.StaffAdminWorkAreaJPanel(
        userProcessContainer,
        account,
        enterprise,
        (Organization_Staff) organization,
        network,
                 business
        );
    }

    @Override
    public String toString() {
        return "Staff Role";
    }
}
