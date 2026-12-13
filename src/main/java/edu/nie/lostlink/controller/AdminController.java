package edu.nie.lostlink.controller;

import edu.nie.lostlink.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final ItemRepository items; private final ClaimRepository claims;
    public AdminController(ItemRepository items,ClaimRepository claims){this.items=items;this.claims=claims;}
    @GetMapping public String dashboard(Model model){
        model.addAttribute("claims",claims.findAllByOrderByCreatedAtDesc());
        model.addAttribute("items",items.findAllByOrderByCreatedAtDesc()); return "admin";
    }
    @PostMapping("/claims/{id}") public String review(@PathVariable Long id,@RequestParam String decision){
        var c=claims.findById(id).orElseThrow();
        if("APPROVED".equals(decision)||"REJECTED".equals(decision)){
            c.setStatus(decision); claims.save(c);
            if("APPROVED".equals(decision)){c.getItem().setStatus("RESOLVED");items.save(c.getItem());}
        }
        return "redirect:/admin";
    }
    @PostMapping("/items/{id}/status") public String status(@PathVariable Long id,@RequestParam String status){
        if("OPEN".equals(status)||"RESOLVED".equals(status)) {var item=items.findById(id).orElseThrow();item.setStatus(status);items.save(item);}
        return "redirect:/admin";
    }
}
