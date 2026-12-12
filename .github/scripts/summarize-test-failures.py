"""Prints each failed test in a directory of JUnit XML reports, with the start of its failure message."""
import re
import sys
import xml.etree.ElementTree as ElementTree
from pathlib import Path

MAX_LINES_PER_FAILURE = 15
FRAMEWORK_FRAME = re.compile(r"^\s*at (java\.|jdk\.|kotlin\.|org\.junit\.|junit\.|org\.gradle\.|worker\.org\.gradle\.)")


def failed_tests(report_dir):
    for report in sorted(Path(report_dir).glob("*.xml")):
        for test in ElementTree.parse(report).getroot().iter("testcase"):
            for problem in [*test.iter("failure"), *test.iter("error")]:
                yield test, problem


def describe(test, problem):
    details = (problem.text or problem.get("message") or "").strip().splitlines()
    details = [line for line in details if not FRAMEWORK_FRAME.match(line)]
    return "\n".join([f"{test.get('classname')} > {test.get('name')}", *details[:MAX_LINES_PER_FAILURE]])


if __name__ == "__main__":
    print("\n\n".join(describe(test, problem) for test, problem in failed_tests(sys.argv[1])))
