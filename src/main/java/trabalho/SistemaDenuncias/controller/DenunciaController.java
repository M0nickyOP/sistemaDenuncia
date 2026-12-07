package trabalho.SistemaDenuncias.denunciaController;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/denuncia")

public class denunciaController{

    // rotas aqui
    @GetMapping
    @ResponseStatus(HttpStatus.Ok)

    public String getDenuncia(){
        return "estou te denunciando";
    }
}