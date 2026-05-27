class Student{
    private int id;
    public void setID(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }
    public static void main(String arg[])
    {
        Student s1=new Student();
        s1.setID(101);
        System.out.println("Student id:"+s1.getId());
    }
    }