@rem
@rem Copyright 2015 the original author or authors.
@rem Licensed under the Apache License, Version 2.0.
@rem SPDX-License-Identifier: Apache-2.0
@rem

@if "%DEBUG%"=="" @echo off
set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
for %%i in ("%DIRNAME%") do set APP_HOME=%%~fi

if defined JAVA_HOME (
    set JAVA_EXE=%JAVA_HOME%\bin\java.exe
) else (
    set JAVA_EXE=java.exe
)

"%JAVA_EXE%" -Xmx64m -Xms64m -Dorg.gradle.appname=gradlew -classpath "" -jar "%APP_HOME%\gradle\wrapper\gradle-wrapper.jar" %*
