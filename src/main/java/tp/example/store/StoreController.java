package tp.example.store;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StoreController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello";
    }

    @GetMapping("/message")
    public MessageDTO helloMessage(){
        MessageDTO message = new MessageDTO();
        message.message = "hello";
        return message;
    }

    @GetMapping("/message/{test}")
    public MessageDTO helloMessageParam(@PathVariable("test") String test){
        MessageDTO message = new MessageDTO();
        message.message = "Le paramètre est : " + test;
        return message;
    }

    @GetMapping("/test-id-string/{id}")
    public MessageDTO helloMessageIdStringParam(@PathVariable("id") String id){
        MessageDTO message = new MessageDTO();
        // Soit tu parseInt (convertir un String en in)
        // -- Ca crachera pas si tu met un string un nombre dans l'url
        int idNum = Integer.parseInt(id);
        message.message = "Le paramètre est : " + idNum;
        return message;
    }

    @GetMapping("/test-id-integer/{id}")
    public MessageDTO helloMessageIdParam(@PathVariable("id") Integer id){
        MessageDTO message = new MessageDTO();

        // Soit tu dit que le parametre de l'url c'est un int direct
        //-- Ca crash si je met un string dans l'url
        message.message = "Le paramètre est : " + id;
        return message;
    }

    @PostMapping("/demo-send")
    public String demoSend(@RequestBody MessageDTO messageDTO){

        System.out.println(messageDTO.message);
        messageDTO.message += "iqeseodpljslkdqsd";
        return messageDTO.message;
    }

    @GetMapping("/getAll")
    public List<MessageDTO> getAll(){
        List<MessageDTO> messageDTOList = new ArrayList<>();

        messageDTOList.add(new MessageDTO("message 1"));
        messageDTOList.add(new MessageDTO("message 2"));
        messageDTOList.add(new MessageDTO("message 3"));

        return messageDTOList;
    }

}
