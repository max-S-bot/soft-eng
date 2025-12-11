const print = console.log;
const optionStr = 'Choose an option: \n'

function main() {
    const leaderboard = require('./leaderboard.json');
    const members = leaderboard.members;
    const sortedMembers = Object.entries(members)
    .sort((m1, m2) => m2[1].local_score - m1[1].local_score);
    print(sortedMembers.slice(0, 5));
    const IO = require('readline')
    .createInterface({
        input: process.stdin,
        output: process.stdout
    })
    IO.question(optionStr+ops.reduce((s, op) => s+op.toStr(), ""), op => ops[op]());
}

main();