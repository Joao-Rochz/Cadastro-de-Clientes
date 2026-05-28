package Cadastro;
import Modelo.Cliente;

import java.util.ArrayList;

public class cadastroCliente {
    private ArrayList<Cliente> clientes;
    private int proximoId;

    public cadastroCliente() {
        clientes = new ArrayList<>();
        proximoId = 1;
    }

    public void cadastrarCliente(String nome, String telefone, String email){
        Cliente cliente = new Cliente(proximoId, nome, telefone, email);
        clientes.add(cliente);
        proximoId++;
    }

    public void listarClientes(){
        if(clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado");
            return;
        }
        for (Cliente cliente : clientes) {
            cliente.exibirDados();
        }

    }

    public Cliente buscarClientePorId(int id){
        for (Cliente cliente : clientes){
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public boolean removerCliente(int id){
        Cliente cliente = buscarClientePorId(id);

        if (cliente == null){
            return false;
        }
        clientes.remove(cliente);
        return true;
    }

    public boolean editarCliente(int id, String nome, String telefone, String email) {
        Cliente cliente = buscarClientePorId(id);

        if (cliente == null) {
            return false;
        }

        cliente.setNome(nome);
        cliente.setTelefone(telefone);
        cliente.setEmail(email);

        return true;
    }



}
