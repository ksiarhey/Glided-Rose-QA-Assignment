# Gilded Rose QA Assignment — Review Notes

## TL;DR

- Kotlin refactor introduces multiple requirement violations
- `Item` class was modified despite kata constraints
- Aged Brie logic is reversed and does not update sellIn
- Backstage passes mutation is broken and increment rules don’t match spec
- Expiry boundary is off-by-one (`sellIn <= 0` vs expected `sellIn < 0`)
- Automated tests reflect business rules and highlight these defects directly

---

## 1. Requirements analysis

I started by reviewing the original specification to define expected behavior for:

- sellIn and quality daily updates
- special items (Aged Brie, Backstage passes, Sulfuras, Conjured)
- global rules (quality bounds, accelerated degradation after sell date)

This served as the source of truth for review and test design.

---

## 2. Project setup observations

- `assemble` succeeds in IntelliJ
- CLI build initially failed due to Gradle using a different JDK
- Build becomes reproducible when forcing JDK 21 (toolchain version)

Additional notes:

- `gradle.properties` contains TODO/noisy configuration flags
- test task includes artificial delay (`Thread.sleep(10_000)`)

---

## 3. Code review findings

### Item class modified (requirement violation)

The kata explicitly forbids changing `Item`, but it was converted to a `data class` and extended with logic.

---

### Aged Brie behavior incorrect

Spec: quality increases over time and faster after sell date; sellIn decreases daily.  
Current code decreases quality and does not decrement sellIn.

---

### Backstage passes logic broken

Spec (+1 / +2 / +3 growth and drop to 0 after concert) is not implemented correctly:

- quality mutation result is ignored
- increment formula does not match requirements

---

### Expiry boundary off-by-one

`isExpired()` uses `sellIn <= 0`, while “after sell date” is typically interpreted as `sellIn < 0`, causing early expired behavior.

---

### Minor refactoring noise

Unnecessary object creation and variable shadowing in handler selection.

---

## 4. Automated test approach

Tests were written directly from business rules and structured as executable specification:

- core invariants
- special item behavior
- boundary conditions
- quality limits

---

## 5. Test results

Running `./gradlew check`:

- 26 tests executed
- 12 failures (~53% passing)

Failures map directly to requirement violations:

- Aged Brie growth rules
- Backstage passes logic
- expiry boundary semantics

Passing tests confirm correct behavior for:

- Sulfuras
- regular degradation (except boundary)
- conjured degradation speed
- non-negative quality

---

## 6. Key issues & recommendations

**Functional**

- restore original `Item` constraints
- fix Aged Brie growth and sellIn updates
- fix Backstage passes mutation flow and formula
- align expiry semantics

**Technical**

- document required JDK (21)
- clean Gradle configuration
- remove artificial test delay

---

## Next steps for test coverage

- boundary value tests for quality limits (0/1 and 49/50)
- threshold checks around sellIn transitions (10 → 9, 5 → 4, 0 → -1)
- multi-day state transition scenarios
- a small mixed-inventory regression test

---

## Final note

The failing tests represent concrete deviations from the original specification and act as executable documentation of expected behavior. Once the identified issues are fixed, the test suite should pass without changes.
