# JMeter Fundamentals

## What is Apache JMeter?

Apache JMeter is an open-source, 100% pure Java application used to test
application performance and behavior. It can simulate concurrent users and
measure response times, throughput, latency, and errors. Pair JMeter results
with server-side monitoring to understand why performance changes.

## Thread Group configuration

A Thread Group defines virtual users and how they run the test plan.

| Setting | Meaning |
| --- | --- |
| **Number of Threads (users)** | Number of virtual users JMeter runs concurrently. Each thread executes the samplers independently. |
| **Ramp-Up Period (seconds)** | Time over which JMeter starts the configured threads. For example, 10 threads over 10 seconds starts about one per second. |
| **Loop Count** | Number of times each thread repeats the group's samplers. **Forever** loops until a duration or another stop condition ends the run. |
| **Duration (seconds)** | Maximum run time when the scheduler / **Specify Thread Lifetime** option is enabled. A finite loop count can end the group sooner. |
| **Delay Thread Creation Until Needed** | Creates threads as needed rather than all at once. This can reduce initial resource use; it does not pace requests. |
| **Specify Thread Lifetime** | Enables scheduler settings, including **Duration** and **Startup Delay**. Startup Delay postpones the group's start. |

Labels and available options can differ between Thread Group types and JMeter
versions. Threads are not a guaranteed number of active server requests: a
virtual user may be thinking, waiting, or processing a response.

## Example: 10,000 requests in 10 minutes

Assume one request takes about 0.5 seconds, each loop sends one request, and
there are no timers, think time, or additional samplers.

1. Target average rate: `10,000 / 600 seconds = 16.67 requests per second`.
2. A continuously busy thread could theoretically send
   `1 / 0.5 = 2 requests per second`.
3. Estimated minimum threads: `16.67 / 2 = 8.34`, rounded up to **9**.

One possible starting configuration:

| Setting | Example value |
| --- | --- |
| Number of Threads | 9 |
| Ramp-Up Period | 10 seconds |
| Loop Count | Forever |
| Specify Thread Lifetime | Enabled |
| Duration | 600 seconds |

This is an estimate, not a guarantee of exactly 10,000 requests. Actual
response times, ramp-up, timers, network delays, server capacity, and JMeter
resources affect the achieved rate. Run a small test and adjust based on
measured throughput and errors. To control the rate more directly, use an
appropriate throughput-shaping timer and verify the achieved rate.

## GUI and Non-GUI execution

Use **GUI mode** to create and debug test plans, inspect samplers, and validate
small test runs. The GUI has extra CPU and memory overhead. Use **Non-GUI
(CLI) mode** for actual load tests, especially larger ones. CLI mode reduces
GUI overhead and is easier to automate, but does not reduce the resources
needed to generate a given load.

Example:

```bash
jmeter -n -t test-plan.jmx -l results.jtl -e -o dashboard-report/
```

`-n` selects Non-GUI mode, `-t` specifies the test plan, `-l` writes results,
and `-e -o` generates an HTML dashboard. The report output directory must be
empty or not exist.

Containers and cloud machines can provide load-generator resources, but a
container does not automatically scale JMeter. Each generator has CPU, memory,
and network limits. Distribute load across multiple generators when one
machine cannot produce the target rate, coordinate their configurations and
results, and monitor the generators so they do not become the bottleneck.
Increase load gradually and use an agreed, safe test window.

## Interview questions

### 1. What is Apache JMeter? Why is it used?

JMeter is an open-source, Java-based tool for testing application performance
and behavior. It can generate concurrent traffic and report response times,
throughput, and errors. It is commonly used for load, stress, spike, and
endurance tests. It records workload and responses; application and
infrastructure monitoring are needed to explain performance changes.

### 2. What is a Thread Group? Explain Threads, Ramp-Up Period, Loop Count, and Duration.

A Thread Group controls a set of virtual users. Threads run the samplers;
Ramp-Up Period controls how quickly those users start; Loop Count controls how
many times each repeats the work; Duration caps the scheduled run when thread
lifetime scheduling is enabled. For example, 100 threads with a 50-second
ramp-up starts approximately two threads per second.

### 3. What is the difference between GUI and Non-GUI execution?

GUI mode is useful for authoring and debugging small runs. Non-GUI mode is
preferred for load generation because it has less interface overhead and is
easier to automate. Large CLI tests still need sufficient, monitored load
generator resources.

### 4. How do you create and execute a REST API performance test?

1. Define the target environment, workload, success thresholds, and safe test
   window.
2. Create a Test Plan and Thread Group. Configure HTTP Request Defaults for
   host and protocol, an HTTP Header Manager for headers such as
   `Content-Type: application/json`, and HTTP Request samplers.
3. Set methods, paths, parameters, and bodies. Add authentication, test data,
   assertions for expected status or response content, and timers only when
   they represent intended user behavior.
4. Validate a few requests. Use listeners for small debug runs; for load tests,
   write JTL results and avoid resource-heavy GUI listeners.
5. Increase load gradually, run from the CLI, review results and the dashboard,
   and correlate them with application, database, and infrastructure metrics.

### 5. How do you pass dynamic data between API requests using JWT, response IDs, and CSV files?

Extract response values into JMeter variables, then reference them in later
requests:

- **JWT:** Extract the token from the authentication response (for example
  with a JSON Extractor into `access_token`) and set the next request's header
  with header name `Authorization` and a value consisting of `Bearer` followed
  by the JMeter variable `${access_token}`. Keep real credentials and tokens
  out of shared test files and reports.
- **Response IDs:** Extract a value such as `orderId`, then use `${orderId}` in
  a later URL, parameter, or request body.
- **CSV data:** Use CSV Data Set Config to load rows into variables such as
  `${username}` or `${accountId}`. Choose sharing and end-of-file behavior so
  virtual users do not unintentionally reuse data.

Check extractor match counts and response assertions. Missing values should
fail visibly rather than silently producing malformed follow-up requests.
