# Grade Summary — JUnit coverage lab

Bài lab môn Kiểm định phần mềm: một chương trình Java nhỏ có **vòng lặp** và **lệnh rẽ nhánh**, sau đó được kiểm thử bằng JUnit 5 theo hai mức:

1. **Statement coverage** — mọi câu lệnh trong chương trình đều được thực thi ít nhất một lần.
2. **Path coverage** — mọi đường đi logic (mọi tổ hợp nhánh khả thi) đều được kiểm thử.

## Chương trình

`GradeService.summarize(int[])` nhận danh sách điểm thi (0–100) và trả về:

| Kết quả | Điều kiện |
|---|---|
| `NO_DATA` | mảng `null` hoặc rỗng |
| `INVALID` | có điểm < 0 hoặc > 100 |
| `EXCELLENT` | điểm trung bình ≥ 90 |
| `PASS` | 60 ≤ điểm trung bình < 90 |
| `FAIL` | điểm trung bình < 60 |

Phương thức chứa vòng lặp `for` duyệt từng điểm và các lệnh `if`/`return` rẽ nhánh.

## Chạy chương trình

```bash
mvn -q compile
java -cp target/classes vn.edu.phenikaa.grades.GradeApp 95,90,88
# EXCELLENT
```

Không truyền tham số thì chương trình đọc điểm từ bàn phím:

```bash
java -cp target/classes vn.edu.phenikaa.grades.GradeApp
# Enter scores (comma-separated): 75,80,55
# PASS
```

## Chạy kiểm thử

```bash
mvn test
```

- `GradeServiceStatementCoverageTest` — các ca kiểm thử bao phủ mọi câu lệnh (issue #1).
- `GradeServicePathCoverageTest` — các ca kiểm thử bao phủ mọi đường đi (issue #2).

## Cấu trúc

```
src/main/java/vn/edu/phenikaa/grades/GradeService.java   # logic: vòng lặp + rẽ nhánh
src/main/java/vn/edu/phenikaa/grades/GradeApp.java       # CLI
src/test/java/vn/edu/phenikaa/grades/                    # JUnit 5 tests
```
