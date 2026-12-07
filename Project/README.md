# Electricity Bill Calculator and Management System

একই Java 17+ অ্যাপ থেকে Console অথবা Swing GUI চালানো যায়। দুই মাধ্যম একই `UserLogin`, feature service এবং `data/` ফাইল ব্যবহার করে। কোনো external library বা database লাগে না।

## VS Code-এ চালানো

1. Java 17 বা তার পরের JDK ইনস্টল করে VS Code-এ **Extension Pack for Java** যোগ করুন।
2. এই project folder-টি VS Code-এ খুলুন। সব source file `src/`-এ, package declaration ছাড়া।
3. PowerShell terminal-এ project root থেকে চালান:

```powershell
javac -encoding UTF-8 -d out src\*.java
java -cp out Main
```

Menu-তে `1` দিলে Console, `2` দিলে GUI, `0` দিলে exit। GUI সরাসরি চালাতে:

```powershell
java -cp out Main
```

এরপর GUI mode নির্বাচন করুন। JDK-এর Swing এবং cryptography classes-ই ব্যবহৃত হয়েছে।

## ফাইলগুলো কী করে

| ফাইল | দায়িত্ব |
|---|---|
| `Main.java` | Console/GUI mode বেছে নেয় এবং shared services তৈরি করে |
| `UserLogin.java`, `PasswordManager.java`, `User.java` | account, session, PBKDF2 password hash, OTP reset |
| `FileManager.java` | Base64-escaped text record পড়া/লেখা, malformed row বাদ দেওয়া |
| `Customer.java`, `Electricity_Usage.java`, `Electricity_Bill.java` | customer, meter reading, bill model |
| `BillCalculator.java` | progressive slab এবং VAT গণনা (`BigDecimal`) |
| Seven feature files | customer, usage, bill, receipt, search, history ও report service |
| `ConsoleMenu.java` | console input এবং back/cancel navigation |
| `GUIController.java`, `LoginFrame.java`, `RegistrationFrame.java`, `ForgotPasswordFrame.java`, `DashboardFrame.java` | Swing login, account forms এবং feature pages |
| `InputValidator.java`, `Feature.java` | reusable validation এবং common feature base |

প্রতিটি customer, usage, bill record-এ owner username থাকে; feature services কেবল বর্তমান user-এর record দেখায়। Data folder এবং চারটি text file প্রথম চালনায় তৈরি হয়। Password plain text-এ রাখা হয় না। OTP শুধু demonstration-এ দেখানো হয়; file-এ লেখা হয় না।

## Feature ও billing

ঠিক সাতটি electricity feature class রয়েছে: `Customer_Registration`, `Enter_Electricity_Usage`, `Calculate_Electricity_Bill`, `View_Bill_Details`, `Search_Customer`, `Bill_History`, `Electricity_Bill_Summary_Report`। প্রতিটি GUI page-এ dashboard-এ ফেরার বোতাম আছে; Console-এ multi-step input চলাকালে `B` দিলে বর্তমান কাজ বাতিল হয়।

Tariff demonstration rate: প্রথম 75 unit × 5.00; পরের 125 × 6.50; পরের 100 × 7.50; পরের 100 × 8.00; এরপর × 9.00। Fixed charge 50, service charge 20, VAT 5%; `BillCalculator` constructor-এ এগুলো বদলানো যায়। এগুলো সরকারি tariff নয়।

Example: 250 unit হলে energy charge = 75×5 + 125×6.50 + 50×7.50 = 1,562.50; subtotal = 1,632.50; VAT = 81.63; total = 1,714.13.

## OOP-এর উদাহরণ

| ধারণা | Implemented in | উদাহরণ |
|---|---|---|
| Encapsulation | `User`, `Customer`, `Electricity_Bill` | private fields এবং getters |
| Inheritance | সাত feature file এবং `Feature` | প্রতিটি feature `Feature`-কে extend করে |
| Polymorphism | feature collection/services | feature object-গুলো `Feature` reference হিসেবে ব্যবহারযোগ্য; `getName()` override করে |
| Abstraction | `Feature` | abstract `getName()` দিয়ে সাধারণ feature contract |
| Class এবং Object | সব model/service/controller | Main একই business class-এর object বানিয়ে CLI ও GUI-তে ব্যবহার করে |

## Persistence যাচাই

একটি account register করে application বন্ধ করুন; আবার চালু করে login করুন। Customer যোগ করুন, usage (month/year ও meter reading) সংরক্ষণ করুন, bill calculate করুন। বন্ধ করে পুনরায় login করে customer search, receipt, history এবং report দেখুন। রেকর্ড `data/users.txt`, `customers.txt`, `electricity_usage.txt`, `electricity_bills.txt`-এ থাকে। এই ফাইলগুলো মুছলে সংশ্লিষ্ট তথ্য হারাবে।

## Compile verification

এই source-গুলো `javac` দিয়ে compile করা হয়েছে (Java 26 runtime/compiler; source syntax Java 17 compatible)। এখানে GUI হাতে চালিয়ে যাচাই করা হয়নি।
