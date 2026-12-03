package school.sptech.provider.catalogo;

import java.util.List;
import school.sptech.factory.DlcFactory;
import school.sptech.factory.JogoFactory;
import school.sptech.factory.PlataformaFactory;

/**
 * Massa de dados compartilhada pelos providers de Catalogo. Cada cenário que altera os objetos
 * (adicionar ou remover plataformas) deve criar uma nova instância, para que os cenários não
 * compartilhem objetos alterados por outros testes.
 */
public class CatalogoFixture {

    public final Object ps4, ps5, xbox, nswitch, steam;
    public final Object g1, g2, g3, g4, g5, g6, g7, g8, g9, gDmc;
    public final Object dlcErdtree, dlcAshes, dlcSeparateWays;

    public CatalogoFixture() throws ReflectiveOperationException {
        // (nome, empresa)
        ps4 = PlataformaFactory.build("PlayStation 4", "Sony");
        ps5 = PlataformaFactory.build("PlayStation 5", "Sony");
        xbox = PlataformaFactory.build("Xbox Series X", "Microsoft");
        nswitch = PlataformaFactory.build("Nintendo Switch", "Nintendo");
        steam = PlataformaFactory.build("Steam", "Valve");

        // (nome, preco, generos, plataformas, desenvolvedora)
        g1 = JogoFactory.build("God of War", 199.90, List.of("ACAO", "AVENTURA"), List.of(ps4, ps5), "Santa Monica Studio");
        g2 = JogoFactory.build("Elden Ring", 249.90, List.of("RPG", "SOULSLIKE", "ACAO"), List.of(ps5, xbox, steam), "FromSoftware");
        g3 = JogoFactory.build("Hollow Knight", 46.99, List.of("AVENTURA", "PLATAFORMA", "SOULSLIKE"), List.of(nswitch, steam, ps4, xbox), "Team Cherry");
        g4 = JogoFactory.build("Zelda: Breath of the Wild", 299.00, List.of("AVENTURA", "ACAO"), List.of(nswitch), "Nintendo");
        g5 = JogoFactory.build("Hades", 73.99, List.of("ROGUELIKE", "ACAO"), List.of(steam, nswitch), "Supergiant Games");
        g6 = JogoFactory.build("Dark Souls III", 149.90, List.of("RPG", "SOULSLIKE"), List.of(ps4, xbox, steam), "FromSoftware");
        g7 = JogoFactory.build("Halo Infinite", 199.00, List.of("FPS"), List.of(xbox), "343 Industries");
        g8 = JogoFactory.build("Resident Evil 4", 229.90, List.of("TERROR", "SOBREVIVENCIA", "ACAO"), List.of(ps5, xbox, steam), "Capcom");
        g9 = JogoFactory.build("Street Fighter 6", 249.00, List.of("LUTA"), List.of(ps5, steam), "Capcom");
        gDmc = JogoFactory.build("Devil May Cry 5", 129.90, List.of("ACAO"), List.of(ps4, xbox, steam), "Capcom");

        // (nome, preco, generos, plataformas, desenvolvedora, conteudo)
        dlcErdtree = DlcFactory.build("Shadow of the Erdtree", 149.90, List.of("RPG", "SOULSLIKE", "ACAO"), List.of(ps5, xbox, steam), "FromSoftware", "Nova região e novos chefes");
        dlcAshes = DlcFactory.build("Ashes of Ariandel", 89.90, List.of("RPG", "SOULSLIKE"), List.of(ps4, xbox, steam), "FromSoftware", "Novas áreas");
        dlcSeparateWays = DlcFactory.build("Separate Ways", 59.90, List.of("TERROR", "SOBREVIVENCIA", "ACAO"), List.of(ps5, xbox, steam), "Capcom", "Campanha da Ada Wong");
    }
}
