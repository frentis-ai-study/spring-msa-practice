package food.domain;

import food.domain.*;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

//<<< PoEAA / Repository
@RepositoryRestResource(
    collectionResourceRel = "deilveries",
    path = "deilveries"
)
public interface DeilveryRepository
    extends PagingAndSortingRepository<Deilvery, Long> {}
