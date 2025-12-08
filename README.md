# VITAL SUPPLY APP
A comprehensive, enterprise-level healthcare logistics and resource-management platform designed to streamline operations across hospitals, suppliers, logistics teams, equipment handlers, waste management units, and staff administration.
The application models real-world healthcare workflows and ensures seamless coordination across multiple global networks and enterprises.



# 📌 Overview

The Vital Supply App is a Java Swing–based system built to address daily operational challenges faced by hospitals and healthcare supply chains.
It supports multi-level administration, cross-enterprise communication, automated request flow pipelines, and real-time resource tracking.

The system manages:
	•	Medicine & equipment requests
	•	Inventory & supplier workflows
	•	Logistics routing and fulfillment
	•	Staff & waste management
	•	Multi-network & multi-enterprise configurations
	•	Secure authentication and role-based dashboards

The architecture closely follows the UML component and class design patterns typical to large-scale enterprise systems.



# 🌍 System Architecture

The platform operates on four hierarchical layers:

1. EcoSystem (Global Layer)
	•	Contains multiple networks (e.g.,Boston, Dublin, Seattle).
	•	System Admin manages creation of networks and enterprises.
	•	Central authentication & global resource overview.

2. Network (City / Region Layer)

Each network may contain multiple enterprises such as:
	•	Hospital Enterprise
	•	Equipment Handler Enterprise
	•	Staff Enterprise
	•	Waste Management Enterprise

3. Enterprise (Organization Group Layer)

Each enterprise has:
	•	Its own Admin
	•	Organization directory
	•	User accounts
	•	Role-based work areas

4. Organization (Functional Layer)

Each enterprise type contains relevant organizations:

Hospital - Doctor, Pharmacy, Supplier, Logistics
Equipment Handler - Equipment Handling Organization
Waste Management - Medical Waste Organization
Staff Management - Staff Organization


# 🛠️ Technologies Used
	•	Java 21
	•	Java Swing GUI Framework
	•	NetBeans IDE
	•	DB4O Database (Object-oriented persistence)
	•	UML-based architecture



# 📁 UML & Architecture Diagrams

Full UML Diagram

Link:
(Add the generated diagrams here once we finalize them)



# 📦 Requirements
	•	JDK 21
	•	NetBeans 19+
	•	All required JARs included in the project structure
	•	DB4O library included



# 🚀 Installation & Setup
	1.	Clone the repository
2.	Extract the project folder
3.	Open NetBeans → File → Open Project
4.	Select the project directory. NetBeans will automatically load dependencies.
5.	Clean and Build the project.
6.	Run MainJFrame.java
