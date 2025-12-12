#!/usr/bin/env node

const print = console.log;
const JSONurl = 'https://adventofcode.com/2025/leaderboard/private/view/296723.json';
const sessionCookie = '53616c7465645f5f5181cdea545d32b99ac7e074ffe058cfa1be6df638656fdbf55d49b358309c861f25e54e46b3abef3820f229a767cba6134e107a2c73ffe2'
const optionStr = 'Choose an option: \n'
const options = [overallScore, problemScore, nothing];
const leaderboard = Object.values(require('./leaderboard.json').members)
    .filter(m => m.local_score > 0);
const IO = require('readline')
.createInterface({
    input: process.stdin,
    output: process.stdout
})
main();

function main() {
    const str = optionStr+options.reduce((a, o, i) => a+`${i+1}: ${o.name}\n`, '');
    IO.question(str, i => options[i-1]());
}

function overallScore() {
    print('\n');
    leaderboard.sort((m1, m2) => m2.local_score - m1.local_score);
    for (const m of leaderboard) 
        print(`${m.name}: ${m.local_score}\n`);
    main();
}

function problemScore() {
    IO.question('Day and Part (day, part): \n', s => doProblemScore(parseInt(s.slice(0, s.indexOf(','))), parseInt(s.slice(s.indexOf(',')+1))));
}

function doProblemScore(day, part) {
    print('\n');
    const formatter = new Intl.DateTimeFormat('en-US', {
        timeZone: 'America/Los_Angeles',
        dateStyle: 'full',
        timeStyle: 'long',
    });
    const problem = leaderboard.filter(m => m.completion_day_level[day] && m.completion_day_level[day][part]);
    problem.sort((m1, m2) => m1.completion_day_level[day][part].get_star_ts - m2.completion_day_level[day][part].get_star_ts);
    for (const m of problem) 
        print(`${m.name}: ${formatter.format(new Date(m.completion_day_level[day][part].get_star_ts*1000))}\n`);
    main();
}

function nothing() {IO.close();}