# Monitoring and Observability

## 16. What is the difference between Metrics, Logs, and Distributed Traces?

- **Metrics** are numeric measurements aggregated over time, such as request
  rate, error rate, CPU, and latency percentiles.
- **Logs** are timestamped event records with details about individual
  operations or errors.
- **Distributed traces** connect spans from a request as it moves through
  services and dependencies, showing where time was spent.

Metrics show when and how often a problem happens, logs provide event-level
details, and traces help locate the slow segment in a distributed request.

## 17. What is Prometheus? How does it collect application metrics?

Prometheus is an open-source monitoring and time-series database system. It
typically scrapes metrics from configured HTTP endpoints at regular
intervals. Applications expose metrics directly or through exporters and
instrumentation libraries. Prometheus stores labeled time series and supports
querying and alerting. Avoid unbounded labels such as user IDs because high
cardinality can consume significant resources.

## 18. What is Grafana? How does it integrate with Prometheus?

Grafana is a visualization and observability platform. Configure Prometheus
as a data source, then build dashboards and queries (commonly using PromQL) to
visualize metrics and create alerts. Grafana queries and displays Prometheus
data; Prometheus remains the metrics collection and storage system.

## 19. How does Dynatrace help identify performance bottlenecks?

Dynatrace provides application performance monitoring and observability. With
appropriate instrumentation and access, it can connect service-level
performance, traces, dependencies, infrastructure metrics, and errors. This
helps identify which service or dependency contributes to latency. Validate
findings against the actual deployment and workload rather than relying on a
single dashboard signal.

## 20. How do you correlate JMeter results with Grafana or Dynatrace metrics?

Synchronize clocks, record test start/end times and workload phases, and use
a test-specific environment or labels where practical. Compare JMeter
throughput, errors, and percentile response times with server-side request
rate, latency, CPU, memory, GC, thread pools, and database metrics over the
same time windows. Use trace or request identifiers when available, while
avoiding high-cardinality metric labels. This reveals whether a slowdown
coincides with a resource limit or a particular dependency.
