# Lab 4 – Methods and Arrays

- **Name:** Yanin Insorn
- **Student ID:** 693040430-6
- **Section:** 1

## Questions

1. In GuessingGamesWithHistory, why does sortAscending sort a copy of the array, and not the array that it receives? If it sorted the original array, what would the review of the guesses show?

-ส่งarrayเข้าเมธอด มันจะได้arrayตัวเดิม ไม่ใช่ตัวใหม่ ถ้าเรียงตัวต้นฉบับ ลำดับที่ผู้ใช้ทายจะหายไป แต่ตอน review ต้องแสดงคำทายตามลำดับที่ผู้ใช้พิมพ์ เช่น ผู้ใช้ทาย 5, 9, 7 ถ้าเรียงตัวต้นฉบับ มันจะเป็น 5, 7, 9 ดู Guess 2 จะได้ 7 ทั้งที่อาจเป็น 9 เลยต้องเรียงสำเนาแล้วเก็บตัวเดิมไว้

2. In GuessingGamesWithHistory, why does hasGuessed need the parameter numGuesses? What could go wrong if it checked every element of the guesses array?

-array มีที่เก็บ maxTries แต่มีแค่ numGuesses ช่องแรกที่เก็บค่าที่ผู้ใช้ทายจริง ช่องที่เหลือยังเป็นค่าเริ่มต้นคือ 0 ถ้าเช็กทุกช่อง ผู้ใช้ทาย 0 ครั้งแรก โปรแกรมจะขึ้น 0 ในช่องที่ยังว่างทั้งที่ยังไม่เคยทาย และการทายนั้นจะไม่ถูกนับ

3. Why does SectionScores create its array with new int[numSections][], and not with new int[numSections][numStudents]?

-แต่ละsectionจำนวนนักเรียนไม่เท่ากัน ถ้าใช้new int[numSections][numStudents] ทุกแถวจะยาวเท่ากัน แต่ถ้าใช้new int[numSections][] จะสร้างแถวก่อนแล้วค่อยสร้างแถวให้ขนาดพอดีหลังอ่านจำนวนนักเรียนsectionนั้น

## AI Usage Declaration (trial: does not change your score)

Answer honestly. Your answers do not change your score, and we will not use them to punish you. Code checks still happen as usual. Copy the block below four times: for Problem 2, Problem 3, Problem 4, and Problem 5.

### Problem \_\_\_

1. Did AI write or finish any of your code?

- [ ] No, I wrote all of it (using AI to explain concepts or error messages is OK)
- [x] Yes, half or less (≤ 50%)
- [ ] Yes, more than half (> 50%)

If yes, write the name of the AI tool and the methods or lines that it wrote: Claude

2. Which part of your code are you least sure that you can explain?

- sortAscending

---
