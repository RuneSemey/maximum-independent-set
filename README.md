# Exact Algorithms for Maximum Independent Set

Java implementation and experimental comparison of two exact branching algorithms for the **Maximum Independent Set (MIS)** problem on graphs with maximum degree 3.

Bachelor's project in Computer Science, University of Southern Denmark (SDU), December 2022. Individual project.
The algorithms are from Fomin and Kratsch, *Exact Exponential Algorithms* (Springer, 2010): mis2 (p. 27) and mis3 (p. 102).
The code is published **exactly as submitted**. See [Known issues](#known-issues).

## The problem

An *independent set* is a set of vertices in which no two vertices are adjacent. Finding the largest one is NP-hard, so exact algorithms run in exponential time. The aim of branching algorithms is to keep the exponential factor as small as possible.

## What the project contains

| File | Content |
|---|---|
| `Test.java` | The algorithms (`mis2`, `mis3`), a brute-force check (`dummy_mis`), the reduction rules and the experiment |
| `Graph.java` | Graph representation and a random graph generator for graphs with maximum degree 3 |
| `Node.java` | Vertex with up to 3 neighbours |
| `array_Holder.java` | Stack of removed vertices, used to restore the graph after each branch |
| `Counter.java` | Counts the number of branches |
| `report.pdf` | The project report (in Danish, with an English abstract): proofs of the branching rules, worst-case analysis and experiments |

### Algorithms
- **Reduction rules (both algorithms):** vertices of degree 0 and 1 are always taken into the solution without branching.
- **mis3:** a simple algorithm. It branches only on vertices of degree 3: either the vertex is in the solution (its neighbours are removed) or it is not. When only degree-2 vertices remain, the graph is a set of cycles, which is solved in polynomial time.
- **mis2:** more complex branching rules. It has extra reductions for degree-2 vertices (for example, when the two neighbours are adjacent), branches on degree-2 vertices, and uses the *mirror rule* when it branches on degree-3 vertices to remove more vertices per branch. The report proves the mirror rule from the rule that, if no maximum independent set contains a vertex, every maximum independent set contains at least two of its neighbours.

### Worst-case running time (from the report)
| Algorithm | Bound | How it was derived |
|---|---|---|
| mis2 | O(1.2721^n) | Worst branching vector (4,2) |
| mis3 | O(1.2905^n) | *Measure and conquer* with the weights from Fomin and Kratsch (p. 105) |

The report estimates that the actual running time of mis2 on graphs with maximum degree 3 is closer to O(1.1939^n). On these graphs, the degree-2 branching does most of the work.
- **dummy_mis:** a simple exhaustive algorithm, used to check that the two algorithms find the correct size on small graphs.

### Graph representation
The vertices are kept in four doubly linked lists, one per degree (0–3). The algorithms can therefore pick a vertex of a given degree in constant time. When a vertex is removed, its neighbours are moved to the list for their new degree. When a branch is finished, the removed vertices are put back from a stack, so the graph is restored without being copied.

## How to run

Requires a JDK (tested with Java 21).

```sh
javac *.java
java Test
```

The program:
1. runs both algorithms on a small hand-built graph,
2. runs both algorithms on a random graph with 60 vertices and prints the size of the set and the number of branches,
3. runs the experiment and writes the results to `A.txt` (dense graphs: 1.5n edges) and `B.txt` (sparse graphs: n edges). For each graph size from 10 to 100 vertices, it uses 10 random graphs.

The graphs are random, so the numbers vary from run to run.

## Results

Average number of branches from one run (fewer is better):

| Vertices | Dense: mis3 | Dense: mis2 | Sparse: mis3 | Sparse: mis2 |
|---|---|---|---|---|
| 20 | 82 | 56 | 1 | 3 |
| 60 | 3,785 | 1,686 | 6 | 7 |
| 100 | 93,818 | 30,973 | 7 | 9 |

**Conclusion of the report:**
- **Dense graphs:** mis2 is clearly faster, both in theory and in the experiments. The more complex branching rules pay off when most vertices have degree 3.
- **Sparse graphs:** the two algorithms are about equally good, with a slight edge to mis3. When most vertices have degree 2, it helps that mis3 does not branch on them.
- **Worst-case bounds:** the theoretical bounds were far higher than the measured numbers, because the analysis does not capture how much the reduction rules shrink the graph. A *measure and conquer* analysis of mis2 is suggested as further work.

## Known issues

I found these issues when I re-ran the code in 2026. The report says that mis2 and mis3 were checked against the brute-force algorithm for graphs with fewer than 70 vertices. The bug below meant that only mis2 was actually checked. They are not fixed, so the code stays as submitted.

- **mis3 is not always correct.** Compared with the brute-force check, mis3 returned the wrong size in 3 of 200 random graphs with 10–50 vertices. mis2 was correct in all 200.
  - The likely cause: the final step of mis3 assumes that only cycles remain. However, the loop that removes degree-2 vertices does not run the degree-1 reduction again between steps. Paths can therefore be left, and a path is not always solved optimally this way.
- **The built-in check missed this.** In `Test.data()`, the check compares `rmis2[l][j]` with itself instead of with `rmis3[l][j]`. Only mis2 is checked against the brute-force result.
- `Graph.removeNode`, case 3, probably sets `begin2` where it should set `begin3`.
- Code style is that of a student project: Danish comments, little encapsulation, and no unit tests.
