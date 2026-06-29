public class Details {

    String name;
    int age;
    String speciesType;

    public Details(String name, int age, String speciesType) {
        this.name = name;
        this.age = age;
        this.speciesType = speciesType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSpeciesType() {
        return speciesType;
    }

    public void setSpeciesType(String speciesType) {
        this.speciesType = speciesType;
    }

    @Override
    public String toString() {
        return "Details{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", speciesType='" + speciesType + '\'' +
                '}';
    }
}
