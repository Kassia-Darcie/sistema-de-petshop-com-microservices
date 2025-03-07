package com.gft.desafio_microservice.ms_notificacao.rabbitmq;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gft.desafio_microservice.ms_notificacao.dto.DadosAgendamento;
import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
@Slf4j
public class AppointmentCreatedConsumer {
    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private Configuration freemarkerConfig;

    @RabbitListener(queues = "appointment.created")
    public void sendEmail(@Payload String dadosAgendamento) {
        ObjectMapper mapper = new ObjectMapper();


        try {
            DadosAgendamento dados = mapper.readValue(dadosAgendamento, DadosAgendamento.class);
            String content = generateEmailContent(dados);
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true); // true indica que é multipart
            String subject = dados.status().equals("PENDENTE") ? String.format("Parabéns você ganhou um %s grátis!!", dados.cuidados().getFirst()) : "Agendamento confirmado!";
            helper.setTo(dados.emailTutor());
            helper.setSubject(subject);
            helper.setText(content, true); // O segundo parâmetro indica que o conteúdo é HTML

            mailSender.send(message);

            log.info("Email enviado para: {}", dados.emailTutor());
        } catch (Exception e) {
            log.error("Erro ao enviar email: {}", e.getMessage());
        }
    }

    private String generateEmailContent(DadosAgendamento dados) {
        try {
            String cuidados = String.join(", ", dados.cuidados());
            Map<String, Object> model = new HashMap<>();
            model.put("id", dados.id());
            model.put("nomePet", dados.nomePet());
            model.put("nomeTutor", dados.nomeTutor());
            model.put("dataAgendamento", dados.dataAgendamento());
            model.put("horarioAgendamento", dados.horarioAgendamento());
            model.put("cuidados", cuidados.toLowerCase());

            String templateFile;
            if (Objects.equals(dados.status(), "PENDENTE")) {
                templateFile = "agendamentoAutomatico.ftl";
            } else {
                templateFile = "agendamentoManual.ftl";
            }

            Template template = freemarkerConfig.getTemplate(templateFile);
            return FreeMarkerTemplateUtils.processTemplateIntoString(template, model);
        } catch (Exception e) {
            log.error("Erro ao gerar conteúdo do email: {}", e.getMessage());
            return "";
        }
    }

}
