#!/bin/sh
set -eu
APP_HOME=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
JAVA_CMD="${JAVA_HOME:+$JAVA_HOME/bin/}java"
if ! command -v "$JAVA_CMD" >/dev/null 2>&1 && [ ! -x "$JAVA_CMD" ]; then
  echo "ERROR: Java was not found. Configure JAVA_HOME to JDK 17 or newer." >&2
  exit 1
fi
exec "$JAVA_CMD" -Dfile.encoding=UTF-8 -Xmx64m -jar "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" "$@"
