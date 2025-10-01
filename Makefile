JAVA       := java
JAVAC      := javac
ANTLR_PATH := lib/antlr-4.13.2-complete.jar

SRC_DIR := src
BIN_DIR := bin

.SUFFIXES:
.SUFFIXES: .java .class

# 找出所有 .java
JAVA_SRCS := $(shell find $(SRC_DIR) -name '*.java')

.PHONY: all clean test

# 全部編譯：一次把所有 .java 給 javac 處理
all: $(BIN_DIR)
	$(JAVAC) -cp $(ANTLR_PATH) -d $(BIN_DIR) -sourcepath $(SRC_DIR) $(JAVA_SRCS)

# 確保 bin 目錄存在
$(BIN_DIR):
	mkdir -p $(BIN_DIR)

clean:
	rm -rf $(BIN_DIR)

# test: make test <path/to/file>  （支援帶不帶 .c 的檔名）
test: all
	@ \
	if [ "$(words $(MAKECMDGOALS))" -ne 2 ]; then \
		echo "Usage: make test <filename>  （可以不帶 .c）"; \
		exit 1; \
	fi; \
	SRC=$(word 2,$(MAKECMDGOALS)); \
	if [ ! -f "$$SRC" ]; then \
		if [ -f "$${SRC}.c" ]; then \
			SRC="$${SRC}.c"; \
		else \
			echo "Error: source file '$$SRC' or '$${SRC}.c' not found"; \
			exit 1; \
		fi; \
	fi; \
	LL=$${SRC%.c}.ll; \
	echo "生成 $$LL 並執行…"; \
	$(JAVA) -cp $(BIN_DIR):$(ANTLR_PATH) myCompiler_test $$SRC $$LL; \
	lli $$LL; \
	echo "執行完成"

# 各位同學好：
# 助教有下載並執行目前已繳交同學的程式，皆可順利編譯並產生 .ll 檔，並未檢查內容是否正確。
# 請於 Makefile 內新增一條命令 create_testbench_ll，
# 指令是  java   -cp   .:<你使用的jar壓縮檔>   <你的myCompiler_test>   testbench2.c   >   testbench2.ll
# 以利助教批改。
create_testbench_ll:
	@echo "生成 testbench2.ll"
	$(JAVA) -cp $(BIN_DIR):$(ANTLR_PATH) myCompiler_test testbench2.c testbench2.ll
	echo "建構完成"	

# test all files in test/testbench folder
test_all:
	@echo "開始測試 test/testbench 目錄下的所有檔案"
	@mkdir -p $(BIN_DIR)/test_results
	@for file in test/testbench/*.c; do \
		if [ -f "$$file" ]; then \
			echo "處理 $$file"; \
			$(JAVA) -cp $(BIN_DIR):$(ANTLR_PATH) myCompiler_test "$$file" "$${file%.c}.ll"; \
			lli "$${file%.c}.ll" > $(BIN_DIR)/test_results/"$${file##*/}.result"; \
			echo "結果儲存於 $(BIN_DIR)/test_results/"; \
		fi; \
	done
	echo "所有測試完成"