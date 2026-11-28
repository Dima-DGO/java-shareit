package ru.practicum.shareit.request;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRequestRepository extends JpaRepository<ItemRequest, Long> {

    List<ItemRequest> findByRequesterId(long requesterId, Sort sort);

    List<ItemRequest> findByRequesterIdNot(long requesterId, Sort sort);
}
