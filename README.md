# 🌐 Network Monitoring Dashboard

A Java-based network monitoring application that continuously monitors multiple websites using DNS resolution, HTTP health checks, and latency measurement. The application displays real-time website status, logs failures, and supports configurable website monitoring through a configuration file.

---

## 🚀 Features

- DNS Resolution
- HTTP/HTTPS Health Checks
- Response Time (Latency) Measurement
- Concurrent Website Monitoring using ExecutorService
- Continuous Monitoring (Every 10 Seconds)
- Automatic Failure Logging
- Configurable Websites using `config.txt`

---

## 🛠️ Technologies Used

- Java
- HTTP/HTTPS
- DNS
- Git & GitHub
- IntelliJ IDEA

---

## 📂 Project Structure

```text
src
├── app
├── config
├── logger
├── model
├── network
└── scheduler
```

---

## ▶️ How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Ensure Java JDK is installed.
4. Add the websites to `config.txt`.
5. Run `Main.java`.

---

## 📸 Sample Output

```text
=================================================================================
Website              Status     Code       Latency      IP Address
=================================================================================
nutanix.com          UP         200        1032         192.146.154.70
google.com           UP         200         383         142.250.207.78
github.com           UP         200         143         20.207.73.82
oracle.com           UP         200        1142         138.1.33.162
=================================================================================
Refreshing in 10 seconds...
```

---

## 🚀 Future Enhancements

- Email/Slack Alerts
- CSV Report Generation
- Web Dashboard
- Historical Performance Analytics

---

## 👨‍💻 Author

**Suvith S Shetty**
