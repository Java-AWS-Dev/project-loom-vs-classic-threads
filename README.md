# Scalability Showdown: Classic vs. Virtual Threads 🚀

This project demonstrates the massive scalability leap in **Java 21+** using **Project Loom (Virtual Threads)** compared to traditional Platform Threads.

### Key Takeaways:
- **Platform Threads**: Managed by the OS, ~1MB memory overhead each. Slower and resource-heavy.
- **Virtual Threads**: Managed by the JVM, ~Kilobytes of overhead. Can scale to millions of concurrent tasks.

### How to Run:
1. Ensure you have **JDK 21** or later installed.
2. Clone the repo and run `ScalabilityShowdown.java`.
3. Observe the console logs to see Virtual Threads mounting on carrier threads.
