# Customer Rewards Points Service

A Spring Boot application that calculates customer reward points based on
purchase transactions.

## Rules

- **2 points** for every dollar spent **over $100** in a transaction
- **1 point** for every dollar spent **between $50 and $100** in a transaction
- **0 points** for the first $50 of any transaction

Example: a `$120` purchase = `2 x $20` (amount over $100) + `1 x $50`
(amount between $50-$100) = **90 points**.

Results are broken down **per customer, per month**, plus a **grand total**
per customer.

## Project structure

```
src/main/java/com/charter/rewards
├── RewardsServiceApplication.java     # Spring Boot entry point
├── model/Transaction.java             # Transaction request model (validated)
├── dto/MonthlyPoints.java             # Points earned in one month
├── dto/CustomerRewardsSummary.java    # Per-customer breakdown + total
├── service/RewardsCalculationService.java  # Core points logic
├── service/SampleDataService.java     # Made-up demo dataset
├── controller/RewardsController.java # REST endpoints
└── config/GlobalExceptionHandler.java # Clean 400 responses on bad input
```

## Build & run

Requires JDK 17+ and Maven (or use the included `./mvnw` if you add the
wrapper, or your IDE's Maven integration).

```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

Run the unit tests:

```bash
mvn test
```

## REST API

### `GET /api/rewards/demo`
Runs the calculation against a built-in sample dataset (3 customers, 3
months) — the fastest way to see it working with no request body needed.

### `GET /api/rewards/demo/transactions`
Returns the raw sample transactions used above, for reference.

### `POST /api/rewards/calculate`
Send your own transactions and get back the per-customer/per-month/total
breakdown.

**Request body** (array of transactions):
```json
[
  { "customerId": "C001", "customerName": "Alice Johnson", "amount": 120.00, "transactionDate": "2024-01-15" },
  { "customerId": "C001", "customerName": "Alice Johnson", "amount": 75.50,  "transactionDate": "2024-01-22" },
  { "customerId": "C001", "customerName": "Alice Johnson", "amount": 200.00, "transactionDate": "2024-02-18" }
]
```

**Response body:**
```json
[
  {
    "customerId": "C001",
    "customerName": "Alice Johnson",
    "monthlyPoints": [
      { "month": "2024-01", "points": 115 },
      { "month": "2024-02", "points": 250 }
    ],
    "totalPoints": 365
  }
]
```

### Example curl calls

```bash
curl http://localhost:8080/api/rewards/demo

curl -X POST http://localhost:8080/api/rewards/calculate \
  -H "Content-Type: application/json" \
  -d '[{"customerId":"C001","customerName":"Alice Johnson","amount":120.00,"transactionDate":"2024-01-15"}]'
```

## Notes / assumptions

- A transaction with `amount <= 0` earns 0 points (guards bad data rather
  than throwing).
- Points are calculated per transaction, then summed by customer and
  month — not by summing the month's total spend first. This matches the
  spec's per-transaction example.
- Request validation (`@Valid`) rejects transactions missing required
  fields or with a negative amount, returning a `400` with field-level
  error details.
- Sample/demo data lives in `SampleDataService` — no database is used,
  as the assignment says to "make up a data set," but the service layer
  is decoupled from the data source so it's trivial to swap in a
  repository/DB later.
