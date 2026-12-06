
# Amazon Shopping App – Test Plan

**Prepared by:** Madhu Shree  
**Application:** Amazon Shopping App  
**Platform:** Android  
**Device:** OPPO Reno2 F  
**Operating System:** Android 11

## 1. Objective

The objective of this testing is to verify that the Amazon Shopping App works correctly, is easy to use, provides secure access and performs reliably.

## 2. Scope

### Features to be tested (In Scope)
- User login and logout
- Product search
- Product details
- Add products to cart
- Update and remove cart items
- Delivery address management
- Coupon application
- Checkout and payment method selection
- Order summary
- Order tracking

### Features not to be tested (Out of Scope)
- Actual purchase and payment transactions
- Amazon internal server testing
- Third-party payment gateway internal systems
- Testing other users' private accounts
- Backend source code testing

## 3. Types of Testing

The following testing types will be performed:

1. Functional Testing
2. Smoke Testing
3. Regression Testing
4. Negative Testing
5. Boundary Value Analysis
6. Performance Testing
7. Security Testing
8. Usability Testing
9. Accessibility Testing
10. Compatibility Testing
11. Localization Testing
12. Interruption Testing

## 4. Test Environment

| Item | Details |
|---|---|
| Application | Amazon Shopping App |
| Device | OPPO Reno2 F |
| OS Version | Android 11 |
| Network | Wi-Fi / Mobile Data |
| Testing Type | Manual Testing |
| Test Management | GitHub |
| Test Data | Sample product searches and test account where available |

Additional Android devices and OS versions may be used for compatibility testing when available.

## 5. Test Data

The following sample data will be used:
- Valid and invalid search keywords
- Available product names
- Valid and invalid login inputs
- Valid and invalid coupon codes
- Different cart quantities
- Sample delivery address data

No real payment or purchase will be performed.

## 6. Risks and Mitigation

| Risk | Mitigation |
|---|---|
| Internet connection failure | Repeat testing after connection is restored |
| App crash | Record steps and available error details |
| Test account unavailable | Test accessible features without logging in |
| Product unavailable | Select another available product |
| Device compatibility issue | Record device and OS details |

## 7. Entry Criteria

Testing can start when:
- Amazon app is installed and accessible.
- Test device is available.
- Internet connection is available.
- Test scenarios and test data are prepared.

## 8. Exit Criteria

Testing can be completed when:
- Planned test cases have been executed.
- Pass and Fail results are recorded.
- Important defects are documented.
- Test execution summary is prepared.

## 9. Test Deliverables

- Test Plan
- Testing Types Matrix
- 15 E2E Test Scenarios
- Test Design Tables
- Top 100 Test Cases
- Test Execution Results
- Bug Reports
- Final Test Summary

## 10. Test Schedule

| Activity | Planned Duration |
|---|---|
| Test planning | 1 day |
| Test scenario preparation | 1 day |
| Test case preparation | 2 days |
| Test execution | 2 days |
| Bug reporting | 1 day |
| Final review | 1 day |

## 11. Approval

**Prepared by:** Madhu Shree  
**Project:** Amazon Shopping App – Manual Testing Portfolio

**Note:** This is a planned test document. Actual testing results will be recorded after execution.
