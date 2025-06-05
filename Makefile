# Comment this line to run with default java
JAVA_PATH=/opt/homebrew/opt/openjdk@11/bin/

JAVAC=javac
JAVA=java
LIB_DIR=lib
OUT_DIR=out

# Directory where spark is installed
SPARK_FOLDER=/usr/local/spark-3.5.1-bin-hadoop3

# Extra libraries to include, replace with your own .jars
CLASSPATH=$(OUT_DIR):$(LIB_DIR)/json-20240303.jar:$(SPARK_FOLDER)/jars/*

SOURCES=$(shell find src -name "*.java")

# Runs FeedReader without computing named entities, only feeds.
all: build run

# Runs FeedReader, computing named entities using QuickHeuristic
neQ: build runNEQ

# Runs FeedReader, computing named entities using RandomHeuristic
neR: build runNER

build:
	$(JAVA_PATH)$(JAVAC) -cp $(CLASSPATH) -d out $(SOURCES)

run:
	$(JAVA_PATH)$(JAVA) -cp $(CLASSPATH):$(OUT_DIR) FeedReaderMain > result.md

clean:
	rm -rf $(OUT_DIR)

runNEQ:
	$(JAVA_PATH)$(JAVA) -cp $(CLASSPATH):$(OUT_DIR) FeedReaderMain -neQ > result.md

runNER:
	$(JAVA_PATH)$(JAVA) -cp $(CLASSPATH):$(OUT_DIR) FeedReaderMain -neR > result.md