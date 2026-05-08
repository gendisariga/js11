public class SLLMain {
    public static void main(String[] args) {
        SingleLinkedList11 sll = new SingleLinkedList11();

        Mahasiswa11 mhs1 = new Mahasiswa11("21212203", "Dirga", "4D", 3.6);
        Mahasiswa11 mhs2 = new Mahasiswa11("23212202", "Cintia", "3C", 3.5);
        Mahasiswa11 mhs3 = new Mahasiswa11("23212201", "Bimon", "2B", 3.8);
        Mahasiswa11 mhs4 = new Mahasiswa11("24212200", "Alvaro", "1A", 4.0);

        sll.addFirst(mhs1);
        sll.addLast(mhs4);
        sll.insertAfter("21212203", mhs2);
        sll.insertAfter("23212202", mhs3);

        sll.getData(1);

        sll.remove("Cintia");
sll.print();

sll.removeAt(1);
sll.print();
    }
}
