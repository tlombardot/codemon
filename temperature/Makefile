CC      := gcc
CFLAGS  := -std=c11 -Wall -Wextra -Werror -Isrc

BUILD_DIR := build
TEST_BIN  := $(BUILD_DIR)/test_temperature

SRCS := src/temperature.c tests/test_temperature.c

.PHONY: all test clean

all: $(TEST_BIN)

$(TEST_BIN): $(SRCS) src/temperature.h
	@mkdir -p $(BUILD_DIR)
	$(CC) $(CFLAGS) $(SRCS) -o $(TEST_BIN)

test: $(TEST_BIN)
	./$(TEST_BIN)

clean:
	rm -rf $(BUILD_DIR)
