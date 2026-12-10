package fr.simplon.domedespuys.service.interfaces.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICollection<T> {

    Page<T> getCollection(Pageable pageable);

}
