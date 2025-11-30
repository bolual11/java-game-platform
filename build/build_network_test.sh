#!/bin/bash

pushd "$(dirname "$0")/.."
javac -cp src/main/java -d out src/test/java/networking/VotePlayerUI.java
javac -cp src/main/java -d out src/test/java/networking/VoteGameUI.java
popd
