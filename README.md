# Lab 12 – Finite State Machine (FSM) and Model Checking

## 1. Оюутны мэдээлэл

- Оюутны нэр: Эрдэнэтунгалаг
- Оюутны код: B232270157
- Хичээл: F.CSA313
- Лаборатори: Lab 12 – FSM and Model Checking

## 2. Ашигласан орчин

### Java version

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
```

### Maven болон үйлдлийн систем

```text
Apache Maven 3.9.10 (5f519b97e944483d878815739f519b2eade0a91d)
Maven home: C:\Program Files\Apache\Maven\apache-maven-3.9.10
Java version: 26, vendor: Oracle Corporation, runtime: C:\Program Files\Java\jdk-26
Default locale: en_US, platform encoding: UTF-8
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## 3. FSM-ийн төлөвүүд

Gumball Machine систем нь дараах гурван төлөвтэй.

| Төлөв | Тайлбар |
|---|---|
| IDLE | Машин зоос хүлээн авахад бэлэн |
| READY | Зоос орсон бөгөөд бүтээгдэхүүн гаргахад бэлэн |
| SOLD_OUT | Бүтээгдэхүүн дууссан |

## 4. FSM-ийн үйл явдлууд

Систем дараах үйл явдлуудыг хүлээн авна.

- `insertCoin` – зоос хийх
- `ejectCoin` – зоос буцааж авах
- `turnCrank` – бариул эргүүлэх
- `refill(n)` – машинд бүтээгдэхүүн нэмэх
## 5. FSM диаграмм

```mermaid
stateDiagram-v2
    [*] --> IDLE: new GumballMachine(n) [n > 0]
    [*] --> SOLD_OUT: new GumballMachine(n) [n == 0]

    IDLE --> READY: insertCoin / hasCoin=true
    IDLE --> IDLE: ejectCoin [ignored]
    IDLE --> IDLE: turnCrank [ignored]
    IDLE --> IDLE: refill(n) [n > 0] / add gumballs

    READY --> READY: insertCoin [ignored]
    READY --> IDLE: ejectCoin / hasCoin=false
    READY --> IDLE: turnCrank [gumballs > 1] / dispense
    READY --> SOLD_OUT: turnCrank [gumballs == 1] / dispense
    READY --> READY: refill(n) [n > 0] / add gumballs

    SOLD_OUT --> SOLD_OUT: insertCoin [ignored]
    SOLD_OUT --> SOLD_OUT: ejectCoin [ignored]
    SOLD_OUT --> SOLD_OUT: turnCrank [ignored]
    SOLD_OUT --> IDLE: refill(n) [n > 0] / add gumballs
``` 
## 6. Системийн инвариантууд

Системийн төлөв болон өгөгдөл дараах нөхцөлүүдийг хангах ёстой.

- **I1:** `gumballs >= 0` – бүтээгдэхүүний тоо хэзээ ч сөрөг байж болохгүй.
- **I2:** `state == SOLD_OUT` байх нөхцөл нь `gumballs == 0` байхтай тохирч байх ёстой.
- **I3:** `hasCoin == true` үед `state == READY` байх ёстой.

## 7. A хэсэг – FSM загварчлал

Энэ хэсэгт Gumball Machine системийн төлөвүүд болон үйл явдлуудыг Mermaid state diagram ашиглан дүрсэлсэн.

Диаграммд зөвшөөрөгдсөн шилжилтүүдээс гадна тухайн төлөвт үйл явдал хүлээн авах боломжгүй үед үүсэх ignored шилжилтүүдийг харуулсан.

## 8. B хэсэг – Transition Testing

FSM диаграммын шилжилт бүрийг шалгахын тулд JUnit 5 ашиглан тус тусдаа тест бичнэ.

Тестүүдээр дараах зүйлсийг шалгана:

- Зөв үйл явдал ирэхэд төлөв зөв өөрчлөгдөж байгаа эсэх
- Буруу үйл явдал ирэхэд төлөв өөрчлөгдөхгүй байгаа эсэх
- Зоос хийх болон буцаах үйлдэл зөв ажиллаж байгаа эсэх
- Бүтээгдэхүүн гаргах болон дахин дүүргэх үйлдэл зөв ажиллаж байгаа эсэх

### Transition coverage-ийн тайлбар

Энэ лабораторид FSM-ийн 13 үйл явдлын шилжилт бүрийг тусдаа JUnit тестээр шалгасан. Нийт 13 тест ажиллахад 13 нь амжилттай болж, алдаа болон уналт гараагүй. Тестүүд нь зөв болон буруу үйл явдлын үед төлөв зөв өөрчлөгдөж байгаа эсэхийг шалгасан. Гэхдээ transition coverage нь зөвхөн шилжилт бүрийг шалгадаг бөгөөд бүх боломжит үйл явдлын дараалал болон системийн бүх инвариант үргэлж биелэхийг батлахгүй. Иймээс дараагийн хэсэгт bounded model checking ашиглан олон үйл явдлын дарааллыг шалгана.

### B хэсгийн тестийн үр дүн

Тестийн үр дүнг `results/mvn-test-B.txt` файлд хадгалсан.

- Нийт тест: 13
- Амжилттай: 13
- Амжилтгүй: 0
- Алдаа: 0
- Build status: BUILD SUCCESS

Бүх 13 шилжилтийн тест амжилттай ажилласан.


### Шилжилтийн тестийн хүснэгт

| # | Эхлэх төлөв | Event | Guard / нөхцөл | Дараагийн төлөв | Test method |
|---|---|---|---|---|---|
| I1 | Initial | Constructor | n > 0 | IDLE | Constructor initialization |
| I2 | Initial | Constructor | n == 0 | SOLD_OUT | Constructor initialization |
| 1 | IDLE | insertCoin | — | READY | idleInsertCoinGoesToReady |
| 2 | IDLE | ejectCoin | Ignored | IDLE | idleEjectCoinIsIgnored |
| 3 | IDLE | turnCrank | Ignored | IDLE | idleTurnCrankIsIgnored |
| 4 | IDLE | refill(n) | n > 0 | IDLE | idleRefillAddsGumballs |
| 5 | READY | insertCoin | Ignored | READY | readyInsertCoinIsIgnored |
| 6 | READY | ejectCoin | — | IDLE | readyEjectCoinReturnsToIdle |
| 7 | READY | turnCrank | gumballs > 1 | IDLE | readyTurnCrankWithMoreThanOneGumballGoesToIdle |
| 8 | READY | turnCrank | gumballs == 1 | SOLD_OUT | readyTurnCrankWithLastGumballGoesToSoldOut |
| 9 | READY | refill(n) | n > 0 | READY | readyRefillKeepsReadyState |
| 10 | SOLD_OUT | insertCoin | Ignored | SOLD_OUT | soldOutInsertCoinIsIgnored |
| 11 | SOLD_OUT | ejectCoin | Ignored | SOLD_OUT | soldOutEjectCoinIsIgnored |
| 12 | SOLD_OUT | turnCrank | Ignored | SOLD_OUT | soldOutTurnCrankIsIgnored |
| 13 | SOLD_OUT | refill(n) | n > 0 | IDLE | soldOutRefillGoesToIdle |

## 9. C хэсэг – Bounded Model Checking

Энэ хэсэгт системийн үйл явдлуудын дарааллыг автоматаар үүсгэж шалгах bounded model checker хэрэгжүүлнэ.

Шалгалтад дараах үйл явдлуудыг ашиглана:

- `insertCoin`
- `ejectCoin`
- `turnCrank`
- `refill(2)`

Шалгах эхний бүтээгдэхүүний тоо:

- 0
- 1
- 3

Хамгийн их дарааллын гүн: 5.

Model checker нь боломжит дарааллуудыг гүйцэтгэж, системийн инвариантууд зөрчигдөж байгаа эсэхийг шалгана. Зөрчил илэрсэн тохиолдолд хамгийн богино counterexample-ийг тодорхойлно.
### C хэсгийн Model Checker-ийн үр дүн

Model Checker нь 3 өөр эхний бөмбөгийн тоо (0, 1, 3) болон 4 төрлийн үйл явдлыг ашиглан 0–5 урттай бүх боломжит дарааллыг шалгасан.

- Нийт шалгасан дараалал: 4095
- Инвариант зөрчсөн дараалал: 210
- Илэрсэн инвариант: I3 (`hasCoin iff state == READY`)
- Туршилтын үр дүн: BUILD FAILURE

**Хамгийн богино counterexample:**

- Эхний бөмбөгийн тоо: 1
- Үйл явдлын дараалал: `insertCoin` → `turnCrank`
- Эцсийн төлөв: `SOLD_OUT`
- Бөмбөгийн тоо: 0
- `hasCoin`: true

Сүүлийн бөмбөгийг гаргасны дараа төлөв `SOLD_OUT` болсон боловч `hasCoin` утга `true` хэвээр үлдсэн. Иймээс I3 инвариант зөрчигдсөн.

Бүтэн шалгалтын үр дүнг `results/checker-bug.txt` файлд хадгалсан.


## 10. D1 хэсэг – Regression Test

C хэсэгт илэрсэн хамгийн богино counterexample болох `insertCoin` → `turnCrank` дарааллыг ашиглан regression test нэмсэн.

Тест нь эхлээд 1 бөмбөгтэй машинд зоос хийж, дараа нь бөмбөгийг гаргана. Үүний дараа машин `SOLD_OUT` төлөвтэй, `hasCoin` утга `false` байх ёстой гэж шалгана.

Production кодыг өөрчлөхгүйгээр тестийг ажиллуулахад дараах үр дүн гарсан:

- Tests run: 1
- Failures: 1
- Errors: 0
- Хүлээгдэж байсан утга: `false`
- Бодит утга: `true`
- Туршилтын үр дүн: BUILD FAILURE

Энэ нь Model Checker-ээр илэрсэн I3 инвариантын зөрчлийг regression test дахин баталж байгааг харуулж байна.

Бүтэн тестийн үр дүнг `results/mvn-test-regression-red.txt` файлд хадгалсан.

## 11. D2 хэсэг – Алдааг засах

D1 хэсэгт нэмсэн regression test болон C хэсгийн Model Checker-ээр илэрсэн алдааг зассан.

`GumballMachine.java` файлын `turnCrank()` method дотор сүүлийн бохь гарах үед `hasCoin` утгыг `false` болгох засвар хийсэн.

Өмнө нь `SOLD_OUT` төлөвт шилжих үед `hasCoin` утга `true` хэвээр үлддэг байсан. Засварын дараа `SOLD_OUT` төлөвт шилжихийн өмнө `hasCoin = false` болгосон.

Засварын дараах Model Checker-ийн үр дүн:

- Нийт шалгасан дараалал: 4095
- Инвариант зөрчил: 0
- Хамгийн богино counterexample: none
- Туршилтын үр дүн: BUILD SUCCESS

Бүх JUnit тестийг дахин ажиллуулахад:

- Нийт тест: 15
- Амжилттай: 15
- Алдаа: 0
- Туршилтын үр дүн: BUILD SUCCESS

Bounded Model Checking нь 0–5 гүн хүртэлх дарааллыг шалгасан. Энэ нь бүх боломжит дараалалд алдаа байхгүйг бүрэн батлахгүй боловч сонгосон хүрээнд инвариантууд зөрчигдөөгүйг харуулж байна.

## 12. Туршилтын үр дүн

Туршилтуудын бодит үр дүнг дараах файлуудад хадгалсан.

| Файл | Тайлбар |
|---|---|
| `results/mvn-test-B.txt` | Transition testing-ийн үр дүн |
| `results/checker-bug.txt` | Алдаатай эх код дээрх model checker-ийн үр дүн |
| `results/mvn-test-regression-red.txt` | Regression test-ийн алдаа илэрсэн үр дүн |
| `results/checker-clean.txt` | Засварын дараах model checker-ийн үр дүн |
| `results/mvn-test-final.txt` | Эцсийн бүх тестийн үр дүн |

## 13. Дүгнэлт

## 13. Дүгнэлт

Энэ лабораторийн ажлаар бохь зарагч машиныг FSM ашиглан загварчилж, төлөв хоорондын шилжилтүүдийг шалгаж сурлаа. Эхлээд системийн төлөв болон үйл явдлуудыг тодорхойлж, дараа нь шилжилт бүрд JUnit тест бичсэн. Model Checker ашиглан олон төрлийн үйл явдлын дарааллыг автоматаар шалгахад `hasCoin` утгатай холбоотой алдаа илэрсэн. Энэ алдааг regression test ашиглан дахин шалгаж баталгаажуулсан. Дараа нь production кодыг засаж, Model Checker-ийг дахин ажиллуулахад 4095 дарааллаас инвариант зөрчсөн тохиолдол гараагүй. Эцсийн байдлаар нийт 15 тест амжилттай болсон. Энэ ажлаас FSM болон Model Checking нь програмын алдааг олох, шалгах үед хэрэгтэй гэдгийг ойлголоо. Мөн TLA+ нь ийм төрлийн системийн төлөв, шилжилт болон шинж чанарыг математик аргаар загварчилж шалгахад ашиглагддаг гэдгийг судаллаа.