package tn.mybiat.notify;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SmsService {
    public SmsService(@Value("${twilio.accountSid}") String sid,
                      @Value("${twilio.authToken}") String token) {
        Twilio.init(sid, token);
    }
    @Value("${twilio.from}") String from;

    public String send(String to, String body){
        return Message.creator(new com.twilio.type.PhoneNumber(to),
                new com.twilio.type.PhoneNumber(from),
                body).create().getSid();
    }
}
