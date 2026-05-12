@echo off
where java >nul 2>nul
if errorlevel 1 (
  echo Java Runtime gap: java unavailable; install JDK 25 before running Maven Wrapper.
  exit /b 1
)
where mvn >nul 2>nul
if errorlevel 1 (
  echo Maven Wrapper gap: system mvn is unavailable and wrapper jar is not vendored in this repository.
  exit /b 1
)
mvn %*
