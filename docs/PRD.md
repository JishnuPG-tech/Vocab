# 120 Rules: product requirements

## Goal
Help beginner and intermediate learners (bank exam aspirants) master 120 grammar rules, one at a time.

## Problems in the current build
- Headings are full sentences; rule 2 gets cut off ("Toget").
- Quiz sits under the lesson, so the answer is visible above the question.
- Broken questions: "Two apples ___." (every/each) has no correct answer.
- Options like "neither" vs "neither...nor" are ambiguous.
- Questions copy the example sentence.

## Flow
1. **Lesson** (no quiz on screen): short heading, rule, example, don't say.
2. Swipe up or tap "Start quiz".
3. **Rule quiz**: 5 questions, one per screen.
4. A wrong answer shows the reason and returns at the end of the queue.
5. All 5 correct unlocks the next rule.
6. After rules 5, 10 ... 120: **checkpoint** of 10 new mixed questions, 2 per rule, never two in a row from one rule. Same retry logic; finishing unlocks the next block.

Totals: 600 rule + 240 checkpoint = **840 unique questions**.

## Question types (one each per rule)
| # | Type | Input |
|---|---|---|
|1|Pick one of two|Tap|
|2|Pick one of four|Tap|
|3|Type the word (base word given)|Keyboard|
|4|Two blanks|Tap a pair|
|5|Replace the wrong word|Keyboard|

Checkpoints use the same five types, twice each.

## Data
Add to each rule:
```json
{"short_title":"Each vs every","short_rule":"max 140 chars","example":"","dont_say":"","say":"",
 "quiz":[{"id":"r001q1","type":"choose","q":"She ___ here.","options":["is","are"],"answers":["is"],"why":""}]}
```
`type` is `choose` or `type`. `answers` lists every accepted answer. Checkpoints: `{"block":1,"quiz":[...]}`.

## Content rules and release gate
An automated check must pass before shipping:
- exactly 5 questions per rule, 10 per checkpoint;
- unique id, and unique normalised sentence across all 840 and all lesson examples;
- choose answers appear in options once; short_title is 24 chars or fewer.

A person must then review grammar and single-answer correctness. Automation cannot prove either.

## Progress and states
Save locally: unlocked rule, current queue, first-try accuracy, missed rules (for Practice). Reopening resumes the same question. Locked rules show a lock. Completed lessons can be re-read.

## Delivery
1. Data model and validator.
2. Lesson and quiz screens (Compose: `VerticalPager` is not needed; use separate destinations so the quiz can't peek).
3. Checkpoints and saved progress.
4. Content in batches of 10 rules: write, validate, review.

## Done when
A rule never shows its quiz on the lesson screen, locks hold after restart, and no heading is truncated on a 360dp screen at large font size.
