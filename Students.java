class Students{
private int roll_no;
private String name;
private String DoB;
private int contact_no;
private String email;

void setRoll_no(int roll_no){
this.roll_no=roll_no;
}

void setName(String name){
this.name=name;
}

void setDoB(String DoB){
this.DoB=DoB;
}

void setContact_no(int number){
this.contact_no=number;
}

void setEmail(String email){
this.email=email;
}

int getRoll_no(){
return this.roll_no;
}

String getName(){
return this.name;
}
String getDoB(){
return this.DoB;
}

int getContact_no(){
return this.contact_no;
}

String getEmail(){
return this.email;
}

Students(){
this.roll_no=1;
this.name="satwika";
this.DoB="16-08-2006";
this.contact_no=12345;
this.email="sathwia@1568";
}

Students(int roll_no, String name,String DoB,int contact_no,String email){
this.roll_no=roll_no;
this.name=name;
this.DoB=DoB;
this.contact_no=contact_no;
this.email=email;
}

public static void main(String[] args){
Students std1=new Students();
Students std2=new Students(2,"sai","16-08-2004",36742,"sai@13564");

System.out.println("obj_1 \n"+std1.roll_no+" "+std1.name+" "+std1.DoB+" "+std1.contact_no+" "+std1.email);

System.out.println("using getter");
System.out.println("obj_1 \n"+std2.getRoll_no()+" "+std2.getName()+" "+std2.getDoB()+" "+std2.getContact_no() +" " + std2.getEmail());
std1.setRoll_no(3);
std1.setName("siri");
std1.setDoB("16-08-2996");
std1.setContact_no(764763);
std1.setEmail("siri@16747");

System.out.println("using setter");
System.out.println(std1.getRoll_no()+" "+std1.getName()+" "+std1.getDoB() +" "+ std1.getContact_no() +" " + std1.getEmail());
}
}