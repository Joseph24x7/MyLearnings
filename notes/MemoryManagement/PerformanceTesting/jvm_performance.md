# JVM and Java Performance

## 11. What is Garbage Collection? How does it affect application performance?

Garbage Collection (GC) reclaims heap memory occupied by objects that are no
longer reachable. It manages memory automatically, but consumes CPU and may
pause application work depending on the collector and workload. Excessive
allocation, a small heap, or retained objects can increase GC frequency or
pause time and reduce throughput. Inspect GC logs and JVM metrics alongside
heap occupancy, allocation rate, pause duration, and application latency
before changing heap or collector settings.

## 12. How do you investigate high CPU utilization in a Java application?

Determine whether CPU is high in the JVM process, host/container, or both, and
correlate it with traffic and latency. Capture several thread dumps while CPU
is elevated and identify repeatedly active stacks. Use a profiler or Java
Flight Recorder (JFR) to attribute CPU to methods. Check GC activity, request
volume, hot loops, excessive serialization, and thread contention. Compare
with a healthy baseline, make a focused change, and retest.

## 13. How do you identify memory leaks in Java applications?

Look for heap usage that continues to rise across comparable load and GC
cycles, rather than a temporary allocation increase. Inspect heap occupancy
and GC metrics, then capture heap dumps and compare them with a heap analyzer.
Find object types and retaining paths that grow unexpectedly, such as
unbounded caches, collections, listeners, or `ThreadLocal` values. Confirm the
retention path and retest after the fix.

## 14. What is a Thread Dump? How do you identify thread-related issues using it?

A thread dump is a snapshot of JVM threads, their states, and stack traces.
Take multiple dumps several seconds apart during the issue. Repeated
`RUNNABLE` stacks can indicate CPU work; threads blocked on the same lock can
indicate contention; many waiting threads may indicate a saturated downstream
resource or pool. Check deadlock reports and correlate thread names and stacks
with application pools and request paths. A single dump is only a snapshot,
not proof of the root cause.

## 15. What is the difference between Heap Dump and Thread Dump?

A **heap dump** captures objects in JVM memory and references between them; it
helps investigate memory retention and leaks. A **thread dump** captures
thread states and call stacks at a point in time; it helps investigate
blocking, deadlocks, and thread activity. Heap dumps can be large and contain
sensitive data, so protect and share them appropriately.
