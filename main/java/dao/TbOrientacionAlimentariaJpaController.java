/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dao.exceptions.NonexistentEntityException;
import dao.exceptions.PreexistingEntityException;
import dao.exceptions.RollbackFailureException;
import entidades.TbOrientacionAlimentaria;
import entidades.TbOrientacionAlimentariaPK;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.UserTransaction;
import java.util.List;

/**
 *
 * @author dioni
 */
@Stateless
public class TbOrientacionAlimentariaJpaController implements Serializable {
    
    public TbOrientacionAlimentariaJpaController(){

    this.emf = (jakarta.persistence.EntityManagerFactory) Persistence.createEntityManagerFactory("my_persistence_unit");
    }
    public TbOrientacionAlimentariaJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(TbOrientacionAlimentaria tbOrientacionAlimentaria) throws PreexistingEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            em.persist(tbOrientacionAlimentaria);
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            if (findTbOrientacionAlimentaria(new TbOrientacionAlimentariaPK(tbOrientacionAlimentaria.getIdOrientacionAlimentaria(), tbOrientacionAlimentaria.getLocale())) != null) {
                throw new PreexistingEntityException("TbOrientacionAlimentaria " + tbOrientacionAlimentaria + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(TbOrientacionAlimentaria tbOrientacionAlimentaria) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            tbOrientacionAlimentaria = em.merge(tbOrientacionAlimentaria);
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                TbOrientacionAlimentariaPK id = new TbOrientacionAlimentariaPK(tbOrientacionAlimentaria.getIdOrientacionAlimentaria(), tbOrientacionAlimentaria.getLocale());
                if (findTbOrientacionAlimentaria(id) == null) {
                    throw new NonexistentEntityException("The tbOrientacionAlimentaria with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(TbOrientacionAlimentariaPK id) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            TbOrientacionAlimentaria tbOrientacionAlimentaria;
            try {
                tbOrientacionAlimentaria = em.getReference(TbOrientacionAlimentaria.class, id);
                tbOrientacionAlimentaria.getIdOrientacionAlimentaria();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The tbOrientacionAlimentaria with id " + id + " no longer exists.", enfe);
            }
            em.remove(tbOrientacionAlimentaria);
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<TbOrientacionAlimentaria> findTbOrientacionAlimentariaEntities() {
        return findTbOrientacionAlimentariaEntities(true, -1, -1);
    }

    public List<TbOrientacionAlimentaria> findTbOrientacionAlimentariaEntities(int maxResults, int firstResult) {
        return findTbOrientacionAlimentariaEntities(false, maxResults, firstResult);
    }

    private List<TbOrientacionAlimentaria> findTbOrientacionAlimentariaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(TbOrientacionAlimentaria.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public TbOrientacionAlimentaria findTbOrientacionAlimentaria(TbOrientacionAlimentariaPK id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(TbOrientacionAlimentaria.class, id);
        } finally {
            em.close();
        }
    }

    public int getTbOrientacionAlimentariaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<TbOrientacionAlimentaria> rt = cq.from(TbOrientacionAlimentaria.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public List<TbOrientacionAlimentaria> findTbOrientacionAlimentariaByLocale(String locale) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<TbOrientacionAlimentaria> query = em.createQuery(
                    "SELECT t FROM TbOrientacionAlimentaria t WHERE t.locale = :locale ORDER BY t.descOrientacionAlimentaria",
                    TbOrientacionAlimentaria.class
            );
            query.setParameter("locale", locale);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<TbOrientacionAlimentaria> findTbOrientacionAlimentariaEntitiesByLocale(String locale) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<TbOrientacionAlimentaria> query = em.createQuery(
                    "SELECT t FROM TbOrientacionAlimentaria t WHERE t.locale = :locale ORDER BY t.idOrientacionAlimentaria",
                    TbOrientacionAlimentaria.class
            );
            query.setParameter("locale", locale);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public TbOrientacionAlimentaria findTbOrientacionAlimentariaByIdOrientacionAlimentariaAndLocale(Integer idOrientacionAlimentaria, String locale) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<TbOrientacionAlimentaria> query = em.createQuery(
                    "SELECT t FROM TbOrientacionAlimentaria t WHERE t.idOrientacionAlimentaria = :idOrientacionAlimentaria AND t.locale = :locale",
                    TbOrientacionAlimentaria.class
            );
            query.setParameter("idOrientacionAlimentaria", idOrientacionAlimentaria);
            query.setParameter("locale", locale);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

}
