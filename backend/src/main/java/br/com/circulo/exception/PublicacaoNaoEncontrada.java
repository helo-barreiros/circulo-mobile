package br.com.circulo.exception;

public class PublicacaoNaoEncontrada extends RuntimeException {

    public PublicacaoNaoEncontradaException(Long id) {
        super("Publicação não encontrada com id: " + id);
    }
}