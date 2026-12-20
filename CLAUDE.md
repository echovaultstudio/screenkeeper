# Screenkeeper

## Before merging any pull request

Never merge, or turn on auto-merge, until every check below has finished on the PR's latest commit and its findings are dealt with.

| Check | Where to look |
|---|---|
| SonarQube Cloud (`SonarCloud Code Analysis`) | The PR's checks, and the [project's issues](https://sonarcloud.io/project/issues?id=echovaultstudio_screenkeeper&issueStatuses=OPEN%2CCONFIRMED) |
| Gitar (`Gitar`) | The PR's summary comment **and** its inline comments |
| Build and unit tests | Not run on PRs: the `Build APK` workflow only runs on `main`, and a merge publishes a release. Run `./gradlew testDebugUnitTest assembleRelease` first |

1. Read the findings themselves. A green check is not enough: Gitar can pass and still list open findings.
2. Fix every error, bug and security issue the PR introduces or a check reports on it, then push and wait for the checks to run again.
3. If a finding is wrong or can't be fixed, explain why and ask the owner. Don't dismiss it, mark it as accepted, or suppress it in code without their approval.
4. A check that is missing, still running or failed to start is not a pass. Say which one is missing and ask the owner before merging.
