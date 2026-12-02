# Performance Testing Concepts and Numerical Exercises

## Interview questions

### 6. What is the difference between Load, Stress, Spike, and Endurance Testing?

- **Load testing** checks behavior at an expected or specified workload.
- **Stress testing** increases load beyond expected capacity to find limits
  and observe failure and recovery behavior.
- **Spike testing** applies a sudden increase or decrease in load to test the
  system's reaction to abrupt changes.
- **Endurance (soak) testing** sustains representative load for a long time to
  expose leaks, resource exhaustion, or gradual degradation.

### 7. What is Throughput? Explain RPS and TPS.

**Throughput** is work completed per unit of time. **RPS** (requests per
second) counts requests; **TPS** (transactions per second) counts business
transactions, which can consist of multiple requests. State what is counted
and over what interval. Achieved successful throughput may differ from the
rate JMeter attempted to send.

### 8. What is the difference between Response Time and Latency?

In JMeter, **response time** is typically the elapsed time from sending a
request until receiving the response. **Latency** is the time until the first
response byte arrives. Response time usually includes latency plus the time to
receive the rest of the response. Check the measurement source because
definitions can differ.

### 9. What are P90, P95, and P99 response times?

They are percentiles of measured response times. A **P95 of 800 ms** means 95%
of recorded requests completed in 800 ms or less, while the slowest 5% took
longer. P90 and P99 describe the 90th and 99th percentiles. Percentiles expose
tail latency that averages hide; compare them over consistent workloads and
time windows.

### 10. What is the difference between Concurrent Users and Requests Per Second?

**Concurrent users** describes users active in the workload at a given time;
**RPS** describes request arrival or completion rate. Their relationship
depends on response time, think time, and requests per user journey. For a
closed workload, Little's Law gives the approximation
`in-flight requests = throughput x response time`. User count and RPS are not
interchangeable.

## Numerical exercises

These estimates assume constant response times, no think time or additional
delays, sufficient system capacity, and one request per iteration. Actual
results will differ.

### 1. An API takes 200 ms. How many requests can 10 threads theoretically generate in one minute?

`60 seconds / 0.2 seconds = 300 requests per thread`

`300 x 10 threads = 3,000 requests per minute`

This is an idealized upper estimate for continuously busy threads.

### 2. You need 50,000 requests in 10 minutes. What is the required RPS?

`50,000 / (10 x 60) = 83.33 requests per second` on average.

### 3. An API has a 2-second response time. How many concurrent users are needed to achieve 100 RPS?

Using Little's Law for in-flight requests:

`concurrency = throughput x response time = 100 x 2 = 200`

Approximately **200 concurrent requests** are needed under these assumptions.
Think time and workload design can increase the virtual-user count required.

### 4. You have 500 concurrent users and an average response time of 1 second. What is the theoretical throughput?

With continuously busy users and no think time:

`throughput = concurrency / response time = 500 / 1 = 500 requests per second`

Think time, pacing timers, server limits, and errors reduce achieved
throughput.

### 5. Your P95 response time is 3 seconds, but average response time is 300 ms. What does this indicate?

The average hides a long slow tail: roughly 5% of measured requests took
around 3 seconds or longer, depending on percentile conventions. Investigate
slow endpoints and dependencies, contention, queueing, and outliers. Compare
P90/P99, error rates, and the distribution over the same workload and interval.
