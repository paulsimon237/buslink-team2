# BusLink
 
![CI](https://github.com/<your-account>/buslink-<team>/actions/workflows/ci.yml/badge.svg)
 
Intercity bus ticket booking system for Cameroon, built as the SWE413 Software
Development case study. This repository holds **BusLink Counter**, the console
application used by agents at the ticket counter.
 
What it does:
 
- Agent login with a bcrypt-hashed password
- List trips, sell tickets paid by MTN MoMo, Orange Money or cash
- Simulated SMS with the booking code, printed e-ticket
- Check passengers in, cancel bookings (24-hour rule)
- Daily sales report per route
- `/health` endpoint for Docker, native installers (.msi / .exe / .deb)
---
 
## 1. Prerequisites
 
| Tool | Version | Check with |
| --- | --- | --- |
| JDK (Eclipse Temurin recommended) | 21 | `java -version` |
| Maven | 3.9 or newer | `mvn -version` |
| Git | any recent | `git --version` |
| Docker Desktop *(optional)* | any recent | `docker --version` |
| WiX Toolset 3.x *(Windows installer only)* | 3.14 | `candle -?` |
| fakeroot *(Linux .deb only)* | any | `fakeroot -v` |
 
`mvn -version` must report **Java 21**. If it shows an older version, set
`JAVA_HOME` to your JDK 21 folder and open a new terminal.
 
The first build downloads libraries from Maven Central, so you need internet
once. They are then cached in `~/.m2`.
 
---
 
## 2. Get the code
 
```bash
git clone https://github.com/andrew21-mch/buslink-demo-degree-project-ehist-phipt.git
cd buslink-demo-degree-project-ehist-phipt
```
 
Set your Git identity once per computer if you have not already:
 
```bash
git config --global user.name "Your Name"
git config --global user.email "you@example.com"
```
 
---
 
## 3. Build and test
 
```bash
mvn verify
```
 
This runs, in order:
 
1. **Checkstyle** (Google style), so the build fails on style errors
2. **Compile**
3. **51 JUnit 5 / Mockito tests**
4. **JaCoCo coverage check**, which fails if line coverage is below 70%
5. **Package** the executable JAR at `target/buslink-1.0.0.jar`
Expected end of output: `BUILD SUCCESS`.
 
Useful variants:
 
```bash
mvn test                 # tests only
mvn validate             # style check only
mvn clean package        # rebuild the JAR
```
 
Coverage report: open `target/site/jacoco/index.html` in a browser.
 
---
 
## 4. Run
 
### Counter menu
 
Run from a real terminal (not the IDE run window) so the password is hidden.
 
```bash
java -jar target/buslink-1.0.0.jar
```
 
On the **first run** you choose a password for the agent `counter`
(at least 8 characters). Only its bcrypt hash is saved, in
`<your home>/.buslink/config.properties`. On later runs you just log in.
 
```
1) List trips   2) Sell ticket   3) Check in   4) Cancel booking
5) Daily sales  0) Exit
```
 
Quick test: `1` to list trips, then `2` → `CASH` → `YDE-DLA-0800` → `12` →
`Ngum` → `677000111`. You get an SMS line and an e-ticket with a code such as
`BL-7Q2K`. Use that code with `3` (check in) or `4` (cancel).
 
The demo trips always leave two days from today, so cancellation works.
Bookings are kept in memory and are lost when you exit.
 
### Other modes
 
```bash
java -jar target/buslink-1.0.0.jar --version   # prints BusLink Counter 1.0.0
java -jar target/buslink-1.0.0.jar --server    # health check on http://localhost:8080/health
```
 
### Environment variables
 
| Variable | Needed for | Example |
| --- | --- | --- |
| `MOMO_API_KEY` | Paying with MTN or ORANGE (any value works in this simulated version) | `test-key` |
| `PORT` | `--server` mode, if 8080 is busy | `9090` |
 
Cash payments work without any variable. Never commit real keys.
 
```bash
# Linux / macOS / Git Bash
export MOMO_API_KEY=test-key
 
# Windows PowerShell (current window only)
$env:MOMO_API_KEY = "test-key"
 
# Windows, permanent (open a new window afterwards)
setx MOMO_API_KEY test-key
```
 
### Settings and logs
 
- Settings file: `<your home>/.buslink/config.properties` (server URL,
  counter name, agent username, password hash). It is created on the first run
  and kept across upgrades.
- Forgot the agent password? Empty the `agent.passwordHash=` line in that
  file and restart.
- See log lines: `java -Dorg.slf4j.simpleLogger.defaultLogLevel=info -jar target/buslink-1.0.0.jar`
---
 
## 5. Open in an IDE
 
- **IntelliJ IDEA:** File → Open → select the project folder → *Open as
  Project*. IntelliJ reads `pom.xml`. Set the project SDK to 21
  (File → Project Structure).
- **VS Code:** install the *Extension Pack for Java*, then File → Open Folder.
Run tests from the IDE with the green arrows next to each test class. Use
2-space indentation (Google style) or Checkstyle will fail the build.
 
---
 
## 6. Project structure
 
```text
src/main/java/cm/buslink/
├── App.java              console menu, wires everything together
├── HealthServer.java     GET /health for Docker
├── domain/               Trip, Bus, Seat, Route, Booking, BookingStatus,
│                         User, Passenger, Agent, Ticket (Builder)
├── booking/              BookingService, TripRepository, InMemoryTripRepository,
│                         PaymentGateway, BookingEvents + BookingListener (Observer)
├── payment/              PaymentStrategy + MTN / Orange / Cash (Strategy),
│                         PaymentFactory (Factory), PaymentService
├── notification/         SmsNotifier, VendorSmsAdapter (Adapter), VendorSmsClient
├── report/               SalesReport (observer)
├── security/             AgentRepository (bcrypt)
└── common/               CodeGenerator, Money, AppConfig (Singleton), PhoneNumbers
src/main/resources/       default-config.properties, simplelogger.properties
src/test/java/cm/buslink/ one test package per main package
.github/workflows/ci.yml  GitHub Actions: build, test, release, installers
Dockerfile                two-stage image, runs --server
packaging/                installer icons
```
 
---
 
## 7. Team workflow
 
`main` is protected: no direct pushes. Every change goes through a pull request
with one approval and a green CI check.
 
```bash
git switch main
git pull
git switch -c feature/<issue-number>-<short-name>    # e.g. feature/12-refund-report
# ... make changes ...
mvn verify                                           # must pass before you push
git add <files>
git commit -m "feat(booking): add refund report"
git push -u origin feature/12-refund-report
```
 
Then open a pull request into `main` on GitHub and describe **what** changed,
**why**, and **how to test** it. After approval, merge and delete the branch.
 
Commit message types: `feat`, `fix`, `test`, `docs`, `refactor`, `chore`.
 
Rules:
 
- One feature or fix per branch; keep pull requests small.
- New code comes with tests; coverage must stay at or above 70%.
- No secrets, passwords or API keys in the code or in commits.
- Pull often (`git pull origin main`) to avoid big merge conflicts.
---
 
## 8. Docker
 
```bash
docker build -t buslink:1.0.0 .
docker run -d -p 8080:8080 --name buslink buslink:1.0.0
curl http://localhost:8080/health        # {"status":"UP"}
docker stop buslink && docker rm buslink
```
 
---
 
## 9. Release and installers
 
**Release:** tag a version on `main`. CI builds the JAR and publishes a GitHub
Release, and also builds a Windows `.msi` and a Linux `.deb`.
 
```bash
git tag -a v1.0.0 -m "Release 1.0.0"
git push origin v1.0.0
```
 
The tag must match `<version>` in `pom.xml` (tag `v1.0.1` needs
`<version>1.0.1</version>` and `App.VERSION = "1.0.1"`).
 
**Build an installer locally** (`jpackage` only builds for the system it runs
on):
 
```bash
mvn clean package
mkdir -p dist && cp target/buslink-1.0.0.jar dist/
 
# Linux (.deb)
jpackage --type deb --name buslink-counter --app-version 1.0.0 \
  --input dist --main-jar buslink-1.0.0.jar --main-class cm.buslink.App \
  --icon packaging/buslink.png --linux-shortcut --dest installers
sudo apt install ./installers/buslink-counter_1.0.0_amd64.deb
```
 
```powershell
# Windows (.exe), in PowerShell, WiX installed
jpackage --type exe --name BusLinkCounter --app-version 1.0.0 `
  --input dist --main-jar buslink-1.0.0.jar --main-class cm.buslink.App `
  --icon packaging\buslink.ico --license-file LICENSE.txt `
  --win-console --win-menu --win-shortcut --win-dir-chooser `
  --win-upgrade-uuid 6f1c6b2e-1b0f-4b5e-9f0e-6b2b6d3c9a11 --dest installers
```
 
Keep the same `--win-upgrade-uuid` for every version so new installers
upgrade the old one.
 
---
 
## 10. Troubleshooting
 
| Problem | Fix |
| --- | --- |
| `mvn` / `java` not recognized | Add the JDK and Maven `bin` folders to PATH, set `JAVA_HOME`, open a new terminal. |
| `release version 21 not supported` | Maven is using an older JDK; fix `JAVA_HOME`. |
| `Could not resolve dependencies` | Check your internet or proxy and run again. |
| Checkstyle errors (`[Indentation]`, `[LineLength]`, ...) | Open the file and line shown and fix it: 2-space indent, max 100 characters, braces on every `if`, no `*` imports. |
| `Tests run: 0` | Test class is in `src/main` instead of `src/test`, or missing `@Test`. |
| `Error: MOMO_API_KEY is not set` | Set the variable (section 4) or pay with CASH. |
| Password visible while typing | You are in the IDE run window; use a real terminal. |
| `Address already in use` with `--server` | Port 8080 is busy: stop the other program or set `PORT`. |
| CI fails but local build passes | Run `mvn -B verify` locally and check `git status` for files you forgot to commit. |
| jpackage: WiX / fakeroot not found | Install WiX 3.x (Windows) or `sudo apt install fakeroot` (Linux). |
 
---
 
## Licence
 
MIT, see [LICENSE.txt](LICENSE.txt).
 
