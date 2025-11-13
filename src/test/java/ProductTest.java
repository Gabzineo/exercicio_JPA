import br.com.gabzineos.DAO.IProdutoDAO;
import br.com.gabzineos.DAO.ProdutoDAO;
import br.com.gabzineos.domain.Produto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class ProductTest {

    private IProdutoDAO produtoDAO;

    public ProductTest(){
        produtoDAO = new ProdutoDAO();
    }

    @Test
    public void cadastrarProduct(){
        Produto prod = new Produto();
        prod.setNameProduct("SABÃO");
        prod.setEstoqueProduct(40);
        prod.setDescproduct("SABÃO DE ALTA QUALIDADE REMOVE A SUJEIRA DAS MAIS DIFICIES PARTES");

        prod = produtoDAO.cadastrar(prod);

        assertNotNull(prod);
        assertNotNull(prod.getIdProduct());
    }
}
