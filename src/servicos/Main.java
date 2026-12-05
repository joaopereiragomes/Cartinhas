package servicos;

import entidades.Carta;
import java.util.ArrayList;
import java.util.List;
public class SistemaCartinhas implements Cartinha {
    private List<Carta> cartas = new ArrayList<>();

    // Cadastrar carta
    @Override
    public void cadastrarCarta(Carta carta) {
        cartas.add(carta);
    }

    // Pesquisar carta pelo código
    @Override
    public Carta pesquisarCarta(int codigo) throws Exception {
        for (Carta carta : cartas) {
            if (carta.getCodigo() == codigo) {
                return carta;
            }
        }

        throw new Exception("Carta não encontrada");
    }

    // Pesquisar cartas pelo nome
    @Override
    public List<Carta> pesquisarCartasPorNome(String nome) {
        List<Carta> resultado = new ArrayList<>();

        for (Carta carta : cartas) {
            if (carta.getNome().equalsIgnoreCase(nome)) {
                resultado.add(carta);
            }
        }

        return resultado;
    }

    // Pesquisar cartas pela obra
    @Override
    public List<Carta> pesquisarCartasPorObra(String obra) {
        List<Carta> resultado = new ArrayList<>();

        for (Carta carta : cartas) {
            if (carta.getObra().equalsIgnoreCase(obra)) {
                resultado.add(carta);
            }
        }

        return resultado;
    }

    // Listar todas as cartas
    @Override
    public List<Carta> listarTodasCartas() {
        return new ArrayList<>(cartas);
    }

    // Modifica carta
    @Override
    public void alterarCarta(int codigo, Carta novaCarta) throws Exception {
        for (int i = 0; i < cartas.size(); i++) {
            if (cartas.get(i).getCodigo() == codigo) {
                cartas.set(i, novaCarta);
                return;
            }
        }

        throw new Exception("Carta não encontrada");
    }

    // Excluir carta
    @Override
    public void excluirCarta(int codigo) throws Exception {
        for (Carta carta : cartas) {
            if (carta.getCodigo() == codigo) {
                cartas.remove(carta);
                return;
            }
        }

        throw new Exception("Carta não encontrada");
    }
}
