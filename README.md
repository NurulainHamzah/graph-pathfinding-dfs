# Graph Path Finding System (DFS)

A Java-based application that demonstrates graph traversal using the Depth-First Search (DFS) algorithm and its real-world application in a transportation system.

---

## 📌 Overview

This project implements a path-finding algorithm using DFS to determine whether a path exists between two vertices in a graph.

It is further enhanced with a **City Transportation System**, where cities are modeled as nodes and connections as edges, allowing users to explore routes and travel information.

---

## 🚀 Features

### Core (DFS)
- Depth-First Search (DFS) path finding
- Detects path between source and destination
- Backtracking-based path construction

### Enhancement (Transportation System)
- City-based graph representation
- Route finding between cities
- Distance calculation
- Travel duration estimation (Car, Train, Flight)
- Search history tracking

---

## 🛠 Technologies Used
- Java
- Graph Data Structures (Adjacency List)
- DFS Algorithm
- Dijkstra Algorithm (for enhancement)

---

## 📂 Project Structure
```text
src/
├── dfs/
├── transportation/
```

2. Run:
```java
java src.transportation.CityTransportationApp
```

---

## 📸 Sample Output

![Output](graph-pathfinding-dfs/screenshots/output1.png)

![Output](graph-pathfinding-dfs/screenshots/output2.png)

---

## 💡 Key Concepts Demonstrated

- Graph traversal (DFS)
- Recursion and backtracking
- Path finding logic
- Data structures (HashMap, List, PriorityQueue)
- Real-world application of algorithms

---

## ⚠️ Note

DFS is used for path finding as required in the assignment.  
Dijkstra’s algorithm is applied in the enhanced module to compute shortest paths and travel distances.

---

## 📚 Learning Outcome

- Understanding DFS traversal deeply
- Applying algorithms in real-world scenarios
- Designing modular and structured Java programs


