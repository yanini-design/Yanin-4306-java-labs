# Lab 5 – OOP Part 1: Classes, Objects, and References

- **Name:** Yanin Insorn
- **Student ID:** 693040430-6
- **Section:** 1

## Questions

1. In Lab 4, GuessingGamesWithMethods kept min, max, and maxTries in static variables. Why could that program not hold an easy game and a hard game at the same time? How does GuessingGame make this possible?

- staticมีอันเดียวใช้ร่วมกันหมด ถ้าตั้งค่าเกมยาก ค่าเกมง่ายก็โดนทับ แต่ในGuessingGame แต่ละเกมมีค่าของใครของมันเลยสร้างหลายเกมได้

2. In Lab 4, checkGuess had two parameters, guess and answer. In GuessingGame, it has only guess. Where does it get the answer now?

- เอาค่าจากanswerที่เก็บไว้ในobjectเกมนั้นเลย ไม่ต้องส่งค่าเข้า

3. GuessingGame has setMaxTries but no setMax. Suppose that someone added setMax and called setMax(3) on a game whose answer is 8. What would go wrong?

- คำตอบ8จะอยู่นอกช่วง ถ้าพิมพ์8โปรแกรมจะบอกว่าเกินช่วงและไม่รับ ทำให้ไม่มีทางทายถูก

4. Why is numGames a static variable and not an instance variable? What would getNumGames return if numGames were an instance variable?

- เอาไว้นับจำนวนเกมรวมทั้งหมด เลยต้องใช้ตัวแปรเดียวกัน ถ้าเป็นinstanceแต่ละเกมจะนับของตัวเองได้แค่1ตลอด แต่เป็นstaticจะcompileไม่ผ่าน

## AI Usage Declaration (trial: does not change your score)

Answer honestly. Your answers do not change your score, and we will not use them to punish you. Code checks still happen as usual.

### Problem 2

1. Did AI write or finish any of your code?

- [ ] No, I wrote all of it (using AI to explain concepts, error messages, or to give hints on my own design is OK)
- [x] Yes, half or less (≤ 50%)
- [ ] Yes, more than half (> 50%)

If yes, write the name of the AI tool and the methods or lines that it wrote: Claude

2. Which part of your code are you least sure that you can explain?

- Recursion

---
