#!/bin/bash

set -euo pipefail

todo=todo.txt

echo "Todo list" > "$todo"

cur=0

function add {
    cur=$(($cur + 1))
    echo "What's the thing?"
    read thing
    echo "$cur. $thing" >> $todo
    echo "Thing added"
}

function remove {
    echo "What number thing should be removed?"
    read num
    # verify that num is a number here
    if [[ ! "$num" =~ ^[0-9]+$ ]]; then 
        echo "$num is not a number"
        return
    fi
    if [ "$num" -ge "$cur" ]; then 
        echo "$num is too high"
        return
    fi 
    for i in $(seq $(($num + 2)) $(($cur + 1))); do 
        line=$(sed -n "$i"p "$todo")
        sed -i "${i}c\\${line/"$(($i - 1))"/$(($i - 2))}" "$todo"
    done
    sed -i "$(($num + 1))"'c\' "$todo"
    cur=$(($cur - 1))
}

while true; do 
    echo "1. Add an action"
    echo "2. Mark an action complete"
    echo "3. Print todo list"
    echo "4. Stop doing stuff"

    read action

    case "$action" in 
        1) add ;;
        2) remove ;;
        3) echo; cat $todo; ;;
        4) exit 0 ;;
    esac    
    echo
done