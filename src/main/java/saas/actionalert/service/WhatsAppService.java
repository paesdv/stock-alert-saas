package saas.actionalert.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.stereotype.Service;

@Service
public class WhatsAppService {

    // Lendo das Variáveis de Ambiente do Sistema
    public static final String ACCOUNT_SID = System.getenv("TWILIO_SID");
    public static final String AUTH_TOKEN = System.getenv("TWILIO_TOKEN");
    public static final String FROM_WHATSAPP = "whatsapp:+14155238886";

    public void enviarNotificacao(String paraNumero, String acao, String preco) {
        // Inicializa a Twilio com as credenciais protegidas
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

        String corpoMensagem = String.format(
                "🚨 *ActionAlert:* Hora de agir! A ação %s atingiu o preço alvo de R$ %s.",
                acao, preco
        );

        Message.creator(
                        new PhoneNumber("whatsapp:" + paraNumero),
                        new PhoneNumber(FROM_WHATSAPP),
                        corpoMensagem)
                .create();

        System.out.println("WhatsApp enviado com sucesso para: " + paraNumero);
    }
}