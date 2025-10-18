package RestAssured.RestAssured;

public class SettersAndGettersMethod {
	
	private String message;
	
	public String getMessage() {
		
		return this.message;
		
	}
	
	public void setMessage(String message) {
		
		this.message = message;
		
	}
	
	public static void main(String args[]) {
		
		SettersAndGettersMethod ob = new SettersAndGettersMethod();
		ob.setMessage("Hello");
		String msg = ob.getMessage();
		System.out.println(msg);
		
	}

}


// To parse JSON object you need Jackson or GSON
// To parse xml one needs JAXB