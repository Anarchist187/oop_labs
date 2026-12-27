SRC_DIR   := src
OUT_DIR   := out
JAR_FILE  := data.jar
MAIN_CLASS := playerslist.Starter
SOURCES   := $(wildcard $(SRC_DIR)/playerslist/*.java)

.PHONY: all compile jar run clean

all: jar

compile:
	mkdir -p $(OUT_DIR)
	javac -d $(OUT_DIR) $(SOURCES)

jar: compile
	jar cfe $(JAR_FILE) $(MAIN_CLASS) -C $(OUT_DIR) .

run: compile
	java -Dsun.java2d.uiScale=2 -cp $(OUT_DIR) $(MAIN_CLASS)

run-jar: jar
	java -Dsun.java2d.uiScale=2 -jar $(JAR_FILE)

clean:
	rm -rf $(OUT_DIR) $(JAR_FILE)