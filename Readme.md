# Java + MySQL Setup

## 📦 Requirements
- Java JDK (>= 11)
- MySQL Server running locally
- MySQL Connector/J (`mysql-connector-j-9.6.0.jar`)

## 📂 Project Structure
COLLEGE_MANAGEMENT_SYSTEM/
├── src/
│   └── Main.java
├── bin/
└── lib/
    └── mysql-connector-j-9.6.0.jar
```
## ▶️ Compile
On **Windows**:
```bash
javac -cp ".;lib/mysql-connector-j-9.6.0.jar" -d bin src/Main.java
```
## ▶️ Run
On **Windows**:
```bash
java -cp ".;bin;lib/mysql-connector-j-9.6.0.jar" Main 
```