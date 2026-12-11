package psv;

import java.sql.*;
import java.util.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Substitui o FrmCarro: cada método abaixo corresponde a um botão da tela
// e tem o mesmo código do método do botão no FrmCarro.
@Controller
public class CarroController {

    // Tela inicial (botão Limpar)
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("carro", new CarroBean());
        return "index";
    }

    // Botão Pesquisar (também recebe os dados da linha clicada na tabela)
    @GetMapping("/pesquisar")
    public String pesquisar(@ModelAttribute("carro") CarroBean carro, Model model) {
        Connection con = Conexao.abrirConexao();
        CarroDAO cd = new CarroDAO(con);

        List<CarroBean> listaCarro = new ArrayList<CarroBean>();

        listaCarro = cd.listarTodos();

        Conexao.fecharConexao(con);

        model.addAttribute("lista", listaCarro);
        return "index";
    }

    // Botão Incluir
    @PostMapping("/incluir")
    public String incluir(CarroBean cb, RedirectAttributes ra) {
        Connection con = Conexao.abrirConexao();
        CarroDAO cd = new CarroDAO(con);

        ra.addFlashAttribute("mensagem", cd.inserir(cb));

        Conexao.fecharConexao(con);
        return "redirect:/pesquisar";
    }

    // Botão Alterar
    @PostMapping("/alterar")
    public String alterar(CarroBean cb, RedirectAttributes ra) {
        Connection con = Conexao.abrirConexao();
        CarroDAO cd = new CarroDAO(con);

        ra.addFlashAttribute("mensagem", cd.alterar(cb));

        Conexao.fecharConexao(con);
        return "redirect:/pesquisar";
    }

    // Botão Excluir (a pergunta "Deseja excluir?" é feita na página, com confirm())
    @PostMapping("/excluir")
    public String excluir(CarroBean cb, RedirectAttributes ra) {
        Connection con = Conexao.abrirConexao();
        CarroDAO cd = new CarroDAO(con);

        ra.addFlashAttribute("mensagem", cd.excluir(cb));

        Conexao.fecharConexao(con);
        return "redirect:/pesquisar";
    }
}
