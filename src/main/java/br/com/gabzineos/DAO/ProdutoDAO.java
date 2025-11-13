package br.com.gabzineos.DAO;

import br.com.gabzineos.domain.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.RollbackException;

public class ProdutoDAO implements IProdutoDAO {
    @Override
    public Produto cadastrar(Produto prod) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("ExemploJPA");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(prod);
            entityManager.getTransaction().commit();
        } catch (RollbackException e) {
            System.err.println("Erro ao tentar realizar o commit: " + e.getMessage());
            e.printStackTrace();
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }

        return prod; // Retorna o objeto matricula persistido
    }
}
