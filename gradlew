#!/bin/sh

# This repository intentionally invokes the Gradle distribution installed by GitHub Actions.
exec gradle "$@"
