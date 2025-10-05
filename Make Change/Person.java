public class Person  implements Cloneable{
    private String name;
    private int id;

    public Person(){
     this.name="unknown";
     this.id=0;
    }

    public Person(String name,int id){
        this.name=name;
        this.id=id;
    }
    public void Setname(String name){
        this.name=name;
    }
    public void Setid(int id){
        this.id=id;
    }
    public String getname(){
        return name;
    }
    public int getid(){
        return id;
    }
    public String toString(){
        return "Person name is "+name+" "+"id is"+id;
    }
        @Override
    public Person clone() throws CloneNotSupportedException {
            Person cloned=(Person)super.clone();
            return cloned ;// ✅ returns a Person object
        
    }

}