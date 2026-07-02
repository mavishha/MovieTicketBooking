package com.example.jms;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import com.example.model.BookingNotification;

@Component
public class BookingNotificationListenerJms {

    @JmsListener(destination = "bookingNotificationQueue")
    public void receiveNotification(BookingNotification notification) {

        System.out.println("📩 JMS Message Received");
        System.out.println("Booking ID: " + notification.getBookingId());
        System.out.println("User Email: " + notification.getBookingUserEmail());
        System.out.println("Seats: " + notification.getSeatNumber());

        // Here you send:
        // ✅ Email
        // ✅ SMS
        // ✅ WhatsApp
    }
}