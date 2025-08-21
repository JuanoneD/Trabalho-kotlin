#!/bin/bash

# Kotlin Compile Script
echo "🔨 Compiling Kotlin project..."

# Compile all Kotlin files
kotlinc test.kt PossibleBack/Character/*.kt PossibleBack/Character/*/*.kt PossibleBack/*.kt -include-runtime -d Build/test.jar

echo "Run aplication"
java -jar Build/test.jar