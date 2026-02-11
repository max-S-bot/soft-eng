#!/bin/bash

set -euo pipefail

todo=projects/shell-script/todo.txt

echo "Todo list" > "$todo"

cur=0

while [  ]; do 
    echo "1. Add an action"
    echo "2. Mark an action complete"
    echo "3. Print todo list"
    echo "4. Stop doing stuff"

    read action

    case "$action" in 
        1) add ;;
        2) remove ;;
        3) cat $todo ;;
        4) exit 0 ;;
    esac
done

function add {
    cur=$(($cur + 1))
    echo "What's the thing?"
    read thing
    echo "$cur. $thing" >> $todo
    echo "Thing added"
}

function remove {
    echo "What number thing should be removed?"
    read thing
    list=$(<$todo)
    for ((i=0; ; i=(($i + 1)))); do

    done
    cur=$(($cur - 1))
}