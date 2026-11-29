package br.com.circulo.controller;

import br.com.circulo.model.Categoria;
import br.com.circulo.model.Publicacao;
import br.com.circulo.service.PublicacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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


    @GetMapping("/{id}")
    public ResponseEntity<Publicacao> buscarPorId(@PathVariable Long id) { // pega o id da url
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Publicacao> cadastrar(@Valid @RequestBody Publicacao publicacao) {//converte o JSON que o app envia num objeto Publicacao
        publicacao.setId(null);
        Publicacao salva = service.salvar(publicacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Publicacao> atualizar(@PathVariable Long id,
                                                @Valid @RequestBody Publicacao publicacao) {
        return ResponseEntity.ok(service.atualizar(id, publicacao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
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