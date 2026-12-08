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

Transition coverage нь FSM-ийн тодорхойлсон шилжилт бүрийг тестээр гүйцэтгэж шалгасан эсэхийг харуулдаг.

Гэхдээ transition coverage дангаараа бүх боломжит үйл явдлын дараалал, бүх өгөгдлийн утга болон урт хугацааны төлөвийн зөв байдлыг баталж чадахгүй.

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

## 10. D1 хэсэг – Regression Test

Model checker-ээс олдсон counterexample-ийг ашиглан regression test нэмнэ.

Эхлээд production кодыг өөрчлөхгүйгээр тестийг ажиллуулж, алдаа илэрч байгааг шалгана. Энэ нь өмнө нь илэрсэн алдааг тестээр дахин гаргаж баталгаажуулах зорилготой.

## 11. D2 хэсэг – Алдааг засах

Regression test-ээр батлагдсан алдааг production кодод засна.

Засварын дараа bounded model checker болон бүх JUnit тестийг дахин ажиллуулж, системийн инвариантууд зөрчигдөхгүй байгааг шалгана.

## 12. Туршилтын үр дүн

Дараах үр дүнгийн файлуудыг туршилтуудыг ажиллуулсны дараа хадгална.

| Файл | Тайлбар |
|---|---|
| `results/mvn-test-B.txt` | Transition testing-ийн үр дүн |
| `results/checker-bug.txt` | Алдаатай эх код дээрх model checker-ийн үр дүн |
| `results/mvn-test-regression-red.txt` | Regression test-ийн алдаа илэрсэн үр дүн |
| `results/checker-clean.txt` | Засварын дараах model checker-ийн үр дүн |
| `results/mvn-test-final.txt` | Эцсийн бүх тестийн үр дүн |

## 13. Дүгнэлт

Энэ лабораторийн ажлаар Finite State Machine загварчлал болон Model Checking-ийн үндсэн ойлголтуудыг судална. Gumball Machine системийн төлөвүүд болон шилжилтүүдийг Mermaid диаграммаар дүрсэлнэ. JUnit 5 ашиглан transition testing хийж, шилжилтүүдийн зөв ажиллагааг шалгана. Bounded Model Checking ашиглан олон боломжит үйл явдлын дарааллыг автоматаар шалгана. Илэрсэн алдааг regression test-ээр баталгаажуулж, дараа нь эх кодод засвар хийнэ. Гэхдээ depth 5 хүртэлх шалгалт нь бүх боломжит үйлдэл, бүх урттай дараалалд систем зөв ажиллахыг бүрэн батлахгүй. TLA+ зэрэг formal specification хэрэгслүүд нь системийн төлөв болон шинж чанарыг илүү нарийвчлан загварчилж, шалгахад ашиглагддаг.