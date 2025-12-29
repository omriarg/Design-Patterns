//OFEK CASPI 208895367 & OMRI ARGAMAN 314772351

package acptTests;
import junit.framework.*;

public class AllTests {
    public static Test suite(){
        TestSuite suite= new TestSuite("ProjectManagement");
        suite.addTest( new TestSuite(SuggestedProjectTest.class));
        suite.addTest(new TestSuite(RegisterToProject.class));

        return suite;
    }


}
