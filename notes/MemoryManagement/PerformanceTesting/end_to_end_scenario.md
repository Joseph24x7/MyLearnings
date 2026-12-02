# End-to-End Performance Scenario: Spring Boot Service Under Load

## Scenario

A Spring Boot microservice normally handles 100 RPS with a 200 ms response
time. During JMeter testing at 1,000 RPS:

- API response time increases to 5 seconds.
- CPU utilization reaches 95%.
- JVM heap usage increases continuously.
- GC activity increases.
- The database connection pool reaches maximum capacity.

## How would you investigate?

1. **Validate the test and its scope.** Confirm achieved request rate, errors,
   percentile latencies, ramp-up, and request mix in JMeter. Check that load
   generators are not CPU-, memory-, or network-bound. Use an authorized test
   environment and coordinate the test window.
2. **Build a shared timeline.** Align JMeter results with application,
   database, and infrastructure metrics. Compare when latency, CPU, heap
   growth, GC, and pool saturation begin instead of treating each metric as
   an isolated problem.
3. **Find where requests spend time.** Use traces to distinguish application
   work from database and other dependency waits. Inspect pool active, idle,
   pending, and timeout metrics, and identify slow or excessive queries.
   Capture thread dumps during the slowdown to find threads waiting for
   connections, blocked on locks, or doing CPU work. Use profiling or JFR to
   find CPU hotspots.
4. **Investigate heap growth.** Determine whether heap occupancy stabilizes
   after GC or continues to rise across comparable workload intervals. Review
   allocation and GC metrics; if growth persists, analyze protected heap dumps
   to identify retained objects and their retaining paths.
5. **Establish the limiting resource and causal order.** High CPU, rising
   heap/GC, and an exhausted database pool may be related or independent
   symptoms. For example, slow queries can hold connections longer and
   increase request queues; more queued requests can increase memory and CPU
   overhead. Confirm the relationship with traces, pool wait times, database
   metrics, and profiles before changing settings.

## How would you resolve and verify it?

- Fix the demonstrated cause first: optimize expensive code or queries, remove
  unintended object retention, and reduce unnecessary allocations or
  downstream calls. Use caching only when correctness and invalidation are
  understood.
- Apply backpressure and sensible timeouts so queues cannot grow without
  bound. Check pool sizing against database capacity and query duration;
  simply increasing the pool may overload the database. Tune thread counts
  and resource limits using measurements, not guesswork.
- Rerun the same workload in controlled steps (for example 100, 250, 500,
  then higher RPS). Track achieved throughput, error rate, P95/P99 latency,
  CPU, heap after GC, GC pauses, pool wait/timeout metrics, and database
  health.
- Confirm the service meets its defined SLO at target load and recovers after
  the test. Record the capacity limit and the next scaling or optimization
  action if 1,000 RPS is not a safe single-instance target.
