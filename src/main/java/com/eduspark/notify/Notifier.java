package com.eduspark.notify;

import com.eduspark.model.Student;

/** [OOP: Interface + Polymorphism] one contract, many channels (Future Scope: SMS / Email alerts). */
public interface Notifier {
    String channel();
    String addressOf(Student student);
    void send(String to, String message);
}
