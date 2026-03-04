/** Clasa pentru acces la date (repository JPA pentru entitatea Carte)
 * @author Sultzer Roxana-Maria
 * @version 08 Ianuarie 2026
 */
package acs.upb.biblioteca_personala.repository;

import acs.upb.biblioteca_personala.model.Carte;
import acs.upb.biblioteca_personala.model.StatusCarte;
import acs.upb.biblioteca_personala.model.StadiuLectura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CarteRepository extends JpaRepository<Carte, Long> {

    List<Carte> findByTitluContainingIgnoreCaseOrAutorContainingIgnoreCase(String titlu, String autor);
    List<Carte> findByStatus(StatusCarte status);
    List<Carte> findByStadiuLectura(StadiuLectura stadiuLectura);
}
