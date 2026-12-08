/*package org.example.aula4Controller;

import com.example.aula4Controller.model.Mensagem;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aula4")
public class OiController {
    @GetMapping("/ola")
    public String ola(){
        return "ola, Elas tech";
    }

    @GetMapping("/mensagem")
    public Mensagem mensagem(){
        return new Mensagem("Bem vindas ao Spring" , "Flora");
    }

    @GetMapping("/ola/{nome}")
    public String olaPorNome(@PathVariable String nome){
        return "Ola "+nome+ "!";
    }
    @GetMapping("/saudação")
    public String saudacao(@RequestParam(defaultValue = "visitante") String nome){
        return "Seja bem vindo!" + nome + "!";
    }
}*/
