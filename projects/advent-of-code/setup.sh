#!/bin/bash
# must be run from projects/advent-of-code 

echo "Day?"
read d
cd "code"
echo "import java.nio.file.Files; 
import java.nio.file.Path;

public class Day$d {
    static final Path path = Path.of(\"/workspaces/max-S-bot/projects/advent-of-code/data/day$d.txt\");
    public static void main(String[] args) throws java.io.IOException {

    }

}" > "Day$d.java"
cd ..
cd "data"
touch "day$d.txt"
cd ..
cd ..
cd ..