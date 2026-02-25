public class StudentMain {
	private int roll_no;
	private String name;
	
	
	
	 StudentMain(int roll_no, String name) {
		
		this.roll_no = roll_no;
		this.name = name;
	}
        StudentMain() {
		
		this.roll_no = 2;
		this.name = "sai";
	}
      


	     int getRoll_no() {
			return roll_no;
		}
		 void setRoll_no(int roll_no) {
			this.roll_no = roll_no;
		}
		 String getName() {
			return name;
		}
		 void setName(String name) {
			this.name = name;
		}
		
	    public static void main(String[] args) {
		StudentMain std1=new StudentMain();
		StudentMain std2=new StudentMain(1,"sathvii");
		System.out.println("direct access \n"+std1.roll_no+"  "+std1.name);
	    System.out.println("using getter");
	    System.out.println(std2.getRoll_no()+"  "+std2.getName());
	    std1.setRoll_no(3);
	    std1.setName("siri");
	    System.out.println(std1.getRoll_no()+" "+std1.getName());
	    
	}

}