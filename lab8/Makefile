SRC_DIR    = src
BUILD_DIR  = build
MAIN_CLASS = ui.App
JAR_FILE   = patterns-lab8.jar

SOURCES := $(shell find $(SRC_DIR) -name "*.java")
CLASSES := $(patsubst $(SRC_DIR)/%.java,$(BUILD_DIR)/%.class,$(SOURCES))

.PHONY: all compile jar run clean rebuild

all: jar

compile: $(CLASSES)

$(BUILD_DIR)/%.class: $(SRC_DIR)/%.java
	@mkdir -p $(dir $@)
	javac -encoding UTF-8 -d $(BUILD_DIR) $(SOURCES)

jar: compile
	@echo "Main-Class: $(MAIN_CLASS)" > $(BUILD_DIR)/MANIFEST.MF
	jar cfm $(JAR_FILE) $(BUILD_DIR)/MANIFEST.MF -C $(BUILD_DIR) .
	@echo "Готово: $(JAR_FILE)"

run: jar
	java -Dsun.java2d.uiScale=2 -jar $(JAR_FILE)

clean:
	rm -rf $(BUILD_DIR) $(JAR_FILE)

rebuild: clean jar