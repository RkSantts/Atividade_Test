import br.com.lanche.Usuario;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UsuarioTest {
    @Test
    public void testCadastrarUsuarioValido() {
        Usuario usuario = new Usuario();
        usuario.cadastrar("João Silva", 25, "teste@teste.com");
        Assertions.assertEquals("João Silva", usuario.getNome());
    }

    @Test
    public void testCadastrarUsuarioNomeInvalido() {
        Usuario usuario = new Usuario();
        usuario.cadastrar("", 25, "teste@teste.com");
        Assertions.assertEquals(null, usuario.getNome());
    }
    @Test
    public void testCadastrarUsuarioComEmailInvalido() {
        Usuario usuario = new Usuario();
        usuario.cadastrar("João Silva", 25, "email_sem_arroba_ponto");
        Assertions.assertNull(usuario.getNome());
    }

    @Test
    public void testCadastrarUsuarioMenorDeIdade() {
        Usuario usuario = new Usuario();
        usuario.cadastrar("João Silva", 15, "teste@teste.com");
        Assertions.assertNull(usuario.getNome());
    }

    @Test
    public void validarEmailValida() {
        Usuario usuario = new Usuario();
        Assertions.assertTrue(usuario.validarEmail("teste@teste.com.br"));
    }

    @Test
    public void validarEmailInvalido() {
        Usuario usuario = new Usuario();
        Assertions.assertFalse(usuario.validarEmail(null));
        Assertions.assertFalse(usuario.validarEmail("emailinvalido"));
        Assertions.assertFalse(usuario.validarEmail("@com"));
        Assertions.assertFalse(usuario.validarEmail(".com"));
    }

    @Test
    public void testNomeValidoNulo() {
        Usuario usuario = new Usuario();
        Assertions.assertFalse(usuario.nomeValido(null));
    }

    @Test
    public void validarIdade(){
        Usuario usuario = new Usuario();
        Assertions.assertTrue(usuario.isMaiorDeIdade(18));
        Assertions.assertFalse(usuario.isMaiorDeIdade(17));
        Assertions.assertTrue(usuario.isMaiorDeIdade(20));
    }

    @Test
    void testeGettersSetters() {
        Usuario u = new Usuario();

        u.setNome("Teste");
        Assertions.assertEquals("Teste", u.getNome());

        u.setIdade(30);
        Assertions.assertEquals(30, u.getIdade());

        u.setEmail("a@b.c");
        Assertions.assertEquals("a@b.c", u.getEmail());
    }
}
