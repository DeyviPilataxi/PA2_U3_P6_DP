package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.infraestructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    private MailRepositoryImpl mailRepositoryImpl;

    public void guardar(Mail mail) {

        mail.persist();
    }

    public Mail buscarPorId(Integer id) {

        return Mail.findById(id);

    }

}
