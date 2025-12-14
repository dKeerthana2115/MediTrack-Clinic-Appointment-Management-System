# 📘 Setup_Instructions.md  
**Install & Configure Java (JDK/JRE) on Windows**

---

# 1. Download the JDK

   Modern Java distributions include both **JDK + JRE**, so you only need to install the JDK.

   ### Steps:
   1. Visit an official JDK download page:
      - Oracle JDK

   2. Select a version (Java 17 or 21).

   3. Download the **Windows x64 Installer (.msi or .exe)**.

---

# 2. Install the JDK

   1. Run the installer.  
   2. Click **Next** → use default installation path.  
   3. Click **Install**.  
   4. Finish the setup.

      ![alt text](image-2.png)

---

# 3. Configure Environment Variables

   ## 3.1 Set `JAVA_HOME`

   1. Open **Start Menu → search "Environment Variables"**  
      Select **Edit the system environment variables**.

   2. Click **Environment Variables**.

   3. Under **System variables** → click **New**:
      - **Variable name:** `JAVA_HOME`
      - **Variable value:** path of your JDK installation, for example:

      ![alt text](image.png)

   ## 3.2 Add Java to PATH

   1. In **System variables**, select **Path** → click **Edit**.

   2. Click **New** and enter:

   %JAVA_HOME%\bin

     ![alt text](image-1.png)

   ---

# 4. Verify Installation

   Open Command Prompt and run:

   java -version

   Check compiler:

   javac -version


   
   
 

