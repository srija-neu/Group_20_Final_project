/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code.Design;

import Code.Account;
import Code.DB4OUtil.DB4OUtil;
import Code.EcoSystem;
import Code.Employee;
import Code.EnterPrise;
import Code.Network;
import Code.Organization.Directory_Organization;
import Code.Organization.Organization;
import Code.Organization.Organization_Doctor;
import Code.Organization.Organization_MedicalWaste;
import Code.Organization.Organization_Pharmacy;
import Code.Organization.Organization_Staff;
import Code.Organization.Organization_Supplier;
import Code.Organization.Organization_Transport;
import Code.Role.Role_Doctor;
import Code.Role.Role_MedicalWaste;
import Code.Role.Role_Pharmacist;
import Code.Role.Role_Staff;
import Code.Role.Role_Supplier;
import Code.Role.Role_SystemAdmin;
import Code.Role.Role_Transportation;
import com.github.javafaker.Faker;
//mport Code.UsrAcc.UsrAccnt;

/**
 *
 * @author Pradyumna
 */
public class ConfigureASystem {

    public static EcoSystem configure() {

        
        EcoSystem eco = EcoSystem.getReferrence();
        Employee emp = eco.getEmpDir().AddEmployee("NEU");
        // UsrAccnt ua = eco.getUserAccDir().createUserAccount("sps","sps", emp, new Role_SystemAdmin());
        Account ac = eco.getUserAccDir().createUserAccount("sps", "sps", emp, new Role_SystemAdmin());

        return eco;

    }

}
