package com.tuempresa.appventas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void enviarEmailVerificacion(String emailDestino, String nombreUsuario, String token) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setFrom(fromEmail);
            mensaje.setTo(emailDestino);
            mensaje.setSubject("✅ Verifica tu cuenta - Sistema de Ventas");

            //Link apunta al FRONTEND (localhost:3000)
            String cuerpoMensaje = String.format(
                    "Hola %s,\n\n" +
                            "¡Gracias por registrarte en nuestro Sistema de Ventas Multiempresa!\n\n" +
                            "Para completar tu registro, haz clic en el siguiente enlace:\n\n" +
                            "http://localhost:3000/verificar?token=%s\n\n" +
                            "⚠️ IMPORTANTE: Este enlace expirará en 15 minutos.\n\n" +
                            "Si no creaste esta cuenta, ignora este mensaje.\n\n" +
                            "Saludos,\n" +
                            "Equipo de Sistema de Ventas",
                    nombreUsuario,
                    token
            );

            mensaje.setText(cuerpoMensaje);
            mailSender.send(mensaje);

            System.out.println("Email enviado a: " + emailDestino);

        } catch (Exception e) {
            System.err.println("Error al enviar email: " + e.getMessage());
            throw new RuntimeException("No se pudo enviar el email de verificación");
        }
    }

    public void enviarEmailBienvenida(String emailDestino, String nombreUsuario) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setFrom(fromEmail);
            mensaje.setTo(emailDestino);
            mensaje.setSubject("🎉 ¡Cuenta verificada! - Sistema de Ventas");

            String cuerpoMensaje = String.format(
                    "Hola %s,\n\n" +
                            "¡Tu cuenta ha sido verificada exitosamente! ✅\n\n" +
                            "Ya puedes:\n" +
                            "• Iniciar sesión en la plataforma\n" +
                            "• Publicar tus productos\n" +
                            "• Gestionar tus ventas\n\n" +
                            "¡Bienvenido a nuestra comunidad!\n\n" +
                            "Saludos,\n" +
                            "Equipo Veyco",
                    nombreUsuario
            );

            mensaje.setText(cuerpoMensaje);
            mailSender.send(mensaje);

        } catch (Exception e) {
            System.err.println("No se pudo enviar email de bienvenida: " + e.getMessage());
        }
    }
}