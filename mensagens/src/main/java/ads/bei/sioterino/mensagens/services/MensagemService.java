package ads.bei.sioterino.mensagens.services;

import ads.bei.sioterino.mensagens.models.Mensagem;
import ads.bei.sioterino.mensagens.repositories.MensagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MensagemService {

    @Autowired
    private MensagemRepository repo;

    public Long save(String chave, String mensagem) {
        Mensagem msg = new Mensagem();
        msg.setChave(chave);
        msg.setMessage(mensagem);

        repo.save(msg);
        return msg.getId();
    }

    public List<Mensagem> getNewestMessagesByChave(String chave) {

        Mensagem msg = new Mensagem();
        msg.setChave(chave);
        Example<Mensagem> exemplo = Example.of(msg);

        List<Mensagem> list = repo.findAll(exemplo);
        return list.isEmpty() ? null : list;
    }

    public void clear() {
        repo.deleteAll();
    }

}
