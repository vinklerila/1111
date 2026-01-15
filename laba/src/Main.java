import pokemons.*;
import ru.ifmo.se.pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        Pokemon azelf = new Azelf("Azelf", 100);
        Pokemon cranidos = new Cranidos("Cranidos", 100);
        Pokemon nidoran = new NidoranM("Nidoran-M", 100);

        Pokemon rampardos = new Rampardos("Rampardos", 100);
        Pokemon nidorino = new Nidorino("Nidorino", 100);
        Pokemon nidoking = new Nidoking("Nidoking", 100);

        b.addAlly(azelf);
        b.addAlly(cranidos);
        b.addAlly(nidoran);

        b.addFoe(rampardos);
        b.addFoe(nidorino);
        b.addFoe(nidoking);

        b.go();
    }
}
