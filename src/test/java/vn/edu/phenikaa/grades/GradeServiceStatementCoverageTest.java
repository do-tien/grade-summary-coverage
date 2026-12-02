package vn.edu.phenikaa.grades;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Statement coverage cho {@link GradeService#summarize(int[])}.
 *
 * <p>Mỗi ca kiểm thử được đánh số theo câu lệnh mà nó bao phủ (xem issue #1).
 */
@DisplayName("Statement coverage cho GradeService.summarize")
class GradeServiceStatementCoverageTest {

    @Test
    @DisplayName("S1: mảng null -> NO_DATA")
    void nullScoresReturnNoData() {
        assertEquals("NO_DATA", GradeService.summarize(null));
    }

    @Test
    @DisplayName("S1: mảng rỗng -> NO_DATA")
    void emptyScoresReturnNoData() {
        assertEquals("NO_DATA", GradeService.summarize(new int[0]));
    }

    @Test
    @DisplayName("S2: có điểm âm -> INVALID")
    void negativeScoreReturnsInvalid() {
        assertEquals("INVALID", GradeService.summarize(new int[] {80, -1}));
    }

    @Test
    @DisplayName("S2: có điểm lớn hơn 100 -> INVALID")
    void scoreAboveHundredReturnsInvalid() {
        assertEquals("INVALID", GradeService.summarize(new int[] {80, 101}));
    }

    @Test
    @DisplayName("S3+S4: điểm hợp lệ, trung bình >= 90 -> EXCELLENT")
    void highAverageReturnsExcellent() {
        assertEquals("EXCELLENT", GradeService.summarize(new int[] {95, 90, 88}));
    }

    @Test
    @DisplayName("S5: trung bình trong [60, 90) -> PASS")
    void mediumAverageReturnsPass() {
        assertEquals("PASS", GradeService.summarize(new int[] {75, 80, 55}));
    }

    @Test
    @DisplayName("S6: trung bình < 60 -> FAIL")
    void lowAverageReturnsFail() {
        assertEquals("FAIL", GradeService.summarize(new int[] {20, 30}));
    }
}
