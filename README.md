# meridian-demo-selenium

A small Selenium + JUnit 5 suite against Wikipedia, used to demonstrate Meridian's Automation
Quality Governance scan, the Take Action & Optimize flow, and pull-request generation.

**This suite deliberately contains anti-patterns.** It is a fixture, not an example to copy:
`Thread.sleep` waits, brittle XPath selectors, tests with no assertions, `assertTrue(true)`,
hardcoded production URLs, and no CI workflow. The scan is expected to score it poorly and
propose fixes.
