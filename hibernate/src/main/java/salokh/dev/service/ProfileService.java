package salokh.dev.service;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import salokh.dev.Profile;

@Service
public class ProfileService {
    private SessionFactory sessionFactory;

    public ProfileService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Profile saveProfile(Profile profile) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.persist(profile);
        session.getTransaction().commit();

        session.close();
        return profile;
    }
}
