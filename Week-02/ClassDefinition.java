public class ClassDefinition {
        String marka;
        String model;
        int uretim;

        // Yapıcı
        public ClassDefinition(String marka, String model, int uretim) {
            this.marka = marka;
            this.model = model;
            this.uretim = uretim;
        }
    public static void main(String[] args){
        ClassDefinition otomobil1 = new ClassDefinition("Toyota", "Corolla", 2020);
        ClassDefinition otomobil2 = new ClassDefinition("Honda", "Civic", 2021);

        System.out.println("Otomobil 1: " + otomobil1.marka + " " + otomobil1.model + " (" + otomobil1.uretim + ")");
        System.out.println("Otomobil 2: " + otomobil2.marka + " " + otomobil2.model + " (" + otomobil2.uretim + ")");
    }

}
