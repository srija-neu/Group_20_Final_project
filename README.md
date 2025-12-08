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
• Its own Admin
• Organization directory
• User accounts
• Role-based work areas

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


# High Level Component Diagram
Link: https://uml.planttext.com/plantuml/png/ZLNDRjim3Bu7o3iGEMmhYjvs6h1YQUAWmHexirFaqejcCubHMt8b6KLUO0-mHzoJJ98j-WVTqbnYVk97aHz5wPlIJEgwBAOJzPppYabMGYhAId3aEj7d0a5YgXa_5jZtAGKNwKcA4a7BUh2aJYmJhpa_me4LoYnD9n_Xwxz-Td6-s4LnSi6DfLf8M0hxvwtPlL1Lhba1YMQ7mmoO0WivopjjJqoMBCsL9bhmKkTLQIhiyHms8CwIkggA72KyAfJEoICM8BUTP5nLGlQZ4JRmt3EbiUVbx857SZP82VEip7cpuravunqoBg8uWEt3VBUAuiq5R-gn4ICLxQuB8V69VmfHlmhvhE0Q0gvHLZ9NgAuQbL8n8E-DuuyQQpIknvnRUWTTW_sEyQL6fHl-VZMTP4opdqmXp9PtdwCdlaMfJ7UGf-XybdUsMBCJtDmuGllPu9VEqdAp3Y5PBuFtAz0NtOZ0bIXi8LvwMyHS8ZFrR1XdHsm58hjJwGt8XRZolMoZJoS-k2diThpGVhibM_iNczGXFzQsFTIT3_tkl4EP8Dm5yJPU9m5iekNZGt1fudeAqPnjH5OxSPf1X4WUJSsqt2lMOiPx4AOTnNCNXX0JgE4vP4pi1fQO1DqpdXNskg4GRcaSWeQP8X12H8kCUTrq4x63YEcWCRKPTw9jCCjJLZGeCPtfcFwWttRQUQ0JnIDTZHwXv3tGvUIH_bvcL8e2i3kwfSjJGMs-pHqkCGDxq0w5U3LkThYdapOnFvW-BHhKDYbljobvqoVaRP-EjoyUuSSaYE7Fhz_j0JOtNXW6Yzqw2Y-TvVQu3iIbbs88jsMv5sCiFhqHenxqtuLXCmOFmQWjTFs_qPp_wh2Fuk-hXsWFyp2CTlE-0DF9Nm00


# 📁 UML & Architecture Diagrams

Full UML Diagram

Link: https://www.plantuml.com/plantuml/png/hLVVRzks4t_NNq7auVjDs_bXs9lH1NLjOV7cs8dj8kXU2aQwsaGbKY6f66hN_tqYHPewKvvNO7cmfBiFxuxtE--KfbBNPP6y5qzaT4Cc1Sk0ZCaUYa8axPzckW3ouMv1fWLLYimOtKbQaX7vPPHo3RAIJ06Po6pFD6Iwbf0a_oU_cZyoNQrJilcusQPt7IN9h90q4vj6QIZ9juIqeZZeWv1VrBYL8scpO4g_NNQq6mk0ifenEIRjJwj3oEPJMbQ5Q00ikrOW9rbc8UrJr5mVaGOmQd_Ua1teDNm6AO5dSFrg7ComR9hdxsjMv90xrGRYNfFlYJFT4R3XIrh2c6oqP7ndwNcdtJi86MvezyPfoB8PFc5q3vxv7hoRBhVf-duztwHaCVcOhfsBwPFIacQQT0Q7iyvcE4PjsrGmDW3pOdb2xkXHRT-2LSlWx2lLJ72B_CegVsDqZrLV0he5aX4SUYjKnJGjJkpaGWDv4beB4nr2fe9hohWQswyHcGaZb62xBET-JsL9isQ8jwchgc0mU6uhALULaDeIJn70SsjJCFmESfQrTZ_NhBgdNCicThNXbS3rGmqrRAdwCYQFRRxOptznoTIV9xUKvqNhwyjcRJJz_FcHAWq_w55xSC0n_gB42eq1rmkss-i3cDyMFSbBnedWHVEJOHkz15on4YaAKA-2tIYVL-lV9ilvdvFjVBNyXun65f1lFczH3JhQF1yJnhNzF3mZt_-NJKKKjfs4tcKeDvxz-62OGRMziSzw4deekfTAuhj-SZdVNRcIe3B9AelkAszHzptUJR2LvdcVSrsDoGduLSWZfDdNbDETotg7TRQ4hWQmEaE_ReCG-ESq-CeSP1vBqxWk5CKPtmr9E1xoXTHASXd_FvVOFn89UtBGL5SiLgJpLjaZ6M_r7TU7t_IBOJAThZuijwrrwzKYHTFJ9QEJNYl9IvJurI57twReniJaf4_xCK6PVl2vYTFKgVDGfo-D2YrrPMQEu5ArIksvDoIJG3KO-PFspPJ4xsr6G65E1V2dRY3R9j8dHuIk5deKdwDCwHurv5MW-HZvd41uF0Lw71VpG42X3e5xNAt_8ElquKEwsMw66vXnmXgUQr0-Y0fu3g7FM9g43DZBALLfgclb_H-Svoiqbbr2hgAOFTUKQwQRq1zhkGEUDGjuWI8MVmkqqFkCIZXwBTO4deNLnS83GtjtoqxIviprV1XZfJaKnalDbbtIYGJYECTYzwv1HrVHftfUOC-o0fPr-GGoKXGgoWa-15MdpQ1d1Ue5izNTPBuq-zvyEqytg1c4pjhhpMV3RNezS1sYBa787EH3Fns2xGFDZ9-AxWP_a9ZJHc4nfqF66yheZWl5GhIz-TZVGjDY5eG6jwpJXTqLDhVpU-SKmvmA2UIMWQGospT9-5_ZwkShydeq8bUlhuvxlNjwddaExzr3H2Gna8qHlM5YbckLz4wz_Qiz4g-z4UJyWXc3uxKlDaIBay4MaF7zuurzc8nyWF2jSWJi_818nlAX5USIoZUxIpZVDIxWGjE_18pMY4i7R5WkWA91Wk1JKLQ2jognxr34mjG-2ucMtFFOQDirDZaQSVym-qy37urkxDCCnK66ruYOiUsdQb5g-HaOtmF1FD6OREnHYVcrFe_sYrFM4D4d9AAYNGDpGifXUhnp87wqTs2kIoDCZDB6U9Au-Q4IxrVidzw8INhldTHuXuX15pQ161zFxXXqVXgRUyr4IHadQoWiL-rPfPB1Ve2k6YPZCj1YC1GFgEHiTQ9JoF_lWETrMVmD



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
