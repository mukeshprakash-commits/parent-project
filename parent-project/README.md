# parent-project

Multi-module Maven project: core (shared utilities), ui-tests (Selenium), api-tests (HTTP).

Run from this folder (the parent). Set MVN to your Maven path, for example the one bundled with IntelliJ.

    $MVN clean install                       # build all modules, run all tests
    $MVN test                                # run all tests (dev profile by default)
    $MVN test -Pstaging                      # staging profile (firefox, staging URLs)
    $MVN test -Pstaging -Dbrowser=edge       # override one value on the command line
    $MVN test -pl ui-tests -am               # one module (and core, which it needs)
    $MVN test -pl api-tests -am -Dtest=PostsApiTest -Dsurefire.failIfNoSpecifiedTests=false

After `test`, the HTML report is in <module>/target/site/surefire-report.html, and *.log files in <module>/logs are deleted.
