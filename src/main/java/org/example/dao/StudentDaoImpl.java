
    package com.example.dao;

    import com.example.model.Student;
    import jakarta.persistence.*;

    import java.util.List;

    public class StudentDaoImpl implements GenericDao<Student, Long> {

        private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("hillel-persistence-unit");

        @Override
        public void save(Student entity) {
            EntityManager em = emf.createEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                em.persist(entity);
                tx.commit();
            } catch (RuntimeException ex) {
                if (tx.isActive()) tx.rollback();
                throw ex;
            } finally {
                em.close();
            }
        }

        @Override
        public Student findById(Long id) {
            EntityManager em = emf.createEntityManager();
            try {
                return em.find(Student.class, id);
            } finally {
                em.close();
            }
        }

        @Override
        public Student findByEmail(String email) {
            EntityManager em = emf.createEntityManager();
            try {
                TypedQuery<Student> q = em.createQuery("SELECT s FROM Student s WHERE s.email = :email", Student.class);
                q.setParameter("email", email);
                List<Student> list = q.getResultList();
                return list.isEmpty() ? null : list.get(0);
            } finally {
                em.close();
            }
        }

        @Override
        public List<Student> findAll() {
            EntityManager em = emf.createEntityManager();
            try {
                TypedQuery<Student> q = em.createQuery("SELECT s FROM Student s", Student.class);
                return q.getResultList();
            } finally {
                em.close();
            }
        }

        @Override
        public Student update(Student entity) {
            EntityManager em = emf.createEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                Student merged = em.merge(entity);
                tx.commit();
                return merged;
            } catch (RuntimeException ex) {
                if (tx.isActive()) tx.rollback();
                throw ex;
            } finally {
                em.close();
            }
        }

        @Override
        public boolean deleteById(Long id) {
            EntityManager em = emf.createEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                Student s = em.find(Student.class, id);
                if (s == null) {
                    tx.commit();
                    return false;
                }
                em.remove(s);
                tx.commit();
                return true;
            } catch (RuntimeException ex) {
                if (tx.isActive()) tx.rollback();
                throw ex;
            } finally {
                em.close();
            }
        }
    }