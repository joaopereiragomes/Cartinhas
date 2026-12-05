package servicos;

import java.util.List;
import entidades.Carta;

public interface Cartinha {

    public void cadastrarCarta(Carta carta);

    public Carta pesquisarCarta(int codigo) throws Exception;

    public List<Carta> pesquisarCartasPorNome(String nome);

    public List<Carta> pesquisarCartasPorObra(String obra);

    public List<Carta> listarTodasCartas();

    public void alterarCarta(int codigo, Carta novaCarta) throws Exception;

    public void excluirCarta(int codigo) throws Exception;
}