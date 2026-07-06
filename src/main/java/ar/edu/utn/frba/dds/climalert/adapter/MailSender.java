package ar.edu.utn.frba.dds.climalert.adapter;

public interface MailSender {
    // To son varios strings
    void enviar(String from, String[] to, String subject, String body);
}
