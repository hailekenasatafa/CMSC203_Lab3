import junit.framework.TestCase;

public class GradeBookTester extends TestCase {
   private GradeBook g1;
   private GradeBook g2;

   protected void setUp() throws Exception {
      super.setUp();
      g1 = new GradeBook(5);
      g1.addScore(50.0);
      g1.addScore(75.0);
      
      g2 = new GradeBook(5);
      g2.addScore(90.0);
      g2.addScore(85.0);
      g2.addScore(60.0);
   }

   protected void tearDown() throws Exception {
      super.tearDown();
      g1 = null;
      g2 = null;
   }

   public void testAddScore() {
      assertTrue(g1.toString().equals("50.0 75.0 "));
      assertEquals(2, g1.getScoreSize());
      
      assertTrue(g2.toString().equals("90.0 85.0 60.0 "));
      assertEquals(3, g2.getScoreSize());
   }

   public void testSum() {
      assertEquals(125.0, g1.sum(), 0.0001);
      assertEquals(235.0, g2.sum(), 0.0001);
   }

   public void testMinimum() {
      assertEquals(50.0, g1.minimum(), 0.0001);
      assertEquals(60.0, g2.minimum(), 0.0001);
   }

   public void testFinalScore() {
      assertEquals(75.0, g1.finalScore(), 0.0001);
      assertEquals(175.0, g2.finalScore(), 0.0001);
   }

   public void testGetScoreSize() {
      assertEquals(2, g1.getScoreSize());
      assertEquals(3, g2.getScoreSize());
   }

   public void testToString() {
      assertEquals("50.0 75.0 ", g1.toString());
      assertEquals("90.0 85.0 60.0 ", g2.toString());
   }
}