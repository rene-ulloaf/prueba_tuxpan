package cl.tuxpan.pruebaingreso.repositories;

import cl.tuxpan.pruebaingreso.models.ApuestaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.List;

public interface ApuestaRepository extends JpaRepository<ApuestaModel, Integer> {
    @Query(value = "select p from ApuestaModel p where p.item.id = ?1 order by p.amount DESC LIMIT 1", nativeQuery = true)
    Optional<ApuestaModel> findMaxBidFast(@Param("itemId") Integer itemId);
    //Optional<ApuestaModel> findMaxBid(Integer id);
    @Query("SELECT a FROM ApuestaModel a WHERE a.item.id = :itemId ORDER BY a.amount DESC")
    Optional<ApuestaModel> findMaxBid(@Param("itemId") Integer itemId);
    List<ApuestaModel> findByUsuarioId(Integer usuarioId);
    @Query(value = "SELECT a.* FROM subasta_apuesta a Join subasta_usuario u On a.apuesta_usuario_id = u.usuario_id Where u.usuario_nombre !~ '^[a-zA-Z0-9]+$'", nativeQuery = true)
    List<ApuestaModel> findItemCorrupto();
}
