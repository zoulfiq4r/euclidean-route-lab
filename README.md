![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Algorithms-Graph_Theory_%26_TSP-informational?style=flat)
![Methods](https://img.shields.io/badge/Methods-Exact_%26_Heuristics-blue?style=flat)

# m1TSP2026 — Euclidean Traveling Salesperson Problem

Team: Two contributors

Course: Master 1 Computer Science — Graph Theory (LW3, December 2026)

## Overview
`m1TSP2026` is a Java implementation of the Euclidean Traveling Salesperson Problem (TSP) built on top of our Phase 1 graph library (`m1graphs2026`). Cities are modeled as vertices with 2D integer coordinates in the Euclidean plane, and the solver compares four Hamiltonian circuit strategies:
1. **Random Tour** (`randomHamiltonianCircuit`) — baseline random permutation of cities
2. **Nearest Neighbor** (`nearestNeighbourHamiltonianCircuit`) — greedy closest-unvisited city heuristic
3. **Optimal Tour** (`optimalHamiltonianCircuit`) — exact brute-force search over $(n - 1)!$ permutations
4. **MST-Based Tour** (`spanTreeBasedHamiltonianCircuit`) — 2-approximation via Prim's Minimum Spanning Tree (`primMinSpanTree`) and preorder traversal

**Team contribution:** Work was shared and responsibilities rotated across the graph library, TSP algorithms, visualization, and tests rather than being assigned to fixed individual owners.

---

## Prerequisites
- **Java Development Kit (JDK):** Java 17 or higher (verified on OpenJDK 25)
- Uses only the Java standard library and the included `m1graphs2026` package
- **GraphViz (`neato`)** *(optional)*: Required only to render the `.gv` tour and MST files exported by `TSPDemo` into PNG images (`neato -n -Tpng <file>.gv -o <file>.png`)

---

## Compilation
Run all commands from the project root directory (`graph26/`).

**Windows (PowerShell):**
```powershell
$sources = Get-ChildItem -Path src -Recurse -File -Filter *.java | ForEach-Object { $_.FullName }
$tests = Get-ChildItem -Path tests -Recurse -File -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $sources TestGraphsPW2.java $tests
```

**Linux / macOS (Bash):**
```bash
mkdir -p out
javac -d out src/m1graphs2026/*.java src/m1TSP2026/*.java src/utils/*.java TestGraphsPW2.java tests/*.java
```

---

## Execution & Usage
Run from the project root (`graph26/`) so relative paths to `data/` and `resources/` resolve properly:

- **Run the TSP Demonstration & Benchmarks:**
  ```bash
  java -cp out TSPDemo
  ```
- **Run the TSP Unit Test Suite (with assertions enabled):**
  ```bash
  java -ea -cp out TestTSP
  ```
- **Run the Phase 1 Graph API Regression Tests:**
  ```bash
  java -cp out TestGraphsPW2
  ```

## Visualizations

![Random-9 Optimal Tour](docs/random9_opt.png)
> **Figure 1a — Random-9 Optimal (298.714):** Exact brute-force tour on the 9-city instance.

![Random-9 Prim's MST](docs/random9_mst.png)
> **Figure 1b — Random-9 Prim's MST:** Minimum spanning tree built with squared Euclidean weights.

![Random-9 MST Tour](docs/random9_mst_tour.png)
> **Figure 1c — Random-9 MST Tour (387.452):** Preorder shortcut circuit from the MST.

![berlin52 Nearest Neighbor](docs/berlin52_nn.png)
> **Figure 2a — `berlin52.tsp` Nearest Neighbor (8980.92):** Greedy heuristic tour.

![berlin52 MST Tour](docs/berlin52_mst_tour.png)
> **Figure 2b — `berlin52.tsp` MST 2-Approximation (10403.86):** MST-based tour.
---

## Project Files

**TSP code**

The four files in `src/m1TSP2026/` make up Part 2:
- `TSP.java` reads city data, builds tours using four algorithms, and calculates the length of each tour.
- `NodeInPlane.java` represents one city and its position on the map.
- `PlanePosition.java` stores the $(x, y)$ coordinates of a city and calculates the distance to another position.
- `NodePrioQ.java` stores a city and its priority for Prim’s algorithm.

**Demo and tests**
- `tests/TSPDemo.java` runs the algorithms, prints their results for comparison, and exports GraphViz `.gv` files.
- `tests/TestTSP.java` checks that the algorithms produce valid tours with the expected distances.
- `TestGraphsPW2.java` runs the tests for the Part 1 graph library.

**Shared code, input files, and report**
- `src/m1graphs2026/` contains the graph, node, and edge classes from Part 1.
- `src/utils/GraphViz.java` helps draw graphs.
- `data/` contains `.tsp` files with city coordinates for Part 2.
- `resources/` contains `.gv` files used by the Part 1 tests.
