package com.sadevio.patterns.test.bridge;


import com.sadevio.patterns.bridge.EmailTextMessage;
import com.sadevio.patterns.bridge.SadevioSmsMessage;
import com.sadevio.patterns.bridge.SmsMessage;
import com.sadevio.patterns.bridge.TwilioSmsSending;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BridgePatternTest {

    @Test
    void testAccountCreation() {
         SadevioSmsMessage redCircle = new SmsMessage("", "" , new TwilioSmsSending());
         SadevioSmsMessage greenCircle = new SmsMessage("", "" , new EmailTextMessage());

         redCircle.send();
         greenCircle.send();
    }

}



