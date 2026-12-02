# Backend Performance Troubleshooting

## 21. How would you identify a performance bottleneck in a Spring Boot application?

Reproduce the issue with a controlled workload and identify affected
endpoints and time windows. Compare request rate, error rate, and latency
percentiles with JVM CPU, heap and GC, thread activity, connection-pool
utilization, and database query latency. Use traces, logs, thread dumps, and
profiling to narrow down the slow code path or dependency. Form a measurable
hypothesis, make a focused change, and rerun the same workload to verify the
improvement and check for regressions.

## 22. What happens when a database connection pool or application thread pool is exhausted?

When a **database connection pool** is exhausted, requests needing a
connection wait until one is released or a timeout occurs. Latency increases,
and timeouts or errors may follow. When an **application thread pool** is
exhausted, new work may queue, be rejected, or run in the calling thread,
depending on configuration. This can increase latency, consume resources, and
cause cascading failures. Check pool utilization, queue depth, wait time,
timeout/rejection counts, and downstream query duration. Increasing pool
sizes without checking database or CPU capacity can make overload worse.

## 23. An API works fine with 10 users but becomes slow with 1,000 users. How would you troubleshoot?

Use a gradual, repeatable load ramp and compare measurements at 10 users with
those at the point latency starts to rise. Check JMeter generator capacity
first, then correlate latency and errors with application CPU, heap and GC,
active/queued threads, connection-pool waits, database queries, and external
dependencies. Use traces and profiling to find where time accumulates.
Determine whether the limit is capacity, contention, a queue, or a downstream
service; change the identified constraint and validate at the target load.

## 24. How do you identify whether an API is CPU-bound, memory-bound, or I/O-bound?

- **CPU-bound:** CPU remains high while throughput plateaus or latency rises;
  profiling shows substantial computation. Check hot methods and runnable
  thread stacks.
- **Memory-bound:** Heap or container memory approaches its limit, GC becomes
  frequent or costly, or memory grows without settling. Inspect GC data and
  heap dumps.
- **I/O-bound:** CPU may be relatively low while requests wait on databases,
  network calls, disk, locks, or pool queues. Use traces, wait-state/thread
  information, and dependency metrics to locate the wait.

These can overlap. Use several signals and a representative workload rather
than inferring the bottleneck from one metric.

## 25. How do you integrate JMeter performance tests into a Jenkins CI/CD pipeline?

Store the JMeter test plan and supporting data with the project, and configure
Jenkins with a controlled test environment and JMeter CLI installation or
container image. Run a short, bounded test against a safe environment, write
JTL results to a build-specific location, generate a dashboard, and archive
the artifacts. Add explicit thresholds for errors and latency percentiles and
fail or mark the build unstable when they are exceeded. Separate quick
performance checks from longer scheduled tests; avoid disruptive, high-load
tests against production by default.

Example CLI invocation:

```bash
jmeter -n -t test-plan.jmx -l results.jtl -e -o dashboard-report/
```

Make the report directory unique per build or clean it before running, since
JMeter requires the HTML report output directory to be empty. Do not put
credentials in the test plan or publish sensitive test data in build
artifacts.
