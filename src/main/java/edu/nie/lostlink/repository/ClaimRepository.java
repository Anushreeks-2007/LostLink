package edu.nie.lostlink.repository;
import edu.nie.lostlink.model.ClaimRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ClaimRepository extends JpaRepository<ClaimRequest,Long> {
    List<ClaimRequest> findAllByOrderByCreatedAtDesc();
    boolean existsByItemIdAndClaimantIdAndStatus(Long itemId, Long claimantId, String status);
}
