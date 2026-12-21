# 120 Rules: design

## Tokens (keeps your current look)
| Token | Hex | Use |
|---|---|---|
|bg|#262626|screen|
|surface|#3D3D3D|cards, buttons|
|ink|#F0E8D8|text|
|teal|#98C4C3|example, primary button|
|coral|#F29A8C|don't say, wrong|
|green|#B5D98F|correct|

Text on teal, coral, green is #111111. Fonts: Outfit (headings), DM Sans (body).
Type: heading 28sp, sentence 20sp, body 16sp, label 13sp.
Spacing: 20dp screen edge, 12dp between cards, 16dp inside. Radius: cards 20dp, buttons 28dp. Touch targets 52dp+. Lesson text left aligned. Correct and wrong always carry words or ✓ ✕, not colour alone.

## Lesson
```
[←]      Rule 2 of 120
Both + not              heading, 1–2 lines
Beginner
┌ Rule ───────────────┐ surface, max 3 lines
┌ Example ────────────┐ teal
┌ Don't say ──────────┐ coral, struck through
│ Say: ...            │
[    Start quiz       ] pinned; swipe up also works
```
If large fonts overflow, the cards scroll and the button stays pinned; swipe starts the quiz only at the bottom.

## Quiz
```
[←]   Both + not   2/5
▰▰▱▱▱
Choose the right word
┌ Sentence with ___ ──┐
[ option ]  [ option ]     (4 options: 2×2; typing: field + Check)
┌ ✓ Correct / ✕ why ──┐   after answering
[      Continue       ]
```
No auto-advance. Options lock after the answer.

## Rule complete
"Both + not done", first-try score, button "Next rule". Every 5th: "Start checkpoint".

## Checkpoint
Same as quiz, header "Checkpoint 1 · 3/10", no rule name (it would give hints). Result lists rules to review.

## Rule list
Rows: number, short heading, ✓ / current / 🔒. A checkpoint row follows every five.

## Short headings, rules 1–5
Each vs every · Both + not · Who, which, that · If sentences · One of the

Hide the bottom navigation inside lesson and quiz to free space.
