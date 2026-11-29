package br.com.circulo.service;

import br.com.circulo.exception.PublicacaoNaoEncontrada;
import br.com.circulo.model.Publicacao;
import br.com.circulo.repository.PublicacaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PublicacaoService {

    private final PublicacaoRepository repository;

    public PublicacaoService(PublicacaoRepository repository) {
        this.repository = repository;
    }

    public List<Publicacao> listarTodas() {
        return repository.findAll();
    }

    public Publicacao buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new PublicacaoNaoEncontrada(id));
    }

    public Publicacao salvar(Publicacao publicacao) {
        if (publicacao.getId() == null) {
            publicacao.setDataPublicacao(LocalDateTime.now());
        }
        return repository.save(publicacao);
    }
    public Publicacao atualizar(Long id, Publicacao dados) {
        Publicacao publicacao = buscarPorId(id);

        publicacao.setTitulo(dados.getTitulo());
        publicacao.setAutora(dados.getAutora());
        publicacao.setAnonima(dados.getAnonima());
        publicacao.setCategoria(dados.getCategoria());
        publicacao.setStatus(dados.getStatus());
        publicacao.setConteudo(dados.getConteudo());
        publicacao.setTags(dados.getTags());

        return repository.save(publicacao);
    }

    public void excluir(Long id) {
        Publicacao publicacao = buscarPorId(id);
        repository.delete(publicacao);
    }

    public List<Publicacao> pesquisarPorTitulo(String titulo) {
        return repository.findByTituloContainingIgnoreCase(titulo);
    }

}