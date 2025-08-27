package ads.bei.sioterino.mensagens.repositories;

import ads.bei.sioterino.mensagens.models.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MensagemRepository extends JpaRepository<Mensagem, Long> {}
