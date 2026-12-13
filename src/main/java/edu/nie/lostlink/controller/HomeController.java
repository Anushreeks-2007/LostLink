package edu.nie.lostlink.controller;

import edu.nie.lostlink.repository.ItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.Locale;

@Controller
public class HomeController {
    private final ItemRepository items;
    public HomeController(ItemRepository items){this.items=items;}
    @GetMapping("/") public String home(@RequestParam(required=false) String q, @RequestParam(required=false) String type, Model model, Principal principal){
        var all=items.findAllByOrderByCreatedAtDesc().stream()
            .filter(i -> "OPEN".equals(i.getStatus()))
            .filter(i -> type==null || type.isBlank() || type.equalsIgnoreCase(i.getItemType()))
            .filter(i -> q==null || q.isBlank() || (i.getTitle()+" "+i.getDescription()+" "+i.getCategory()+" "+i.getLocation()).toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT)))
            .toList();
        model.addAttribute("items",all); model.addAttribute("q",q); model.addAttribute("type",type);
        model.addAttribute("signedIn",principal!=null); return "index";
    }
}
