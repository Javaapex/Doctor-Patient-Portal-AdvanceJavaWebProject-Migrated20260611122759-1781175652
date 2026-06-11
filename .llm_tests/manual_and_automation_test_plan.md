**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminLoginServlet` | `doPost` method | Redirects to admin page for correct credentials |
| `AdminLogoutServlet` | `doGet` method | Removes "adminObj" from session and redirects to login page |
| `Appointment` | Constructor | Creates an instance of Appointment with provided parameters |

### Automated Test Plan

#### Integration/API Checks

*   Verify that `AdminLoginServlet` redirects to admin page for correct credentials
*   Verify that `AdminLogoutServlet` removes "adminObj" from session and redirects to login page
*   Verify that `Appointment` constructor creates an instance with provided parameters

#### Regression Suite

*   Test that `AdminLoginServlet` handles incorrect credentials
*   Test that `AdminLogoutServlet` handles invalid session
*   Test that `Appointment` constructor handles null parameters

### Manual Test Cases

#### Top User Flows

| Flow | Steps | Expected Result |
| --- | --- | --- |
| Admin Login | 1. Navigate to admin login page 2. Enter correct credentials 3. Click login button | Redirects to admin page |
| Admin Logout | 1. Navigate to admin page 2. Click logout button | Redirects to login page with success message |
| Appointment Creation | 1. Navigate to appointment creation page 2. Enter appointment details 3. Click submit button | Creates a new appointment instance |

### Version-Migration Focus

*   Tests likely to break due to dependency/runtime version changes:
    *   `AdminLoginServlet` uses `jakarta.servlet` package, which may have changed in Java 17
    *   `AdminLogoutServlet` uses `jakarta.servlet` package, which may have changed in Java 17
    *   `Appointment` constructor may have changed due to Java 17 updates
    *   Tests that use `HttpSession` may need to be updated due to changes in Java 17