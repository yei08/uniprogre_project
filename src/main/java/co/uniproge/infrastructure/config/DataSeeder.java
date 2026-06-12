package co.uniproge.infrastructure.config;

import co.uniproge.domain.model.EstadoProyecto;
import co.uniproge.domain.model.RolInvestigador;
import co.uniproge.infrastructure.adapter.out.persistence.entity.AvanceEntity;
import co.uniproge.infrastructure.adapter.out.persistence.entity.InvestigadorEntity;
import co.uniproge.infrastructure.adapter.out.persistence.entity.ProyectoEntity;
import co.uniproge.infrastructure.adapter.out.persistence.repository.AvanceJpaRepository;
import co.uniproge.infrastructure.adapter.out.persistence.repository.InvestigadorJpaRepository;
import co.uniproge.infrastructure.adapter.out.persistence.repository.ProyectoJpaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(DataSeeder.class);

    private final InvestigadorJpaRepository investigadorJpaRepository;
    private final ProyectoJpaRepository proyectoJpaRepository;
    private final AvanceJpaRepository avanceJpaRepository;

    public DataSeeder(InvestigadorJpaRepository investigadorJpaRepository,
                      ProyectoJpaRepository proyectoJpaRepository,
                      AvanceJpaRepository avanceJpaRepository) {
        this.investigadorJpaRepository = investigadorJpaRepository;
        this.proyectoJpaRepository = proyectoJpaRepository;
        this.avanceJpaRepository = avanceJpaRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (proyectoJpaRepository.count() > 0 || investigadorJpaRepository.count() > 0 || avanceJpaRepository.count() > 0) {
            LOGGER.info("Seed inicial omitido: ya existe data en la base de datos.");
            return;
        }

        InvestigadorEntity lider = new InvestigadorEntity();
        lider.setNombre("Ana Maria Torres");
        lider.setCedula("1001001001");
        lider.setCorreo("ana.torres@udc.edu.co");
        lider.setRol(RolInvestigador.LIDER);

        InvestigadorEntity coinvestigador = new InvestigadorEntity();
        coinvestigador.setNombre("Carlos Andres Perez");
        coinvestigador.setCedula("1001001002");
        coinvestigador.setCorreo("carlos.perez@udc.edu.co");
        coinvestigador.setRol(RolInvestigador.COINVESTIGADOR);

        InvestigadorEntity auxiliar = new InvestigadorEntity();
        auxiliar.setNombre("Luisa Fernanda Rojas");
        auxiliar.setCedula("1001001003");
        auxiliar.setCorreo("luisa.rojas@udc.edu.co");
        auxiliar.setRol(RolInvestigador.AUXILIAR);

        List<InvestigadorEntity> investigadores = investigadorJpaRepository.saveAll(List.of(lider, coinvestigador, auxiliar));

        ProyectoEntity proyectoIot = new ProyectoEntity();
        proyectoIot.setNombre("Monitoreo IoT de Calidad del Aire");
        proyectoIot.setDescripcion("Red de sensores para medicion de material particulado en campus universitario.");
        proyectoIot.setFechaInicio(LocalDate.now().minusMonths(3));
        proyectoIot.setFechaFinEstimada(LocalDate.now().plusMonths(6));
        proyectoIot.setEstado(EstadoProyecto.ACTIVO);
        proyectoIot.setActivo(true);
        proyectoIot.setInvestigadores(new LinkedHashSet<>(List.of(investigadores.get(0), investigadores.get(1))));

        ProyectoEntity proyectoMl = new ProyectoEntity();
        proyectoMl.setNombre("Analitica Predictiva para Desercion");
        proyectoMl.setDescripcion("Modelo de clasificacion para riesgo de desercion estudiantil.");
        proyectoMl.setFechaInicio(LocalDate.now().minusMonths(2));
        proyectoMl.setFechaFinEstimada(LocalDate.now().plusMonths(8));
        proyectoMl.setEstado(EstadoProyecto.EN_REVISION);
        proyectoMl.setActivo(true);
        proyectoMl.setInvestigadores(new LinkedHashSet<>(List.of(investigadores.get(0), investigadores.get(2))));

        List<ProyectoEntity> proyectos = proyectoJpaRepository.saveAll(List.of(proyectoIot, proyectoMl));

        AvanceEntity avanceIot1 = new AvanceEntity();
        avanceIot1.setProyecto(proyectos.get(0));
        avanceIot1.setDescripcion("Diseno del prototipo de nodo sensor completado.");
        avanceIot1.setFechaRegistro(LocalDate.now().minusMonths(2));
        avanceIot1.setPorcentaje(30.0);

        AvanceEntity avanceIot2 = new AvanceEntity();
        avanceIot2.setProyecto(proyectos.get(0));
        avanceIot2.setDescripcion("Integracion de gateway y tablero de visualizacion inicial.");
        avanceIot2.setFechaRegistro(LocalDate.now().minusWeeks(3));
        avanceIot2.setPorcentaje(55.0);

        AvanceEntity avanceMl1 = new AvanceEntity();
        avanceMl1.setProyecto(proyectos.get(1));
        avanceMl1.setDescripcion("Limpieza y consolidacion del dataset historico.");
        avanceMl1.setFechaRegistro(LocalDate.now().minusWeeks(5));
        avanceMl1.setPorcentaje(25.0);

        avanceJpaRepository.saveAll(List.of(avanceIot1, avanceIot2, avanceMl1));

        LOGGER.info("Seed inicial cargado: {} investigadores, {} proyectos y {} avances.",
                investigadores.size(), proyectos.size(), 3);
    }
}
