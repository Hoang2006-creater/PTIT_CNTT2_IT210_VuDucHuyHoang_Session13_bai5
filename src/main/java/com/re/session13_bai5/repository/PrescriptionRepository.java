package com.re.session13_bai5.repository;

import com.re.session13_bai5.model.Prescription;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PrescriptionRepository {
    @Autowired
    private SessionFactory sessionFactory;
    public List<Prescription> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Prescription", Prescription.class).list();
        }
    }
    public void save(Prescription prescription) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(prescription);
            tx.commit();
        }
    }
    public List<Prescription> findByPatientCode(String patientCode) {
        try (Session session = sessionFactory.openSession()) {
            Query<Prescription> query = session.createQuery(
                    "FROM Prescription p WHERE p.patientCode = :code",
                    Prescription.class
            );
            query.setParameter("code", patientCode);
            return query.list();
        }
    }
}
