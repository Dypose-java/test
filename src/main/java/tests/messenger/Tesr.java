package tests.messenger;

import lombok.ToString;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

public class Tesr {
    public static void main(String[] args) {
        EmailMessage emailMessage = new EmailMessage("textEmail", "address");
        SmsMessage smsMessage = new SmsMessage("text", "phone");
        final var messenger = new Messenger<>(new EmailMessage("email", "email"));
        messenger.send();
        final var smsMessageMessenger = new Messenger<>(new SmsMessage("smsMessender", "sms"));
        smsMessageMessenger.send();

    }
}

// Класс сообщения
@ToString
class Message {
    private String text;

    String getText() {
        return text;
    }

    Message(String text) {
        this.text = text;
    }
}
interface Mes {

}

// класс сообщения по email
class EmailMessage extends Message implements Mes {

    private String address;  // адрес электронной почты

    String getAddress() {
        return address;
    }

    EmailMessage(String text, String address) {

        super(text);
        this.address = address;
    }
}

// класс сообщения по sms
class SmsMessage extends Message {

    private String number;  // номер телефона

    String getNumber() {
        return number;
    }

    SmsMessage(String text, String number) {
        super(text);
        this.number = number;
    }
}

class Messenger<T extends Message> {

    private T message;

    T getMessage() {
        return this.message;
    }

    Messenger(T message) {
        this.message = message;
    }

    void send() {
        System.out.println("Отправляется сообщение: " + this.message.getText());
    }
}
@ToString
class Users<T extends Message & Mes> {
    private T user1;
    private T user2;
    private T user3;

    public Users(T user1, T user2, T user3) {
        this.user1 = user1;
        this.user2 = user2;
        this.user3 = user3;
    }

}
class test{
    public static void main(String[] args) {
        AtomicReference<Map.Entry<String, String>> stringStringEntry;
    }
}
