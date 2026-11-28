
name: Bug Report
description: Report a bug or unexpected behaviour in GlobalPop.
title: "[BUG]: "
labels: ["bug", "triage"]

body:
- type: markdown
  attributes:
  value: |
  Thank you for helping us improve GlobalPop!
  Please provide as much detail as possible so the development team can investigate the issue.

- type: textarea
  id: what-happened
  attributes:
  label: What happened?
  description: Describe the bug or unexpected behaviour.
  placeholder: Tell us what happened.
  validations:
  required: true

- type: textarea
  id: expected-behaviour
  attributes:
  label: Expected behaviour
  description: What did you expect GlobalPop to do?
  placeholder: Describe the expected result.
  validations:
  required: true

- type: textarea
  id: steps-to-reproduce
  attributes:
  label: Steps to reproduce
  description: Explain how the development team can reproduce this bug.
  placeholder: |
  1. Run GlobalPop.
  2. Select a feature.
  3. Enter the required information.
  4. Observe the error.
  validations:
  required: true

- type: dropdown
  id: version
  attributes:
  label: Application version
  description: Which version of GlobalPop are you using?
  options:
  - 1.0-SNAPSHOT (Development)
  - Other / Unknown
  default: 0
  validations:
  required: true

- type: dropdown
  id: operating-system
  attributes:
  label: Operating system
  description: Which operating system are you using?
  options:
  - Windows 11
  - Windows 10
  - macOS
  - Linux
  - Other
  validations:
  required: true

- type: textarea
  id: environment
  attributes:
  label: Development environment
  description: Provide relevant software versions.
  value: |
  Java Version:
  Maven Version:
  Docker Version:
  MySQL Version:
  validations:
  required: false

- type: textarea
  id: logs
  attributes:
  label: Relevant log output
  description: Paste relevant error messages or console output.
  render: shell
  validations:
  required: false

- type: upload
  id: screenshots
  attributes:
  label: Upload screenshots or files
  description: Attach screenshots, logs, or other files that help explain the issue.
  validations:
  required: false

- type: checkboxes
  id: code-of-conduct
  attributes:
  label: Code of Conduct
  description: You must agree to follow the project's Code of Conduct.
  options:
  - label: I agree to follow this project's [Code of Conduct](https://github.com/Lukii-burg/GlobalPop/blob/develop/Code_of_Conduct.md).
  required: true

- type: markdown
  attributes:
  value: |
  Thank you for helping us make GlobalPop better!
