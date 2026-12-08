# Security and Networks Lab (With Java in Linux Platform)
**Programme:** BSc CS with Cy. (II Year / IV Semester)  
**Academic Year:** 2026–2027  
**Department of Computer Science and Applications — SCSVMV**

---

## Pre-Requisite Environment Setup

1. **Check & Set WSL Version to 1 (Run in Windows PowerShell / CMD for direct LAN networking):**
   ```powershell
   wsl -l -v
   wsl --set-version Ubuntu-22.04 1
   ```
   *(WSL 1 shares the host Windows network interfaces directly, allowing LAN socket communication and UDP broadcasts without NAT port-forwarding).*

2. **Verify Java JDK & GitHub CLI Installation (Run in WSL Ubuntu Terminal):**
   ```bash
   java -version && javac -version && gh --version
   ```
   *(If missing, install them with: `sudo apt update && sudo apt install default-jdk gh -y`)*

3. **Configure Git Identity & GitHub CLI Authentication (One-Time Setup):**
   ```bash
   git config --global user.name "Your Name"
   git config --global user.email "your-email@example.com"
   gh auth login
   ```

---

## Student Lab Workflow & Submission Instructions

1. **Fork & Clone This Repository:**
   Replace `<INSTRUCTOR_USERNAME>/<REPO_NAME>` with the instructor's repository path:
   ```bash
   gh repo fork <INSTRUCTOR_USERNAME>/<REPO_NAME> --clone
   cd <REPO_NAME>
   ```

2. **Edit, Compile & Execute Each Exercise (`Ex1` to `Ex22`):**
   ```bash
   cd Ex1
   notepad.exe NetInterfaceInfo.java   # Or use: micro NetInterfaceInfo.java
   javac *.java && java NetInterfaceInfo
   ```

3. **Push Your Completed Code & Outputs to Your Fork:**
   ```bash
   git add .
   git commit -m "Completed Ex 1"
   git push
   ```
