Got it — here’s a **practical README-style `.md` file** focused on:

* getting OpenAI API key
* configuring it
* running your code

---

```md
# 🚀 Trip Planner Agent (Java + LangChain4j)

A simple **multi-agent trip planner** using:

- OpenAI (GPT-4o)
- LangChain4j
- Planner + Critic pattern

---

## 📌 Prerequisites

- Java 17+
- Maven / Gradle project
- IntelliJ IDEA (recommended)
- OpenAI API key

---

## 🔑 Step 1: Get OpenAI API Key

1. Go to:
   👉 https://platform.openai.com/api-keys

2. Login or create account

3. Click **"Create new secret key"**

4. Copy the key (looks like):
```

sk-xxxxxxxxxxxxxxxx

````

⚠️ You will NOT be able to see it again

---

## 💳 Step 2: Enable Billing

OpenAI API is **not free by default**

1. Go to:
👉 https://platform.openai.com/account/billing

2. Add payment method

3. (Optional) Set usage limit

---

## ⚙️ Step 3: Add API Key to Code

Update this line in your code:

```java
public static String apiKey = "Your Open api key";
````

Replace with:

```java
public static String apiKey = "sk-xxxxxxxxxxxxxxxx";
```

---

## 🔐 (Recommended) Use Environment Variable

Instead of hardcoding:

### Mac / Linux

```bash
export OPENAI_API_KEY=sk-xxxxxxxx
```

### Windows

```cmd
setx OPENAI_API_KEY "sk-xxxxxxxx"
```

Then update code:

```java
String apiKey = System.getenv("OPENAI_API_KEY");
```

---

## 📦 Step 4: Add Dependencies

### Maven

```xml
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-openai</artifactId>
    <version>LATEST_VERSION</version>
</dependency>
```

---

## ▶️ Step 5: Run the Application

### Option 1: IntelliJ

* Open `TripPlannerAgent.java`
* Click ▶️ Run

---

### Option 2: Terminal

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="org.nirmal.agentic.ai.patterns.trip.planner.TripPlannerAgent"
```

---

## 🔁 What Happens When You Run

1. Planner agent generates trip plan
2. Critic agent reviews it
3. If score < threshold → plan is improved
4. Loop runs up to 3 times
5. Final plan is printed

---

## 🧩 Example Input

```text
I want to visit Jersey city. I will departure from Sane Diego and date 21 march 2026
```

---

## 📊 Output

Console will show:

```
ROUND 1 PLAN
ROUND 1 REVIEW

ROUND 2 PLAN
ROUND 2 REVIEW

FINAL APPROVED PLAN
```

---

## ⚠️ Common Issues

### ❌ Invalid API Key

* Check key format
* Ensure no extra spaces

---

### ❌ Quota / Billing Error

* Add payment method
* Check usage limits

---

### ❌ No Response / Timeout

* Check internet
* Verify API key
* Reduce logging if needed

---

## 💡 Tips

* Use separate models:

  * Planner → temperature 0.7
  * Critic → temperature 0.1

* Normalize input:

  * Fix typos like `Sane Diego`

* Improve stop condition:

  ```java
  weather >= 7 && cost >= 7 && practicality >= 7
  ```

---

## ⚠️ Disclaimer

This is a learning example and not production-ready.

```

---

If you want, I can next:
- add **Gradle version**
- convert this into **full GitHub README with badges**
- or add **diagram + screenshots for LinkedIn/GitHub**

Just tell 👍
```
