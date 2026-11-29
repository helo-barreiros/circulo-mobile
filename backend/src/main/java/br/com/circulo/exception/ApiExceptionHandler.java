package br.com.circulo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class ApiExceptionHandler {

    // Erros de validação do @Valid 
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidacao(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(erro ->
                erros.putIfAbsent(erro.getField(), erro.getDefaultMessage())
        );
        return criarResposta(HttpStatus.BAD_REQUEST, "Existem campos inválidos.", erros);
    }

    // Publicação com id inexistente
    @ExceptionHandler(PublicacaoNaoEncontrada.class)
    public ResponseEntity<Object> handleNaoEncontrada(PublicacaoNaoEncontrada ex) {
        return criarResposta(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    // JSON mal formado ou valor inválido de enum
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleCorpoInvalido(HttpMessageNotReadableException ex) {
        return criarResposta(HttpStatus.BAD_REQUEST, "Os dados enviados são inválidos.", null);
    }

    // Parâmetro da URL com tipo errado
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Object> handleParametroInvalido(MethodArgumentTypeMismatchException ex) {
        return criarResposta(HttpStatus.BAD_REQUEST,
                "Valor inválido para o parâmetro '" + ex.getName() + "'.", null);
    }

    private ResponseEntity<Object> criarResposta(HttpStatus status, String mensagem, Map<String, String> erros) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("mensagem", mensagem);
        if (erros != null) {
            body.put("erros", erros);
        }
        return ResponseEntity.status(status).body(body);
    }
}