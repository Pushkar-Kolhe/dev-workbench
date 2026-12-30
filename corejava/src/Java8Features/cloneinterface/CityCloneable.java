package Java8Features.cloneinterface;

public class CityCloneable {
    String name;

    CityCloneable(String name) {
        this.name = name;
    }
}

class Person implements Cloneable {
    //Cloneable object class madhun nhi java.lang package madhun al ahe
    // we are telling java to make the copy
    String personName;
    CityCloneable city; //inner object

    //CityCloneable is used becoz string is immutable
// personName and city is an inner object
    Person(String personName, CityCloneable city) {
        this.personName = personName;
        this.city = city;

    }

    //SHALLOW COPY (shares the same City object)
    Person shalloCopy() throws CloneNotSupportedException {
        return (Person) super.clone();
    }

    Person deepCopy() throws CloneNotSupportedException {
        Person copy = (Person) super.clone();
        copy.city = new CityCloneable(this.city.name);//new obj is created using keyword new
        return copy;
    }


    public static void main(String[] args) throws CloneNotSupportedException {
        CityCloneable c1 = new CityCloneable("Pune");
        Person p1 = new Person("Rahul", c1);
        Person p2 = p1.shalloCopy();
        p2.city.name ="Mumbai";
        System.out.println(p1.city.name);
        Person p3 = p1.deepCopy();
        p3.city.name = "Delhi";
        System.out.println(p1.city.name);

    }
}