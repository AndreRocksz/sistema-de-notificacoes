public class WhatsappNotificador implements Notificador {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Mensagem enviada pelo Whatsapp: " + mensagem);
    }

}
