package fr.simplon.domedespuys.event_listener;

import fr.simplon.domedespuys.entity.ISlugger;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class SluggerEventListener implements
        PreUpdateEventListener,
        PreInsertEventListener
{

    private Slugger slugger;

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        return handleSlug(event.getEntity());
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        return handleSlug(event.getEntity());
    }

    private boolean handleSlug(Object object) {
        if (object instanceof ISlugger entity) {
            entity.setSlug(slugger.slugify(entity.getFields()));
        }
        return false;
    }

}
