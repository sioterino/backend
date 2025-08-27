package ads.bei.sioterino.mensagens.controllers;

import ads.bei.sioterino.mensagens.models.Mensagem;
import ads.bei.sioterino.mensagens.services.MensagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MensagemController {

    @Autowired
    private MensagemService service;

    @PostMapping("/mensageiro/publica/{chave}")
    public Long save(@PathVariable String chave, @RequestParam String mensagem) {
        return service.save(chave, mensagem);
    }

    @GetMapping("/mensageiro/acessa/{chave}")
    public List<Mensagem> find(@PathVariable String chave) {
        List<Mensagem> list = service.getNewestMessagesByChave(chave);
        service.clear();
        return list;
    }

}
