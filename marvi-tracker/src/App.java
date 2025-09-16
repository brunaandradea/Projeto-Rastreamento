import exception.IntegrityViolationException;
import exception.DataAccessException;
import service.CaminhaoService;
import service.MotoristaService;
import model.Caminhao;
import model.Motorista;
import java.util.List;

public class App {
    public static void main(String[] args) {

        MotoristaService motoristaService = new MotoristaService();
        CaminhaoService caminhaoService = new CaminhaoService();

        try {
            System.out.println("------------------------------------");
            System.out.println("--- TESTE CRUD DE MOTORISTA ---");
            System.out.println("------------------------------------");

            // --- 1. Salvando um novo motorista ---
            System.out.println("--- 1. Salvando um novo motorista ---");
            Motorista motoristaParaSalvar = new Motorista();
            motoristaParaSalvar.setNome("Ana Paula Lima");
            motoristaParaSalvar.setCnh("98765432102"); // Garanta que a CNH seja única
            motoristaParaSalvar.setTelefone("(14) 99876-5432");
            motoristaService.save(motoristaParaSalvar);
            
            System.out.println("\n------------------------------------");

            // --- 2. Listando todos os motoristas ---
            System.out.println("--- 2. Listando todos os motoristas ---");
            List<Motorista> listaMotoristas = motoristaService.getAll();
            for (Motorista m : listaMotoristas) {
                System.out.println(m.toString());
            }

            // --- PREPARANDO PARA OS PRÓXIMOS TESTES ---
            if (listaMotoristas.isEmpty()) {
                System.out.println("Não há motoristas para continuar os testes.");
                return;
            }
            Motorista motoristaParaAtualizar = listaMotoristas.get(0);
            
            System.out.println("\n------------------------------------");

            // --- 3. Atualizando um motorista ---
            System.out.println("--- 3. Atualizando um motorista ---");
            motoristaParaAtualizar.setNome("Ana Paula Lima Atualizada");
            motoristaParaAtualizar.setTelefone("(14) 95555-4444");
            motoristaService.update(motoristaParaAtualizar);

            System.out.println("\n--- Listando motoristas após a atualização ---");
            listaMotoristas = motoristaService.getAll();
            for (Motorista m : listaMotoristas) {
                System.out.println(m.toString());
            }

            System.out.println("\n------------------------------------");
            System.out.println("--- TESTE CRUD DE CAMINHAO ---");
            System.out.println("------------------------------------");
            
            // --- 4. TESTE DO MÉTODO SAVE (CRIAR CAMINHAO) ---
            System.out.println("--- 4. Salvando um caminhão ---");

            // Pegando o motorista que acabamos de salvar
            Motorista motoristaParaCaminhao = listaMotoristas.get(listaMotoristas.size() - 1);
            
            Caminhao caminhaoParaSalvar = new Caminhao();
            caminhaoParaSalvar.setPlaca("XYZ1A23"); // Garanta que a placa seja única
            caminhaoParaSalvar.setModelo("Scania R 450");
            caminhaoParaSalvar.setCapacidade_kg(28000.0);
            caminhaoParaSalvar.setMotorista(motoristaParaCaminhao);
            caminhaoService.save(caminhaoParaSalvar);
            
            System.out.println("\n--- 5. Listando caminhões (1a vez) ---");
            List<Caminhao> listaCaminhoes = caminhaoService.getAll();
            for (Caminhao c : listaCaminhoes) {
                System.out.println(c.toString());
            }
            
            // Prepara o objeto para os testes de UPDATE e DELETE
            if (listaCaminhoes.isEmpty()) {
                System.out.println("Não há caminhões para continuar os testes.");
                return;
            }
            Caminhao caminhaoParaAtualizar = listaCaminhoes.get(0);

            // --- 6. TESTE DO MÉTODO UPDATE (ATUALIZAR) ---
            System.out.println("\n--- 6. Atualizando um caminhão ---");
            caminhaoParaAtualizar.setCapacidade_kg(32000.0);
            caminhaoParaAtualizar.setModelo("Scania R 450 Atualizado");
            caminhaoService.update(caminhaoParaAtualizar);

            System.out.println("\n--- 7. Listando caminhões após a atualização ---");
            listaCaminhoes = caminhaoService.getAll();
            for (Caminhao c : listaCaminhoes) {
                System.out.println(c.toString());
            }
            
            // --- 8. TESTE DO MÉTODO DELETE (DELETAR) ---
            System.out.println("\n--- 8. Deletando um caminhão ---");
            caminhaoService.deleteById(caminhaoParaAtualizar.getId_caminhao());

            System.out.println("\n--- 9. Listando caminhões após a exclusão ---");
            listaCaminhoes = caminhaoService.getAll();
            if (listaCaminhoes.isEmpty()) {
                System.out.println("A lista de caminhões está vazia.");
            } else {
                for (Caminhao c : listaCaminhoes) {
                    System.out.println(c.toString());
                }
            }
            
            // --- 10. Deletando o motorista que criamos no início ---
            System.out.println("\n--- 10. Deletando motorista (para limpar os dados) ---");
            motoristaService.deleteById(motoristaParaAtualizar.getId_motorista());


        } catch (IntegrityViolationException e) {
            System.err.println("Erro de violação de integridade: " + e.getMessage());
            e.printStackTrace();
        } catch (DataAccessException e) {
            System.err.println("Erro de acesso a dados: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
            e.printStackTrace();
        }
    }
}