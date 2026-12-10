package school.sptech.persistencia;

import org.springframework.jdbc.core.JdbcTemplate;

public class ProdutoBanco {

    private final JdbcTemplate jdbcTemplate;

    public ProdutoBanco(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /* Implemente a interface ProdutoPersistencia e escreva os métodos abaixo */
}
