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
import Code.Organization.Organization_MedicalWaste;
import UI.MedicalWasteManagement.ManageMedicalWasteWorkAreaJPanel;
import javax.swing.JPanel;

/**
 *
 * @author Vaish
 */
public class Role_MedicalWaste extends Role {

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer,
                                 Account account,
                                 Organization organization,
                                 EnterPrise enterprise,
                                 EcoSystem business,
                                 Network network) {
        
        Organization_MedicalWaste wasteOrg = null;

        // 1️⃣ If a proper org was passed in, use it
        if (organization instanceof Organization_MedicalWaste) {
            wasteOrg = (Organization_MedicalWaste) organization;
        }

        // 2️⃣ Otherwise, try to find one inside this enterprise
        if (wasteOrg == null && enterprise != null
                && enterprise.getOrgaDirectory() != null
                && enterprise.getOrgaDirectory().getOrganizations() != null) {

            for (Organization org : enterprise.getOrgaDirectory().getOrganizations()) {
                if (org instanceof Organization_MedicalWaste) {
                    wasteOrg = (Organization_MedicalWaste) org;
                    break;
                }
            }
        }

        // 3️⃣ If still null, create one on the fly and attach to enterprise
        if (wasteOrg == null && enterprise != null
                && enterprise.getOrgaDirectory() != null) {

            wasteOrg = (Organization_MedicalWaste)
                    enterprise.getOrgaDirectory().addOrg(OrganizationType.MedicalWaste);
        }

        return new UI.MedicalWasteManagement.WasteAdminWorkAreaJPanel(
                userProcessContainer,
                business,
                account,
                (Organization_MedicalWaste) organization
        );
    }

    @Override
    public String toString() {
        return "MedicalWaste Role";
    }

}
