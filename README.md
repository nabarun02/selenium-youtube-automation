# **YouTube Automation Test Suite 🎬🧪**

This project is an automation framework I built using **Java, Selenium WebDriver, TestNG**, and **Gradle**.
The goal was to automate different sections of YouTube, extract useful information, and experiment with data-driven testing using Excel.

I’ve added a wrapper methods for common WebDriver actions, along with explicit waits and JS scroll helpers to make the tests more stable.

---

## **What this project covers 🚀**

### **1. Basic navigation**

* Launch YouTube and verify that the landing URL is correct.
* Scroll to the bottom and open the **About** page.
* Read and print the message shown there.

### **2. Films / Movies section 🎥**

* Open the **Films** tab.
* Scroll the “Top Selling” carousel all the way to the right.
* Check if the movie has a maturity rating like **A**.
* Soft-assert that at least one known category exists (Comedy, Animation, Drama, etc.).

### **3. Music section 🎵**

* Navigate to the **Music** tab.
* Look at the first section and pick the right-most playlist.
* Print its name.
* Soft-assert that the playlist contains **≤ 50 tracks**.

### **4. News section 📰**

* Open the **News** tab.
* Fetch the first three “Latest News Posts”.
* Print the title and body of each post.
* Add up the number of likes across all three posts (handles missing likes as zero).

### **5. Data-driven search (Excel-based) 📊**

* Read search terms from `src/test/resources/data.xlsx`.
* Search each item on YouTube.
* Scroll through the videos and sum their view counts until the total reaches **10 Crore (100M)**.
* Handles view formats like **K**, **M**, **B**, etc.

---

## **Tech Stack ⚙️**

* Java
* Selenium WebDriver 4
* TestNG
* Gradle
* Apache POI (Excel)
* JavaScriptExecutor

---

## **Project Structure 📁**

```
src
 └── test
     ├── java
     │   └── demo
     │        ├── utils
     │        │     ├── ExcelDataProvider.java
     │        │     └── ExcelReaderUtil.java
     │        ├── wrappers
     │        │     └── Wrappers.java
     │        └── TestCases.java
     └── resources
           ├── data.xlsx
           └── testng.xml
```

---

## **How to Run 🏃‍♂️**

### **Using Gradle**

```sh
./gradlew test
```

Reports will be generated under:

```
build/reports/tests/test
```

### **Running a single test**

You can run or debug individual tests directly from your IDE (VS Code / IntelliJ) using the TestNG runner.

---

## **Excel DataProvider 📘**

The search terms used in Test Case 05 come from:

```
src/test/resources/data.xlsx
```

`ExcelReaderUtil` reads the file and provides the data to TestNG via an `Object[][]`.

---

## **Notes 📝**

* YouTube's UI changes frequently, so some selectors may need updates from time to time.
* Explicit waits + small scroll steps help stabilize lazy-loaded sections.
* The framework is intentionally lightweight—only the wrappers that were actually needed are implemented.

---
