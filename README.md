# Producer-Consumer Implementation

This project is an implementation of the classic **Producer-Consumer** synchronization problem in Java using threads and semaphores.

## Overview

The Producer-Consumer pattern is a classic concurrency problem that demonstrates thread synchronization and communication between multiple threads:

- **Producer Thread(s)**: Generates data and places it into a shared buffer (tampon)
- **Consumer Thread(s)**: Retrieves data from the shared buffer and processes it
- **Shared Buffer**: A fixed-size array that acts as the intermediary between producers and consumers

## Project Structure

```
src/
├── Prod.java       - Producer thread implementation
├── Cons.java       - Consumer thread implementation
└── Test.java       - Main test class and synchronization control
```

## How It Works

This implementation uses **semaphores** to manage synchronization:

- **nbElt**: Semaphore tracking the number of elements in the buffer
- **nbPlaceVide**: Semaphore tracking available empty spaces in the buffer
- **S**: Binary semaphore for mutual exclusion (critical section protection)

## Key Components

- **Cons.java**: Consumer class that acquires elements from the buffer
- **Prod.java**: Producer class that inserts elements into the buffer
- **Test.java**: Contains the shared buffer and synchronization semaphores

## Running the Project

Compile and run the Test class to start the producer-consumer simulation:

```bash
javac src/*.java
java -cp src Test
```

## Synchronization Mechanism

The implementation ensures:
1. **Mutual Exclusion**: Only one thread accesses the buffer at a time
2. **Buffer Bounds**: Producers wait if the buffer is full; consumers wait if it's empty
3. **Thread Safety**: All critical sections are protected with proper semaphore usage

---

**Language**: Java  
**Pattern**: Producer-Consumer (Bounded Buffer Problem)

