package app;

public class Calculator {
	public  int add(int i, int j) {
		return i +j;
	}
	public  int subtract(int i, int j) {
		return i -j;

}
	public int Divide(int i, int j) {
		if(j==0) {
			throw new IllegalArgumentException("j cannot be 0");
		}
		return i/j;
	}
}
