# Zonexa Selenium login

A beginner-friendly Java Selenium example with sequential XPath actions.

## Flow

1. Open Chrome and the configured development URL.
2. Enter email and password, then click Login.
3. Click email Verify, enter the development OTP, then submit.
4. Click mobile Verify, enter the development OTP, then submit.
5. Wait for the dashboard and the Admin Management link before printing PASS.

The example uses the fixed development OTP `1234` for both checks. It is intended for an authorized development environment configured for that test OTP. It does not retrieve real email or SMS codes. Chrome stays open after the program finishes.

## Run in Eclipse

Requirements: JDK 17 or newer, Google Chrome, and Maven support in Eclipse.

1. Choose **File > Import > Maven > Existing Maven Projects**.
2. Select this directory, which contains `pom.xml`, and finish the import.
3. Open `src/main/java/logintwostep/SimpleLogin.java`.
4. Choose **Run > Run Configurations > Java Application** and create a configuration for `logintwostep.SimpleLogin`.
5. On **Environment**, add:

   | Variable | Value |
   | --- | --- |
   | `ZONEXA_DEV_URL` | Your authorized development site URL |
   | `ZONEXA_DEV_ADMIN_EMAIL` | Your development account email |
   | `ZONEXA_DEV_ADMIN_PASSWORD` | Your development account password |

6. Click **Apply**, then **Run**.

Alternatively, set the same environment variables in your terminal and run:

```text
mvn compile exec:java
```

Credentials are read from the environment. Do not add passwords or exported Eclipse launch configurations to Git.

## Validation

The exported source is checked by compilation. The original login-only flow previously reached the verification page. This exported full email-and-mobile verification flow has not been executed end to end; compilation alone does not establish a browser pass. If the application markup changes, update the corresponding XPath locators.
