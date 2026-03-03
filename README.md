# 🔐 Datamask Library

**Datamask Library** is a reusable Spring Boot starter library for masking
Personally Identifiable Information (PII) in API responses.

It allows each microservice to configure field-level masking rules using simple properties.

---
# 📸 See It In Action

### 1❌ Masking Disabled (`masking.enabled=false`)

`application.properties`:

```declarative
masking.enabled=false

masking.rules.password.type=FULL
masking.rules.password.character=X

masking.rules.ssn.type=PARTIAL
masking.rules.ssn.character=*
masking.rules.ssn.visibleCharacters=3

masking.rules.mobileNumber.type=PARTIAL
masking.rules.mobileNumber.character=#
masking.rules.mobileNumber.visibleCharacters=2
```

API Response:

```json
[
  {
    "id": 1,
    "name": "John Doe",
    "ssn": "123-45-6789",
    "mobileNumber": "8851549597",
    "email": "test@gmail.com",
    "password": "1234"
  },
  {
    "id": 1,
    "name": "Sachin Singh",
    "ssn": "973-45-6789",
    "mobileNumber": "9962923366",
    "email": "test2@gmail.com",
    "password": "passwordSample"
  }
]
```

### 2✅ Masking Enabled (`masking.enabled=true`)

`application.properties`:

```declarative
masking.enabled=true

masking.rules.password.type=FULL
masking.rules.password.character=X

masking.rules.ssn.type=PARTIAL
masking.rules.ssn.character=*
masking.rules.ssn.visibleCharacters=3

masking.rules.mobileNumber.type=PARTIAL
masking.rules.mobileNumber.character=#
masking.rules.mobileNumber.visibleCharacters=2
```

API Response:

```json
[
  {
    "id": 1,
    "name": "John Doe",
    "ssn": "********789",
    "mobileNumber": "########97",
    "email": "test@gmail.com",
    "password": "XXXX"
  },
  {
    "id": 1,
    "name": "Sachin Singh",
    "ssn": "********789",
    "mobileNumber": "########66",
    "email": "test2@gmail.com",
    "password": "XXXXXXXXXXXXXX"
  }
]
```

---

## 📦 Project Details

| Property            | Value              |
|---------------------|--------------------|
| Group ID            | `com.datamask`     |
| Artifact ID         | `datamask-library` |
| Version             | `1.0.0`            |
| Java Version        | 17                 |
| Spring Boot Version | 3.2.5              |

---

# 🚀 How to Use This Library

Since this library is **not published to Maven Central**, it must first be installed into your local Maven repository.

---

## ✅ Step 1: Clone the Repository

```bash
git clone https://github.com/kumarsachinnnn299/DataMasking.git
cd DataMasking
```

---

## ✅ Step 2: Install to Local Maven Repository

From the root directory of the project:

```bash
mvn clean install
```

This installs the JAR into your local Maven repository (`~/.m2/repository`).

---

## ✅ Step 3: Add Dependency in Your Microservice

In your Spring Boot application's `pom.xml`:

```xml

<dependency>
    <groupId>com.datamask</groupId>
    <artifactId>datamask-library</artifactId>
    <version>1.0.0</version>
</dependency>
```

Then refresh/reload Maven dependencies.

---

# ⚙️ Configuration

Masking rules are configured per microservice using `application.properties`.

---

## Enable Masking

```properties
masking.enabled=true
```

---

## Define Field Masking Rules

### 🔹 FULL Masking Example

Format

```declarative
masking.rules.<field>.type = FULL
masking.rules.<field>.character = <masking_character>
```

Example

```

masking.rules.password.type=FULL
masking.rules.password.character=X
```

Result:

```
password: XXXXXXXX
```

---

### 🔹 PARTIAL Masking Example

Format

```declarative
masking.rules.<field>.type = PARTIAL
masking.rules.<field>.character = <masking_character>
masking.rules.<field>.visibleCharacters = <number_of_visible_characters>
```

Example

```
masking.rules.ssn.type=PARTIAL
masking.rules.ssn.character=*
masking.rules.ssn.visibleCharacters=3
```

Result:

```
123456789 → ******789
```

---

### 🔹 Another Example

```properties
masking.rules.mobileNumber.type=PARTIAL
masking.rules.mobileNumber.character=#
masking.rules.mobileNumber.visibleCharacters=2
```

---

# 🧠 How It Works

- **Jackson-Powered Performance** ⚡: Unlike traditional masking libraries that rely on slow, heavy Java Reflection, this
  library hooks directly into Spring Boot's native JSON serializer (Jackson) via a `BeanSerializerModifier`. This means
  blazing-fast performance with virtually zero overhead.

&nbsp;

- **Zero-Touch Deep Traversal** 🌳: You don't need to write complex recursive logic to handle nested objects, arrays, or
  complex DTOs. Because it integrates right at the serialization layer, Jackson naturally walks through your entire data
  tree. When it spots a field name that matches your rules, it instantly swaps in our custom masking logic.

&nbsp;

- **Dynamic Rule Application** 🎯: The library reads your masking preferences directly from the host microservice's
  `application.yml` or `application.properties`. You map the exact field names (like `ssn` or `creditCard`), choose the
  strategy (`FULL` or `PARTIAL`), and the library applies it dynamically on the fly.

&nbsp;

- **Plug-and-Play Auto-Configuration** 🔌: Built as a true Spring Boot Starter, there are no complicated @Bean
  definitions to
  register or custom annotations to scatter across your code. Just drop the dependency in your pom.xml, set
  masking.enabled=true, and your data is instantly protected right before it is sent to the client!

No additional code changes are required in your microservices.

---

# 📌 Masking Rule Properties

| Property                                  | Description                                          |
|-------------------------------------------|------------------------------------------------------|
| `masking.enabled`                         | Enables/disables masking globally                    |
| `masking.rules.<field>.type`              | `FULL` or `PARTIAL`                                  |
| `masking.rules.<field>.character`         | Character used for masking                           |
| `masking.rules.<field>.visibleCharacters` | Number of visible trailing characters (PARTIAL only) |

---

# 🛠 Requirements

- Java 17+
- Spring Boot 3.x
- Maven

---

# 🔄 Updating the Library

If changes are made to the library:

```bash
mvn clean install
```

Then update the version in dependent services if needed.

---

# 📦 Recommended Future Improvement

For easier sharing across teams, consider publishing to:

- Maven Central
- GitHub Packages
- JitPack

This removes the need for manual `mvn install`.

---

# 👨‍💻 Author

Sachin Kumar Singh