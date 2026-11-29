package br.com.circulo.controller;

import br.com.circulo.model.Categoria;
import br.com.circulo.model.Publicacao;
import br.com.circulo.service.PublicacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/publicacoes")
public class PublicacaoController {

    private final PublicacaoService service;

    public PublicacaoController(PublicacaoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Publicacao>> listar(@RequestParam(required = false) String titulo,
                                                   @RequestParam(required = false) Categoria categoria,
                                                   @RequestParam(defaultValue = "dataPublicacao") String sort,
                                                   @RequestParam(defaultValue = "desc") String direction) {

        List<Publicacao> publicacoes = (titulo != null && !titulo.isBlank())
                ? service.pesquisarPorTitulo(titulo)
                : service.listarTodas();

        if (categoria != null) {
            publicacoes = publicacoes.stream()
                    .filter(p -> p.getCategoria() == categoria)
                    .collect(Collectors.toList());
        }

        publicacoes = ordenar(publicacoes, sort, direction);

        return ResponseEntity.ok(publicacoes);
    }

    private List<Publicacao> ordenar(List<Publicacao> publicacoes, String sort, String direction) {
        Comparator<Publicacao> comparador;
        if ("titulo".equals(sort)) {
            comparador = Comparator.comparing(Publicacao::getTitulo, String.CASE_INSENSITIVE_ORDER);
        } else {
            comparador = Comparator.comparing(Publicacao::getDataPublicacao,
                    Comparator.nullsLast(Comparator.naturalOrder()));
        }
        if (!"asc".equals(direction)) {
            comparador = comparador.reversed();
        }
        return publicacoes.stream().sorted(comparador).collect(Collectors.toList());
    }
}