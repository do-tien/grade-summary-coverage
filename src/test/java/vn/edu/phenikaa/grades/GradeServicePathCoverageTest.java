package vn.edu.phenikaa.grades;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Path coverage cho {@link GradeService#summarize(int[])}.
 *
 * <p>Tập đường đi cơ sở (xem issue #2):
 *
 * <pre>
 * P1: scores == null                         -> NO_DATA
 * P2: scores rỗng (0 vòng lặp)               -> NO_DATA
 * P3: vòng lặp gặp score &lt; 0                 -> INVALID
 * P4: vòng lặp gặp score &gt; 100               -> INVALID
 * P5: hết vòng lặp, average &gt;= 90            -> EXCELLENT
 * P6: hết vòng lặp, 60 &lt;= average &lt; 90       -> PASS
 * P7: hết vòng lặp, average &lt; 60             -> FAIL
 * </pre>
 */
@DisplayName("Path coverage cho GradeService.summarize")
class GradeServicePathCoverageTest {

    @Test
    @DisplayName("P1: scores null -> NO_DATA")
    void p1NullScores() {
        assertEquals("NO_DATA", GradeService.summarize(null));
    }

    @Test
    @DisplayName("P2: mảng rỗng, vòng lặp chạy 0 lần -> NO_DATA")
    void p2EmptyScores() {
        assertEquals("NO_DATA", GradeService.summarize(new int[0]));
    }

    @Test
    @DisplayName("P3: điểm âm, nhánh invalid đúng -> INVALID")
    void p3NegativeScore() {
        assertEquals("INVALID", GradeService.summarize(new int[] {-5}));
    }

    @Test
    @DisplayName("P4: điểm lớn hơn 100, nhánh invalid đúng -> INVALID")
    void p4ScoreAboveHundred() {
        assertEquals("INVALID", GradeService.summarize(new int[] {101}));
    }

    @Test
    @DisplayName("P5: mọi điểm hợp lệ, trung bình >= 90 -> EXCELLENT")
    void p5ExcellentAverage() {
        assertEquals("EXCELLENT", GradeService.summarize(new int[] {95, 90, 88}));
    }

    @Test
    @DisplayName("P6: mọi điểm hợp lệ, 60 <= trung bình < 90 -> PASS")
    void p6PassingAverage() {
        assertEquals("PASS", GradeService.summarize(new int[] {75, 80, 55}));
    }

    @Test
    @DisplayName("P7: mọi điểm hợp lệ, trung bình < 60 -> FAIL")
    void p7FailingAverage() {
        assertEquals("FAIL", GradeService.summarize(new int[] {20, 30}));
    }
}
