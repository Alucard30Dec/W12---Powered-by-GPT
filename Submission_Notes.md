# Submission Notes

## Goal

Complete the `TrafficLightController` assignment exactly as described in `Readme.md` by submitting:

- `TrafficLightController.java`
- `TrafficLightControllerTest.java`
- a structured test case table

## Assumptions

- A priority request only has an effect when the light is currently `GREEN`.
- While `forceRed(true)` is active, the controller is locked at `RED` and the timer stays at `0`.
- Disabling `forceRed` resumes the normal cycle from `RED`.

## Deliverables

- `TrafficLightController.java`: implementation of the traffic light controller.
- `TrafficLightControllerTest.java`: JUnit 5 unit tests covering normal flow and edge cases.
- `TrafficLightController_Test_Cases.csv`: submission-ready test case table mapped to the automated tests.
- `TrafficLightController_Test_Cases.xlsx`: formatted Excel version of the same test case table for final submission.

## Verification

Run the following command in PowerShell:

```powershell
.\run-tests.ps1
```

The script downloads the JUnit 5 console launcher if needed, compiles both Java files, and executes the JUnit test suite.

## Recommended Submission Package

Submit these files together:

- `TrafficLightController.java`
- `TrafficLightControllerTest.java`
- `TrafficLightController_Test_Cases.xlsx`
- `Submission_Notes.md`
