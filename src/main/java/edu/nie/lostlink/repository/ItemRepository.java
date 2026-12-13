package edu.nie.lostlink.repository;
import edu.nie.lostlink.model.LostItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ItemRepository extends JpaRepository<LostItem,Long> {
    List<LostItem> findByStatusOrderByCreatedAtDesc(String status);
    List<LostItem> findAllByOrderByCreatedAtDesc();
}
