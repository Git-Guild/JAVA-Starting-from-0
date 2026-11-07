// TODO: WAP to make an electricity bill that can be calculated and displayed and subisdy and cost per unit is given by units burned

class ElecBill{
    final private int units, id;
    final private String name;

    ElecBill(int id, int units, String name) {
        this.id = id;
        this.units = units;
        this.name = name;
    }

    int calc(){
        if (units <= 50) {
            return 0;
        } 
        else if (units <= 300) {
            return ((units - 50) * 3);
        } 
        else if (units <= 500) {
            return ((units - 75) * 5);
        } 
        else {
            return ((units - 100) * 7);
        }
    }

    void display(){
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Units: " + units);
        System.out.println("Cost: " + calc());
    }
}


void main(){
    ElecBill b = new ElecBill(456, 400, "Yuvraj");

    b.display();
}