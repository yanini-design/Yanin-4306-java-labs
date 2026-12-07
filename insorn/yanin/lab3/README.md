# Lab 3 – Control Structures

- **Name:** Yanin Insorn
- **Student ID:** 693040430-6
- **Section:** 1

## Questions

1. What are the two ways the guessing loop in NumberGuessingGame can end, and how does your loop condition check both?

- 1.เดาถูก 2.เดาครบ5ครั้ง เช็คทั้งสองแบบได้เพราะใช้ && ถ้าฝั่งหนึ่งเป็นเท็จ loopจะหยุด

2. Which loop did you use to keep asking for the max value in ConfigurableNumberGuessingGame, and why does it fit a value that must be read before it can be checked?
   -ใช้ do-while เพราะ loopนี้จะทำงานก่อนค่อยเช็คเงื่อนไข จากโจทย์ต้องป้อนค่าก่อนจึงจะเช็คได้

3. In NumberGuessingGames, why must the answer be generated inside the loop that repeats the games? What would the player notice if it were generated only once?
   -ต้องสุ่มคำตอบใหม่ทุกเกมเลยต้องสุ่มในloopที่วนเล่นเกม ถ้าสุ่มครั้งเดียวทุกเกมก็จะคำตอบเหมือนเดิมและเดาถูกเกมถัดไป

## AI Usage Declaration (Lab 3 trial: does not affect your score)

Answer honestly. Your answers will not affect your score and will not be used to penalize you. Code checks still apply as usual. Copy the block below once for each of Problems 2 and 3.

### Problem 2

1. Did AI write or complete any of your code?

- [ ] No, I wrote all of it (using AI to explain concepts or error messages is fine)
- [x] Yes, half or less (≤ 50%)
- [ ] Yes, more than half (> 50%)

If yes, name the AI tool and the methods or lines it wrote: Claude

2. Which part of your code are you least confident you can explain?

- การใช้ลูป do-while

### Problem 3

1. Did AI write or complete any of your code?

- [ ] No, I wrote all of it (using AI to explain concepts or error messages is fine)
- [x] Yes, half or less (≤ 50%)
- [ ] Yes, more than half (> 50%)

If yes, name the AI tool and the methods or lines it wrote: Claude

2. Which part of your code are you least confident you can explain?

- loopซ้อนloop
