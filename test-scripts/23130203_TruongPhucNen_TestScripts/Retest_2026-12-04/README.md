# Retest suites 04/12/2026

- `Retest_CN1_WideViewport.html`: four original CN1 cases, unchanged assertions. Use maximized 1920×1032 Edge at 90% zoom, English Gmail. Setup FUN_08 precedes FUN_09.
- `Retest_CN1_and_Editor.html`: same four cases plus isolated editor diagnostic. Observed 4 Pass / 1 diagnostic Fail; diagnostic is not part of 75 TC.
- `DIAG_EditContent.html`: observed TrustedHTML assignment failure on Gmail.
- `DIAG_SendKeys.html`: observed content verification failures; not a passing workaround.

Requires isolated `ASM7_Test` signature fixture. These diagnostic suites modify test settings; preserve originals and restore defaults after testing. Original ASM7 suites remain unchanged. Manual retests in the report do not imply automated input is repaired.
