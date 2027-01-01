import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SharedStateTest {
	private int sharedValue=0;
	
	@Test
	void testA() {
		sharedValue=10;
		assertEquals(10,sharedValue);
	}
	@Test
	void testB() {
		assertEquals(10,sharedValue);
	}
}
