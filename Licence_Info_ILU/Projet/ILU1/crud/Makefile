SRC_OCAML = parse_cli.ml libcsv.ml create.ml read.ml update.ml delete.ml

SOURCES = $(addprefix src/,$(SRC_OCAML))
PACKS = csv unix
RESULT = main.exe
all: byte-code

-include OCamlMakefile
