public class Main {

    static void main(String[] args) {

        Notificador email = new EmailNotificador();
        Notificador sms = new SmsNotificador();
        Notificador whatsapp = new WhatsappNotificador();

        UsuarioService usuario1 = new UsuarioService(email);
        UsuarioService usuario2 = new UsuarioService(sms);
        UsuarioService usuario3 = new UsuarioService(whatsapp);

        usuario1.registrar("João");

        System.out.println();

        usuario2.registrar("Pedro");

        System.out.println();

        usuario3.registrar("Maria");

    }
}
