package br.com.rpires;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.Collection;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import br.com.rpires.dao.ClienteDAO;
import br.com.rpires.dao.IClienteDAO;
import br.com.rpires.domain.Cliente;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.MaisDeUmRegistroException;
import br.com.rpires.exceptions.TableException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import br.com.rpires.services.ClienteService;
import br.com.rpires.services.IClienteService;

public class ClienteServiceTest {

	private IClienteService clienteService;
	private IClienteDAO clienteDao;

	public ClienteServiceTest() {
		clienteDao = new ClienteDAO();
		clienteService = new ClienteService(clienteDao);
	}

	@Before
	public void init() throws DAOException {
		Collection<Cliente> list = clienteDao.buscarTodos();
		list.forEach(cli -> {
			try {
				clienteDao.excluir(cli.getCpf());
			} catch (DAOException e) {
				e.printStackTrace();
			}
		});
	}

	@After
	public void end() throws DAOException {
		Collection<Cliente> list = clienteDao.buscarTodos();
		list.forEach(cli -> {
			try {
				clienteDao.excluir(cli.getCpf());
			} catch (DAOException e) {
				e.printStackTrace();
			}
		});
	}

	@Test
	public void pesquisarCliente() throws MaisDeUmRegistroException, TableException, TipoChaveNaoEncontradaException, DAOException {

		Cliente cliente = criarCliente(12312312312L);

		clienteService.cadastrar(cliente);

		Cliente clienteConsultado = clienteService.consultar(cliente.getCpf());

		assertNotNull(clienteConsultado);
		assertEquals(cliente.getCpf(), clienteConsultado.getCpf());
	}

	@Test
	public void salvarCliente() throws TipoChaveNaoEncontradaException, DAOException {

		Cliente cliente = criarCliente(56565656565L);

		Boolean retorno = clienteService.cadastrar(cliente);

		assertTrue(retorno);

		Cliente clienteConsultado = clienteService.consultar(cliente.getCpf());

		assertNotNull(clienteConsultado);
	}

	@Test
	public void alterarCliente() throws TipoChaveNaoEncontradaException, DAOException {

		Cliente cliente = criarCliente(99999999999L);

		clienteService.cadastrar(cliente);

		Cliente clienteConsultado = clienteService.consultar(cliente.getCpf());

		clienteConsultado.setNome("Rodrigo Alterado");

		clienteService.alterar(clienteConsultado);

		Cliente clienteAlterado = clienteService.consultar(cliente.getCpf());

		assertEquals("Rodrigo Alterado", clienteAlterado.getNome());
	}

	@Test
	public void excluirCliente() throws TipoChaveNaoEncontradaException, DAOException {

		Cliente cliente = criarCliente(88888888888L);

		clienteService.cadastrar(cliente);

		Cliente clienteConsultado = clienteService.consultar(cliente.getCpf());

		assertNotNull(clienteConsultado);

		clienteService.excluir(cliente.getCpf());

		Cliente clienteExcluido = clienteService.consultar(cliente.getCpf());

		assertEquals(null, clienteExcluido);
	}

	@Test
	public void buscarTodos() throws TipoChaveNaoEncontradaException, DAOException {

		Cliente cliente1 = criarCliente(11111111111L);
		Cliente cliente2 = criarCliente(22222222222L);

		clienteService.cadastrar(cliente1);
		clienteService.cadastrar(cliente2);

		Collection<Cliente> list = clienteService.buscarTodos();

		assertNotNull(list);
		assertTrue(list.size() == 2);
	}

	private Cliente criarCliente(Long cpf) {
		Cliente cliente = new Cliente();
		cliente.setCpf(cpf);
		cliente.setNome("Rodrigo");
		cliente.setCidade("São Paulo");
		cliente.setEnd("End");
		cliente.setEstado("SP");
		cliente.setNumero(10);
		cliente.setTel(1199999999L);
		cliente.setEmail("teste@email.com"); //  ADICIONADO
		return cliente;
	}
}
