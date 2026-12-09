package fr.simplon.domedespuys.event_listener;


import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManagerFactory;
import lombok.AllArgsConstructor;
import org.hibernate.engine.spi.SessionFactoryImplementor;
import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class HibernateRegisterEventListener {

    private final EntityManagerFactory factory;

    private final SluggerEventListener sluggerEventListener;

    @PostConstruct
    private void init() {
        SessionFactoryImplementor sessionFactory =
                this.factory.unwrap(SessionFactoryImplementor.class);
        EventListenerRegistry registry =
                sessionFactory.getServiceRegistry().getService(EventListenerRegistry.class);
        assert registry != null;

        registry.getEventListenerGroup(EventType.PRE_INSERT).appendListener(sluggerEventListener);
        registry.getEventListenerGroup(EventType.PRE_UPDATE).appendListener(sluggerEventListener);
    }

}
