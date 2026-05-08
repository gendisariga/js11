public class SingleLinkedList11 { 

    Node11 head, tail;

    boolean isEmpty() {
        return head == null;
    }

    void print() {
        if (isEmpty()) {
            System.out.println("Linked list kosong");
        } else {
            System.out.println("Isi Linked List:");
            Node11 temp = head;
            while (temp != null) {
                temp.data.tampilInformasi();
                temp = temp.next;
            }
        }
        System.out.println();
    }

    void addFirst(Mahasiswa11 input) {
        Node11 ndInput = new Node11(input, null);
        if (isEmpty()) {
            head = tail = ndInput;
        } else {
            ndInput.next = head;
            head = ndInput;
        }
    }

    void addLast(Mahasiswa11 input) {
        Node11 ndInput = new Node11(input, null);
        if (isEmpty()) {
            head = tail = ndInput;
        } else {
            tail.next = ndInput;
            tail = ndInput;
        }
    }

    void insertAfter(String key, Mahasiswa11 input) {
        Node11 temp = head;
        while (temp != null) {
            if (temp.data.nim.equals(key)) {
                Node11 ndInput = new Node11(input, temp.next);
                temp.next = ndInput;

                if (ndInput.next == null) {
                    tail = ndInput;
                }
                break;
            }
            
            temp = temp.next;
        }
    
    }
    void getData(int index) {
    Node11 temp = head;
    for (int i = 0; i < index; i++) {
        temp = temp.next;
    }

    System.out.println("data index " + index + " :");
    temp.data.tampilInformasi();
}
int indexOf(String nama) {
    Node11 temp = head;
    int index = 0;

    while (temp != null) {
        if (temp.data.nama.equals(nama)) {
            return index;
        }
        temp = temp.next;
        index++;
    }

    return -1;
}
void removeFirst() {
    if (isEmpty()) {
        System.out.println("Linked list kosong");
    } else if (head == tail) {
        head = tail = null;
    } else {
        head = head.next;
    }
}

void removeLast() {
    if (isEmpty()) {
        System.out.println("Linked list kosong");
    } else if (head == tail) {
        head = tail = null;
    } else {
        Node11 temp = head;
        while (temp.next != tail) {
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
    }
}
void remove(String key) {
    if (isEmpty()) {
        System.out.println("Linked list masih kosong, tidak dapat dihapus!");
    } else {
        Node11 temp = head;

        while (temp != null) {
            if (temp.data.nama.equalsIgnoreCase(key) && temp == head) {
                removeFirst();
                break;
            } else if (temp.next != null &&
                       temp.next.data.nama.equalsIgnoreCase(key)) {

                temp.next = temp.next.next;

                if (temp.next == null) {
                    tail = temp;
                }
                break;
            }

            temp = temp.next;
        }
    }
}
void removeAt(int index) {
    if (index == 0) {
        removeFirst();
    } else {
        Node11 temp = head;

        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;

        if (temp.next == null) {
            tail = temp;
        }
    }
}
}