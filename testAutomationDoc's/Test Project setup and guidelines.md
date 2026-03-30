# Test Project Setup and Guidelines

---

## 1. Git Setup and Installation

### Get Repository Access

Get access to the Azure Repo URL:

```
https://tfs.realpage.com/tfs/Realpage/Starter%20Kits/_git/TAF_JavaStarterKit
```

### Clone the Repository

1. Navigate to the repository in your Azure account.
2. On the right-hand side of the web page, find the area labeled **"HTTPS clone URL"**.
3. Copy the URL and use it with `git clone`:

```bash
git clone https://tfs.realpage.com/tfs/Realpage/Starter%20Kits/_git/TAF_JavaStarterKit
```

Git will copy down the repository (both commits and commit history) to your system. It will also add a Git remote called `origin` that points back to the forked repository in your Git account.

This allows you to push changes back up using:
- `git commit` — to add commits locally
- `git push` — to push to the forked repository

### Add Upstream Remote

To use the **branch workflow**, add a Git remote pointing back to the original repository using the `upstream` command.

### Branch Workflow

1. **Create and checkout a feature branch:**
   ```bash
   git checkout -b <new-branch-name>
   ```

2. **Make changes** to the files.

3. **Commit your changes** to the branch:
   ```bash
   git add .
   git commit -m "your commit message"
   ```

4. **Push changes** to the remote:
   ```bash
   git push origin new-feature
   ```

5. Once pushed, GitHub/Azure will prompt you to **create a pull request**.

6. The maintainers of the original project can use this pull request to pull changes across and, if approved, **merge them** into the main repository.

---

## 2. Java and Eclipse Installation

### Java JDK Setup

Maven requires the JDK. Install **Java JDK 1.8** if not already installed.

#### Verify Java Installation

1. Open Command Prompt.
2. Run:
   ```bash
   java -version
   ```
3. It should display your installed Java version. If it does, Java is installed and ready.

#### Install Java JDK (if not available)

1. Download from: <https://www.oracle.com/technetwork/java/javase/downloads/index.html>
2. Click on the **JDK download** button.
3. On the Java SE Development Kit 8 Downloads page:
   - Tick **"Accept License Agreement"**
   - Click on the `.exe` link to download JDK based on your OS:
     - **Windows x86** for 32-bit
     - **Windows x64** for 64-bit
4. Run the downloaded `.exe` file.
5. Click **Next** on each step using default selections.
6. Wait for installation to complete.

### Set JAVA_HOME Variable in Windows

#### Locate JDK Installation Folder

1. Go to `C:\Program Files\Java`.
2. Find the JDK folder with version number (e.g., `jdk1.8.0_45`).
3. Double-click on it and copy the folder path.
   - Example: `C:\Program Files\Java\jdk1.8.0_45`

#### Set JAVA_HOME

1. Right-click on **My Computer** → Select **Properties**.
2. Click on **Advanced system settings**.
3. Select the **Advanced** tab → Click **Environment Variables**.
4. Under **System Variables**, click **New**:
   - **Variable name:** `JAVA_HOME`
   - **Variable value:** Path to JDK folder (e.g., `C:\Program Files\Java\jdk1.8.0_45`)
5. Click **OK** to close all dialogs.

#### Set Path Variable for Java

1. Open **Environment Variables** dialog (as described above).
2. Under **System Variables**, select the `Path` variable.
3. Click **Edit**.
4. At the end of the Path value, add a semicolon (`;`) followed by the JDK `bin` folder path:
   - Example: `;C:\Program Files\Java\jdk1.8.0_45\bin`
5. Click **OK** to close all dialogs.

#### Verify Installation

1. Open Command Prompt.
2. Run:
   ```bash
   java -version
   ```
3. It should display your installed Java version.

---

### Eclipse Tool Installation

1. Download Eclipse for Java Developers from: <http://www.eclipse.org/downloads/>
2. Extract and save it to any drive.
3. Run `eclipse.exe` directly — no installation needed.

---

## 3. Creating a Sample Maven Project

### In Eclipse

1. Choose **New Project** → **Maven Project** → Tick **"Create a simple project"** → **Next**.
2. Provide:
   - **Group ID:** e.g., `com.XName`
   - **Artifact ID:** e.g., `AO_Project` (this is the project name)
   - Optionally supply a **name** and **version** (e.g., `1.0`)
3. Click **Finish**.

### Configure POM.xml

1. In Eclipse, go to the new project folder and open `pom.xml`.
2. Switch from the **Overview** tab to the **pom.xml** tab to view the XML.
3. Create `<dependencies>` tags before the `</project>` tag.

### Add Dependencies from Maven Repository

1. Open <https://mvnrepository.com/>.
2. Search for required libraries (Selenium, RestAssured, etc.).
3. Copy the POM entries from the website.
4. Paste them inside the `<dependencies>` section of your `pom.xml`.

---

## 4. AO Automation Framework Setup and Design

### Overview

The AO Automation Framework is developed in **Java** with:
- **Page Object Model (POM)**
- **Data-Driven** approach
- **TestNG** framework

Both **UI automation** and **API automation** are included.

### Project Setup

1. **Import** the project into Eclipse.
2. After importing, the project structure will appear in the Project Explorer.

### Key Components

| Component | Description |
|---|---|
| **POM.xml** | Contains all required dependencies (Selenium drivers, RestAssured, etc.) |
| **Maven Dependencies** | Added dependencies appear in the Maven Dependencies folder |
| **Test Data** | Driven from Excel, segregated by environment (dev, sat, prod, etc.) |
| **Pages Package** | Contains Selenium code, element locators, and reusable methods (`src/test/java`) |
| **Scripts Package** | Contains the actual test execution scripts |
| **Webdriver Package** | Maintains WebDriver extensions |
| **Properties Files** | Store fixed data (URLs, Excel sheet names, etc.), segregated by environment |
| **Utilities Package** | Contains helpers for Excel reading, test data reading, DB validation, etc. |

### Test Execution

1. Tests are designed with the **TestNG** framework.
2. Execution is handled from the **TestRunner** folder containing XML files where all tests are defined.
3. Right-click the XML file and select **Run as TestNG Suite**.

#### Parallel Execution

Add a `thread-count` attribute in the TestNG XML to enable parallel execution:

```xml
<suite name="Suite" parallel="tests" thread-count="3">
  <!-- test definitions -->
</suite>
```

### Test Reports

- After execution, reports are stored in the **Reports** folder with date and time.
- Open `index.html` in a browser to view the execution report and test results.
