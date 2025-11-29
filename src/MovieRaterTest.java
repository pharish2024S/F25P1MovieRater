import java.io.IOException;
import student.TestCase;

/**
 * @author CS3114/5040 Staff
 * @version Summer 2025
 *
 */
public class MovieRaterTest extends TestCase {
    private MovieRaterDB it;

    /**
     * Sets up the tests that follow. In general, used for initialization
     */
    public void setUp() {
        it = new MovieRaterDB();
    }


    /**
     * Test clearing on initial
     *
     * @throws IOException
     */
    public void testClearInit() throws IOException {
        assertFalse(it.addReview(1, 1, 0));
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 1, 2));
        assertTrue(it.addReview(1, 1, 7));
        assertFalse(it.addReview(-1, 1, 2));
        assertFalse(it.addReview(1, -1, 2));
        assertFalse(it.addReview(1, 1, -2));
        assertFalse(it.addReview(1, 1, 11));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * tests addReview method
     *
     * @throws IOException
     */
    public void testAddReview() throws IOException {
        assertTrue(it.addReview(1, 1, 2));
        assertTrue(it.addReview(2, 2, 3));
        assertTrue(it.addReview(3, 3, 4));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * more insert testing
     */
    public void testInsertMore() {
        // inserting values in new row and new column - first node
        assertTrue(it.addReview(1, 1, 7));
        // followed by new row and existing column - third node
        assertTrue(it.addReview(2, 1, 7));
        // followed by existing row and new column - second node
        assertTrue(it.addReview(1, 2, 7));
        // inserting value in existing row and existing column - updating first
        // node
        assertTrue(it.addReview(1, 1, 9));
        // inserting value in new row and new column - sixth node
        assertTrue(it.addReview(3, 3, 7));
        // bad row
        assertFalse(it.addReview(0, 1, 1));
        // bad column
        assertFalse(it.addReview(1, 0, 1));
        // bad value
        assertFalse(it.addReview(1, 1, 0));
        // bad value
        assertFalse(it.addReview(1, 1, 11));
    }


    /**
     * Test empty print movie or reviewer
     *
     * @throws IOException
     */
    public void testRefMissing() throws IOException {
        assertNull(it.listMovie(2));
        assertNull(it.listReviewer(3));
        assertFalse(it.deleteScore(5, 1));
        assertFalse(it.deleteReviewer(2));
        assertFalse(it.deleteMovie(2));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * tests when reviewer is successfully deleted
     *
     * @throws IOException
     */
    public void testDeleteReviewer() throws IOException {
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.addReview(3, 5, 5));
        assertTrue(it.deleteReviewer(2));
        assertTrue(it.deleteReviewer(3));
        assertTrue(it.addReview(1, 1, 1));
        assertFalse(it.deleteReviewer(2));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * tests when movie is successfully deleted
     *
     * @throws IOException
     */
    public void testDeleteMovie() throws IOException {
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.addReview(3, 5, 5));
        assertTrue(it.deleteMovie(3));
        assertTrue(it.deleteMovie(5));
        assertTrue(it.addReview(1, 1, 1));
        assertFalse(it.deleteMovie(2));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * test when score is successfully deleted and also non-existent
     *
     * @throws IOException
     */
    public void testDeleteScore() throws IOException {
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.addReview(3, 5, 5));
        assertTrue(it.deleteScore(2, 3));
        assertTrue(it.deleteScore(3, 5));
        assertFalse(it.deleteScore(2, 3));
        assertTrue(it.clear());
        assertFalse(it.deleteScore(2, 3));
        assertTrue(it.addReview(1, 1, 2));
        assertTrue(it.addReview(1, 2, 3));
        assertTrue(it.addReview(1, 3, 4));
        assertTrue(it.addReview(2, 1, 2));
        assertTrue(it.addReview(2, 2, 3));
        assertTrue(it.addReview(2, 3, 4));
        assertTrue(it.addReview(3, 1, 2));
        assertTrue(it.addReview(3, 2, 3));
        assertTrue(it.addReview(3, 3, 4));
        assertTrue(it.addReview(5, 1, 2));
        assertTrue(it.addReview(5, 2, 3));
        assertTrue(it.addReview(5, 3, 4));
        assertTrue(it.addReview(1, 5, 2));
        assertTrue(it.addReview(2, 5, 3));
        assertTrue(it.addReview(3, 5, 4));
        assertTrue(it.deleteScore(3, 3));
        assertTrue(it.addReview(3, 3, 4));
        assertTrue(it.deleteScore(5, 2));
        assertFalse(it.deleteScore(4, 2));
        assertFalse(it.deleteScore(2, 4));
        assertTrue(it.deleteScore(2, 3));
        assertTrue(it.clear());
        assertTrue(it.addReview(1, 1, 2));
        assertTrue(it.deleteScore(1, 1));
        assertTrue(it.clear());
        // assertTrue(it.addReview(0, 2, 3));
        assertTrue(it.addReview(1, 1, 2));
        assertTrue(it.addReview(1, 2, 3));
        assertTrue(it.addReview(1, 3, 4));
        assertTrue(it.addReview(2, 1, 2));
        assertTrue(it.addReview(2, 2, 3));
        assertTrue(it.addReview(2, 3, 4));
        assertTrue(it.addReview(3, 1, 2));
        // assertTrue(it.addReview(3, 2, 3));
        assertTrue(it.addReview(3, 3, 4));
        assertTrue(it.deleteScore(2, 2));
        assertTrue(it.deleteScore(1, 2));
        assertTrue(it.deleteScore(1, 3));
        assertTrue(it.deleteScore(1, 1));
        assertTrue(it.clear());
        assertTrue(it.addReview(1, 1, 2));
        assertTrue(it.addReview(1, 2, 3));
        assertTrue(it.addReview(1, 3, 4));
        assertTrue(it.addReview(2, 1, 2));
        assertTrue(it.addReview(2, 2, 3));
        assertTrue(it.addReview(2, 3, 4));
        assertTrue(it.addReview(3, 1, 2));
        assertTrue(it.addReview(3, 2, 3));
        assertTrue(it.addReview(3, 3, 4));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * delete false node
     *
     * @throws IOException
     */
    public void deleteScoreFalseNode() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertFalse(it.deleteScore(5, 2));
    }


    // ----------------------------------------------------------
    /**
     * delete mid score
     *
     * @throws IOException
     */
    public void deleteScoreMiddle() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteScore(2, 2));
    }


    // ----------------------------------------------------------
    /**
     * delete score first node
     *
     * @throws IOException
     */
    public void deleteScoreFirstNode() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteScore(1, 1));
    }


    // ----------------------------------------------------------
    /**
     * delete score final node
     *
     * @throws IOException
     */
    public void deleteScoreFinalNode() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteScore(4, 2));
    }


    // ----------------------------------------------------------
    /**
     * non existeant mid node
     *
     * @throws IOException
     */
    public void deleteScoreNonExistantMiddleNode() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertFalse(it.deleteScore(3, 3));
    }


    // ----------------------------------------------------------
    /**
     * delete one node
     *
     * @throws IOException
     */
    public void deleteScoreOneNode() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.deleteScore(1, 1));
    }


    // ----------------------------------------------------------
    /**
     * tests deleting col header for deleteScore
     *
     * @throws IOException
     */
    public void testDeleteScoreColumnHeaderMissing() throws IOException {
        assertTrue(it.addReview(1, 3, 5));
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.deleteMovie(3));
        assertTrue(it.addReview(1, 3, 9));
        assertTrue(it.deleteScore(1, 3));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * Test insert two items and print
     *
     * @throws IOException
     */
    public void testRefinsertTwo() throws IOException {
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.addReview(2, 5, 5));
        assertFuzzyEquals("2: (3, 7) (5, 5)", it.printRatings());
        assertFuzzyEquals(it.listMovie(3), "3: 7");
        assertFuzzyEquals(it.listReviewer(2), "2: 7 5");
        assertNull(it.listReviewer(4));
        assertNull(it.listMovie(4));
        assertTrue(it.clear());
        assertTrue(it.addReview(5, 3, 4));
        assertFuzzyEquals("5: 4", it.listReviewer(5));
        assertTrue(it.addReview(2, 1, 4));
        assertTrue(it.addReview(1, 2, 3));
        assertTrue(it.clear());
        assertTrue(it.addReview(1, 6, 4));
        assertTrue(it.addReview(3, 4, 4));
        assertTrue(it.addReview(2, 2, 3));
    }


    // ----------------------------------------------------------
    /**
     * Test bad review values
     *
     * @throws IOException
     */
    public void testRefBadRatings() throws IOException {
        assertFalse(it.addReview(2, 3, -1));
        assertFalse(it.addReview(-1, -1, -1));
        assertFalse(it.addReview(2, 4, 0));
        assertFalse(it.addReview(2, 5, 20));
        assertFuzzyEquals(it.printRatings(), "");
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * Test insert 5 items and print
     *
     * @throws IOException
     */
    public void testRefinsertFive() throws IOException {
        assertTrue(it.addReview(7, 3, 10));
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.addReview(3, 5, 8));
        assertTrue(it.addReview(5, 7, 9));
        assertTrue(it.addReview(7, 7, 1));
        assertFuzzyEquals(multiline("2: (3, 7)", "3: (5, 8)", "5: (7, 9)",
            "7: (3, 10) (7, 1)"), it.printRatings());
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * tests similarity score method for reviewers
     *
     * @throws IOException
     */
    public void testSimilarReviewer() throws IOException {
        assertTrue(it.addReview(1, 1, 5));
        assertTrue(it.addReview(1, 3, 8));
        assertTrue(it.addReview(2, 1, 6));
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.addReview(3, 2, 7));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(4, 1, 2));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(2, it.similarReviewer(1));
        assertTrue(it.clear());
        assertEquals(-1, it.similarReviewer(1));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * similar review with arithmetic
     *
     * @throws IOException
     */
    public void testSimilarReviewerWithArithmetic() throws IOException {
        assertTrue(it.addReview(1, 1, 5));
        assertTrue(it.addReview(1, 2, 5));
        assertTrue(it.addReview(1, 3, 8));
        assertTrue(it.addReview(2, 1, 6));
        assertTrue(it.addReview(2, 2, 6));
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.addReview(3, 1, 7));
        assertTrue(it.addReview(3, 2, 7));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(4, 1, 2));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(1, it.similarReviewer(2));
    }


    // ----------------------------------------------------------
    /**
     * tests similarity score method for reviewers for last row
     *
     * @throws IOException
     */
    public void testSimilarReviewerLastRow() throws IOException {
        assertTrue(it.addReview(1, 1, 5));
        assertTrue(it.addReview(1, 3, 8));
        assertTrue(it.addReview(2, 1, 6));
        assertTrue(it.addReview(2, 3, 7));
        assertTrue(it.addReview(3, 2, 7));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(4, 1, 2));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(1, it.similarReviewer(2));
    }


    // ----------------------------------------------------------
    /**
     * tests similarReviewer when there are multiple shared movies
     *
     * @throws IOException
     */
    public void testSimilarReviewerMultipleSharedMovies() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(2, it.similarReviewer(1));
    }


    // ----------------------------------------------------------
    /**
     * tests similarReviewer when there is one shared movie
     *
     * @throws IOException
     */
    public void testSimilarReviewerOneSharedMovies() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(1, it.similarReviewer(4));
    }


    // ----------------------------------------------------------
    /**
     * tests similar reviewer for the middle row
     *
     * @throws IOException
     */
    public void testSimilarReviewerMiddleRow() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(1, it.similarReviewer(2));
    }


    // ----------------------------------------------------------
    /**
     * tests similarReviewer when trying to access non-existent row
     *
     * @throws IOException
     */
    public void testSimilarReviewerNegative() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(-1, it.similarReviewer(5));
    }


    // ----------------------------------------------------------
    /**
     * tests similarReviewer when there is no middle row
     *
     * @throws IOException
     */
    public void testSimilarReviewerNoMiddle() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(-1, it.similarReviewer(3));
        assertTrue(it.clear());
    }


    // ----------------------------------------------------------
    /**
     * tests similarReviewer when no reviewer shares movies
     *
     * @throws IOException
     */
    public void testSimilarReviewerNoSharedMovies() throws IOException {
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(4, 2, 1));
        assertEquals(-1, it.similarReviewer(2));
    }


    // ----------------------------------------------------------
    /**
     * test similarMovie
     *
     * @throws IOException
     */
    public void testSimilarMovie() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(4, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(2, 3, 5));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 1));
        assertEquals(4, it.similarMovie(1));
    }


    // ----------------------------------------------------------
    /**
     * testSimilarMovie last column
     *
     * @throws IOException
     *
     */
    public void testSimilarMovieLastCol() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(4, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(2, 3, 5));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 1));
        assertEquals(1, it.similarMovie(4));
    }


    // ----------------------------------------------------------
    /**
     * test similarMovie middle column
     *
     * @throws IOException
     */
    public void testSimilarMovieMiddleCol() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(4, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(2, 3, 5));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 1));
        assertEquals(4, it.similarMovie(2));
    }


    // ----------------------------------------------------------
    /**
     * test similarMovie when middle column is missing
     *
     * @throws IOException
     */
    public void testSimilarMovieMissingCol() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(4, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.addReview(1, 4, 1));
        assertEquals(-1, it.similarMovie(3));
    }


    // ----------------------------------------------------------
    /**
     * Test similarMovie when scores are same(lowest index must be returned)
     *
     * @throws IOException
     */
    public void testSimilarMovieSameScores() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(4, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 2, 1));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(2, 3, 5));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 1));
        assertEquals(1, it.similarMovie(2));
    }


    // ----------------------------------------------------------
    /**
     * test similarMovie for non-existent end column
     *
     * @throws IOException
     */
    public void testSimilarMovieVeryLastCol() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(4, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 2, 1));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(2, 3, 5));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 1));
        assertEquals(-1, it.similarMovie(5));
    }


    // ----------------------------------------------------------
    /**
     * test similarMovie when movies shares no reviewers
     *
     * @throws IOException
     */
    public void testSimilarMovieNoSharedReviewers() throws IOException {
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(4, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(2, 3, 5));
        assertEquals(-1, it.similarMovie(2));
    }


    // ----------------------------------------------------------
    /**
     * tests deleteMovie for middle column
     *
     * @throws IOException
     */
    public void testDeleteMiddleColumn() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteMovie(3));
        assertNull(it.listMovie(3));
    }


    // ----------------------------------------------------------
    /**
     * tests deleteMovie for first column
     *
     * @throws IOException
     */
    public void testDeleteFirstColumn() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteMovie(1));
        assertNull(it.listMovie(1));
    }


    // ----------------------------------------------------------
    /**
     * tests deleteMovie for deleting all columns
     *
     * @throws IOException
     */
    public void testDeleteAllCol() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteMovie(1));
        assertTrue(it.deleteMovie(2));
        assertTrue(it.deleteMovie(3));
        assertTrue(it.deleteMovie(4));
        assertNull(it.listMovie(1));
        assertNull(it.listMovie(2));
        assertNull(it.listMovie(3));
        assertNull(it.listMovie(4));
    }


    // ----------------------------------------------------------
    /**
     * tests deleteReviewer for middle row
     *
     * @throws IOException
     */
    public void testDeleteMiddleRow() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteReviewer(3));
        assertNull(it.listReviewer(3));
        assertTrue(it.addReview(3, 1, 7));
        assertTrue(it.deleteReviewer(3));
    }


    // ----------------------------------------------------------
    /**
     * tests deleteReviewer for firest row
     *
     * @throws IOException
     */
    public void testDeleteFirstRow() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteReviewer(1));
        assertNull(it.listReviewer(1));
    }


    // ----------------------------------------------------------
    /**
     * mutation coverage
     */
    public void testRemoveRowMutationCoverage() {
        // Case 1: Empty matrix -> curr == null triggers return false
        assertFalse(it.deleteReviewer(1));
        // Case 2: Row does not match -> curr.row != row triggers return false
        it.addReview(2, 2, 10); // add row 2, col 2
        assertFalse(it.deleteReviewer(1)); // row 1 doesn't exist, curr.row !=
                                           // row
        // Case 3: Row matches -> proceed to unlink
        it.addReview(2, 3, 20); // add extra node in row 2, col 3
        assertTrue(it.deleteReviewer(2)); // removes row 2 fully
        // Case 4: Multiple rows -> loop through while(curr.row < row)
        it.addReview(1, 1, 5);
        it.addReview(3, 3, 5);
        assertTrue(it.deleteReviewer(3)); // loop will run for row 1, then match
                                          // row 3
        // Case 5: colHead loop where colHead.col < rNode.col is true
        it.addReview(4, 2, 10); // colHead.col < rNode.col should advance
        it.addReview(4, 4, 20); // another col to check colHead skipping
        assertTrue(it.deleteReviewer(4)); // forces inner loops to run fully
        // Case 6: cCurr row mismatch (cCurr.row != row)
        it.addReview(5, 5, 10);
        it.addReview(6, 5, 10); // two rows share same column
        assertTrue(it.deleteReviewer(6)); // leaves cCurr.row != row in first
                                          // pass
    }


    // ----------------------------------------------------------
    /**
     * delete sec row
     *
     * @throws IOException
     */
    public void testDeleteSecRow() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteReviewer(2));
        assertNull(it.listReviewer(2));
    }


    // ----------------------------------------------------------
    /**
     * delete first row
     *
     * @throws IOException
     */
    public void deleteFirstRow() throws IOException {
        assertTrue(it.addReview(1, 1, 7));
        // assertTrue(it.addReview(2, 1, 7));
        assertTrue(it.addReview(1, 2, 7));
        assertTrue(it.addReview(1, 1, 9));
        // inserting value in new row and new column - sixth node
        assertTrue(it.addReview(3, 3, 7));
        // deleting existing column - last column so that pointer goes down to
        // null
        assertTrue(it.deleteReviewer(1));
    }


    // ----------------------------------------------------------
    /**
     * tests deleteReviewer when all rows are deleted
     *
     * @throws IOException
     */
    public void testDeleteAllRows() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertTrue(it.deleteReviewer(1));
        assertTrue(it.deleteReviewer(2));
        assertTrue(it.deleteReviewer(3));
        assertTrue(it.deleteReviewer(4));
        assertNull(it.listReviewer(1));
        assertNull(it.listReviewer(2));
        assertNull(it.listReviewer(3));
        assertNull(it.listReviewer(4));
    }


    // ----------------------------------------------------------
    /**
     * delete false row
     *
     * @throws IOException
     */
    public void testDeleteRowFalse() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertFalse(it.deleteReviewer(5));
    }


    // ----------------------------------------------------------
    /**
     * delete first row false
     *
     * @throws IOException
     */
    public void testDeleteFirstRowFalse() throws IOException {
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertFalse(it.deleteReviewer(1));
    }


    // ----------------------------------------------------------
    /**
     * delete false mid row
     *
     * @throws IOException
     */
    public void testDeleteMiddleRowFalse() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertFalse(it.deleteReviewer(2));
    }


    // ----------------------------------------------------------
    /**
     * delete false col
     *
     * @throws IOException
     */
    public void testDeleteColFalse() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertFalse(it.deleteMovie(5));
    }


    // ----------------------------------------------------------
    /**
     * delete first col false
     *
     * @throws IOException
     */
    public void testDeleteFirstColFalse() throws IOException {
        assertTrue(it.addReview(1, 2, 2));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 2, 6));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(4, 2, 1));
        assertFalse(it.deleteMovie(1));
    }


    // ----------------------------------------------------------
    /**
     * delete column false
     *
     * @throws IOException
     */
    public void testDeleteMiddleColFalse() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(1, 4, 4));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(2, 4, 3));
        assertTrue(it.addReview(3, 4, 5));
        assertTrue(it.addReview(3, 1, 5));
        assertFalse(it.deleteMovie(2));
    }


    // ----------------------------------------------------------
    /**
     * deletes a node and asserts list row
     *
     * @throws IOException
     */
    public void testRefDeleteRowSpecial() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(2, 1, 1));

        assertTrue(it.deleteScore(2, 1));
        assertNull(it.listReviewer(2));
        assertNotNull(it.listReviewer(1));
        assertFuzzyEquals("1: (1, 1)", it.printRatings());

        assertTrue(it.deleteMovie(1));
        assertFuzzyEquals("", it.printRatings());
    }


    // ----------------------------------------------------------
    /**
     * deletes a row and asserts list columns
     *
     * @throws IOException
     */
    public void testRefDeleteRowsSpecial() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(1, 3, 1));

        assertTrue(it.deleteReviewer(1));
        assertNull(it.listMovie(1));
        assertNull(it.listMovie(2));
        assertNull(it.listMovie(3));

    }


    // ----------------------------------------------------------
    /**
     * deletes a column and asserts list rows and deletes columns and prints
     *
     * @throws IOException
     */
    public void testRefDeleteColsSpecial() throws IOException {
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 4, 1));

        assertTrue(it.deleteMovie(1));
        assertNotNull(it.listReviewer(1));
        assertNull(it.listReviewer(2));
        assertNotNull(it.listReviewer(3));
        assertEquals("2: 1", it.listMovie(2));
        assertTrue(it.deleteMovie(4));
        assertFuzzyEquals("1 2 1", it.printRatings());
    }


    // ----------------------------------------------------------
    /**
     * deletes a node and asserts list row and column
     *
     * @throws IOException
     */
    public void testRefDeleteColSpecial() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 1));

        assertTrue(it.deleteScore(1, 2));
        assertNull(it.listMovie(2));
        assertNotNull(it.listReviewer(1));
    }


    // ----------------------------------------------------------
    /**
     * finding similar movie when first reviewer reviewed only this
     *
     * @throws IOException
     */
    public void testRefSimilarMovieFirstReviewerSingleNode()
        throws IOException {
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(4, 3, 3));

        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(2, 2, 1));
        assertTrue(it.addReview(2, 4, 3));

        assertTrue(it.addReview(3, 2, 2));
        assertTrue(it.addReview(3, 4, 3));

        assertEquals(4, it.similarMovie(3));
    }


    // ----------------------------------------------------------
    /**
     * finding similar movie when first and second reviewer reviewed only this
     *
     * @throws IOException
     */
    public void testRefSimilarMovieFirstSecondReviewerSingleNode()
        throws IOException {
        assertTrue(it.addReview(1, 3, 3));
        assertTrue(it.addReview(2, 3, 3));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(4, 3, 3));

        assertTrue(it.addReview(3, 2, 2));
        assertTrue(it.addReview(3, 4, 3));

        assertEquals(4, it.similarMovie(3));
    }


    // ----------------------------------------------------------
    /**
     * finding similar reviewer with same scores
     *
     * @throws IOException
     */
    public void testSimilarReviewerArithmeticSecondMember() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(1, 3, 1));
        assertTrue(it.addReview(1, 4, 1));

        assertTrue(it.addReview(2, 1, 2));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 5));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(4, 1, 1));
        assertEquals(4, it.similarReviewer(1));
    }


    // ----------------------------------------------------------
    /**
     * test add review
     *
     * @throws IOException
     */
    public void testRefAddReviewSpecial() throws IOException {
        assertTrue(it.addReview(3, 4, 1));
        assertTrue(it.addReview(2, 2, 1));
        assertTrue(it.addReview(2, 4, 1));
    }


    // ----------------------------------------------------------
    /**
     * delete columns one by one in different order and assert rows and print
     * ratings
     *
     * @throws IOException
     */
    public void testRefDeleteManyCols() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(1, 3, 1));
        assertTrue(it.addReview(1, 4, 1));

        assertTrue(it.addReview(2, 1, 2));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 5));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(4, 1, 1));

        assertTrue(it.deleteMovie(3));
        assertFuzzyEquals("1 1 1 2 1 4 1\n" + "2 1 2 2 2\n" + "3 1 1 2 1\n"
            + "4 1 1", it.printRatings());
        assertTrue(it.deleteMovie(2));
        assertFuzzyEquals("1 1 1 4 1\n" + "2 1 2\n" + "3 1 1\n" + "4 1 1", it
            .printRatings());
        assertTrue(it.deleteMovie(1));
        assertNull(it.listReviewer(4));
        assertNull(it.listReviewer(3));
        assertNull(it.listReviewer(2));
        assertFuzzyEquals("1 4 1", it.printRatings());
        it.deleteScore(1, 4);
        assertTrue(it.addReview(1, 4, 4));
    }


    // ----------------------------------------------------------
    /**
     * delete rows one by one in different order and assert columns and print
     * ratings
     *
     * @throws IOException
     */
    public void testRefDeleteManyRows() throws IOException {
        assertTrue(it.addReview(1, 1, 1));
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(1, 3, 1));
        assertTrue(it.addReview(1, 4, 1));

        assertTrue(it.addReview(2, 1, 2));
        assertTrue(it.addReview(2, 2, 2));
        assertTrue(it.addReview(2, 3, 5));
        assertTrue(it.addReview(3, 1, 1));
        assertTrue(it.addReview(3, 2, 1));
        assertTrue(it.addReview(3, 3, 3));
        assertTrue(it.addReview(4, 1, 1));

        assertTrue(it.deleteReviewer(3));
        assertFuzzyEquals("1 1 1 2 1 3 1 4 1\n" + "2 1 2 2 2 3 5\n" + "4 1 1",
            it.printRatings());
        assertTrue(it.deleteReviewer(2));
        assertFuzzyEquals("1 1 1 2 1 3 1 4 1\n" + "4 1 1", it.printRatings());
        assertTrue(it.deleteReviewer(1));
        assertNull(it.listMovie(4));
        assertNull(it.listMovie(3));
        assertNull(it.listMovie(2));
        assertFuzzyEquals("4 1 1", it.printRatings());
        it.deleteScore(1, 4);
        assertTrue(it.addReview(1, 4, 4));
    }


    // ----------------------------------------------------------
    /**
     * list columns
     *
     * @throws IOException
     */
    public void testRefListColsSpecial() throws IOException {
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 4, 1));

        assertTrue(it.addReview(1, 3, 2));
        assertTrue(it.addReview(2, 4, 2));
        assertTrue(it.addReview(3, 1, 3));
        assertEquals("4: 2 1", it.listMovie(4));
        assertTrue(it.deleteMovie(4));
        assertFuzzyEquals("1 2 1 3 2\n" + "2 1 1\n" + "3 1 3", it
            .printRatings());
    }


    // ----------------------------------------------------------
    /**
     * list rows
     *
     * @throws IOException
     */
    public void testRefListRowsSpecial() throws IOException {
        assertTrue(it.addReview(1, 2, 1));
        assertTrue(it.addReview(2, 1, 1));
        assertTrue(it.addReview(3, 4, 1));

        assertTrue(it.addReview(1, 3, 2));
        assertTrue(it.addReview(2, 4, 2));
        assertTrue(it.addReview(3, 1, 3));
        assertEquals("3: 3 1", it.listReviewer(3));
        assertTrue(it.deleteReviewer(3));
        assertFuzzyEquals("1 2 1 3 2\n" + "2 1 1 4 2", it.printRatings());
    }
}
