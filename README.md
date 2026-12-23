# Train Ticket Reservation System 

<!-- - Live Url: https://traintickets.herokuapp.com <br>  -->
<!-- - Login Credentials: admin/admin -->

### About:
This project is about the Train-Ticket-Reservation-System which is used to view Train Schedule, search trains, Seat availability, Train timings. We can also enquire about fare of different trains. We can get information about train between two stations. We can book seats online. This provides a safe and secure seat reservation system. 
### Online Train Information and Reservation
<span style="color:blue">**This Website is built for following purpose:-**</span>
- View Trains Schedule
- Search Trains
- Seat Availability
- Train Timings
- Fare Enquiry
- Trains Between Stations
- Booking seats online.
- Login and Logout Security
- Password Changes
- Payment Gateway
- Ticket Booking History

<span style="color:blue">**The Admin have the following access to this website:-**</span>
- Login
- Add Trains
- Update Trains
- Remove  or cancle Trains
- View Trains
- Profile Edit
- Logout

<span style="color:blue">**The Users have the following Access:-**</span>
- Register
- Login
- View Trains
- Check Seat Availability
- Search Trains
- Train Avaiablity and Fare Between Stations
- Books Tickets
- View Booking History
- View Profile
- Update Profile
- Change Password
- Logout

### Technologies used:-
1. Front-End Development:
- HTML
- CSS
- Bootstrap

2. Back-End Development
- Java [J2EE]
- JDBC
- Servlet
- Oracle ( SQL )

### ==== Software And Tools Required ======
| Java JDK | 25.0.3 (LTS) |
| Apache Maven | 3.10.3 |
| Apache Tomcat | 9.0 |
| Oracle Database | Oracle Database Free |
| Oracle SQL*Plus | 23.26.3.0.0 |
| Oracle SQL Developer | Database Management Tool |
| Eclipse IDE | Enterprise Java and Web Development |
| Git | Version Control System |
| GitHub | Source Code Management |
| Web Browser | Google Chrome / Microsoft Edge |

### ========== Dummy Database Initialization ===========

STEP 1: Open SQL Plus OR SQL Developer

STEP 2: Login and connect to database using administrator username and password

STEP 3 :Execute the below command first to create a new user:

```SQL

ALTER SESSION SET "_ORACLE_SCRIPT"=TRUE;  
CREATE USER RESERVATION IDENTIFIED BY MANAGER;
GRANT DBA TO RESERVATION;
COMMIT;

```
NOTE: If the above command fails for alter session issues, try to remove first line and then execute it.

STEP 4: Now execute the below sql query in same terminal

```SQL

CONNECT RESERVATION/MANAGER;
CREATE TABLE "RESERVATION"."CUSTOMER" 
(	
"MAILID" VARCHAR2(40) PRIMARY KEY, 
"PWORD" VARCHAR2(20) NOT NULL, 
"FNAME" VARCHAR2(20) NOT NULL, 
"LNAME" VARCHAR2(20), 
"ADDR" VARCHAR2(100), 
"PHNO" NUMBER(12) NOT NULL
);

CREATE TABLE "RESERVATION"."ADMIN"
(	
"MAILID" VARCHAR2(40) PRIMARY KEY, 
"PWORD" VARCHAR2(20) NOT NULL, 
"FNAME" VARCHAR2(20) NOT NULL, 
"LNAME" VARCHAR2(20), 
"ADDR" VARCHAR2(100), 
"PHNO" NUMBER(12) NOT NULL
);


CREATE TABLE "RESERVATION"."TRAIN" 
(	
"TR_NO" NUMBER(10) PRIMARY KEY, 
"TR_NAME" VARCHAR2(70) NOT NULL, 
"FROM_STN" VARCHAR2(20) NOT NULL, 
"TO_STN" VARCHAR2(20) NOT NULL, 
"SEATS" NUMBER(4) NOT NULL, 
"FARE" NUMBER(6,2) NOT NULL 
);

CREATE TABLE "RESERVATION"."HISTORY" 
(	
"TRANSID" VARCHAR2(36) PRIMARY KEY, 
"MAILID" VARCHAR2(40) REFERENCES "RESERVATION"."CUSTOMER"(MAILID), 
"TR_NO" NUMBER(10),
"DATE" DATE,
"FROM_STN" VARCHAR2(20) NOT NULL, 
"TO_STN" VARCHAR2(20) NOT NULL, 
"SEATS" NUMBER(3) NOT NULL, 
"AMOUNT" NUMBER(8,2) NOT NULL
);

COMMIT;

INSERT INTO RESERVATION.ADMIN VALUES
('admin@trainbook.com','admin123','TrainBook','Admin',
'Hyderabad, Telangana',9000000001);
INSERT INTO RESERVATION.CUSTOMER VALUES
('bijay@trainbook.com','bijay123','Bijay','Kund',
'Baripada, Odisha',9000000002);

INSERT INTO RESERVATION.TRAIN VALUES(10001,'JODHPUR EXP','HOWRAH','JODHPUR', 152, 490.50);
INSERT INTO RESERVATION.TRAIN VALUES(10002,'YAMUNA EXP','GAYA','DELHI', 52, 550.50);
INSERT INTO RESERVATION.TRAIN VALUES(10003,'NILANCHAL EXP','GAYA','HOWRAH', 92, 451);
INSERT INTO RESERVATION.TRAIN VALUES(10004,'JAN SATABDI EXP','RANCHI','PATNA', 182, 550);
INSERT INTO RESERVATION.TRAIN VALUES(10005,'GANGE EXP','MUMBAI','KERALA', 12, 945);
INSERT INTO RESERVATION.TRAIN VALUES(10006,'GARIB RATH EXP','PATNA','DELHI', 1, 1450.75);

INSERT INTO RESERVATION.HISTORY VALUES
('BBC374-NSDF-4673','bijay@trainbook.com',10001,
DATE '2024-02-02','HOWRAH','JODHPUR',2,981);

INSERT INTO RESERVATION.HISTORY VALUES
('BBC375-NSDF-4675','bijay@trainbook.com',10004,
DATE '2024-01-12','RANCHI','PATNA',1,550);

INSERT INTO RESERVATION.HISTORY VALUES
('BBC373-NSDF-4674','bijay@trainbook.com',10006,
DATE '2024-07-22','PATNA','DELHI',3,4352.25);

COMMIT;
```
STEP 5: Now Execute the below query one by one to check if the tables are created successfully
```SQL
SELECT * FROM ADMIN;
SELECT * FROM CUSTOMER;
SELECT * FROM TRAIN;
SELECT * FROM HISTORY;

```
----Admin---
 Default Username and Password for Admin are "admin@trainbook.com" and "admin123".
----User----
 Default Username and Password for User are "bijay@trainbook.com" and "bijay123".


### The Screenshots of some of the  webPages of this project are Here:


#### 1. Add Trains By Admin

<img src="screenshots/Add-Trains-By-Admin.png" alt="Add Trains By Admin" width="100%">

#### 2. Booked Ticket Information

<img src="screenshots/Booked-Ticket-Information.png" alt="Booked Ticket Information" width="100%">

#### 3. Book Trains

<img src="screenshots/Book-Trains.png" alt="Book Trains" width="100%">

#### 4. Change Password

<img src="screenshots/Change-Password.png" alt="Change Password" width="100%">

#### 5. Fare Enquiry

<img src="screenshots/Fare-Enquiry.png" alt="Fare Enquiry" width="100%">

#### 6. Login Page

<img src="screenshots/Login-Page.png" alt="Login Page" width="100%">

#### 7. National Ticket Booking Spot

<img src="screenshots/National-Ticket-Booking-Spot.png" alt="National Ticket Booking Spot" width="100%">

#### 8. Payment Gateway

<img src="screenshots/Payment-Gateway.png" alt="Payment Gateway" width="100%">

#### 9. Search Between Stations

<img src="screenshots/Search-Between-Station.png" alt="Search Between Stations" width="100%">

#### 10. Ticket Booking History

<img src="screenshots/Ticket-Booking-History.png" alt="Ticket Booking History" width="100%">

#### 11. User Profile

<img src="screenshots/User-Profile.png" alt="User Profile" width="100%">

#### 12. View Trains

<img src="screenshots/View-Train.png" alt="View Trains" width="100%">


---

## Developer & Maintainer

**Bijay Kund**  
Java Full Stack Developer

Customized and maintained TrainBook as a hands-on project
to strengthen Core Java, JDBC, Servlets, Oracle SQL,
and full-stack web development skills.


## Contributions & Feedback

Suggestions, feedback, bug reports, and project
improvements are always welcome.

---

⭐ If you find this project useful, consider giving
it a star on GitHub.

**Thank you for visiting TrainBook!**
