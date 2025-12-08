#!/bin/bash
path_start="/workspaces/max-S-bot/projects/advent/"

echo "Day?"
read d
cd "${path_start}code"
echo "import java.nio.file.Files; 
import java.nio.file.Path;
import java.util.Arrays;

public class Day$d {
    static final Path path = Path.of(\"/workspaces/max-S-bot/projects/advent/data/day$d.txt\");
    public static void main(String[] args) throws java.io.IOException {

    }
}" > "Day$d.java"
cd "${path_start}data"
touch "day$d.txt"
code "day$d.txt"
code "${path_start}code/Day$d.java"