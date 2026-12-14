
package edu.nie.lostlink.controller;

import edu.nie.lostlink.model.*;
import edu.nie.lostlink.repository.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@Controller
public class ItemController {

    private final ItemRepository items;
    private final UserRepository users;
    private final ClaimRepository claims;

    public ItemController(ItemRepository items, UserRepository users,
                          ClaimRepository claims) {
        this.items = items;
        this.users = users;
        this.claims = claims;
    }

    @GetMapping("/items/new")
    public String form(Model model) {
        model.addAttribute("item", new LostItem());
        return "new-item";
    }

    @PostMapping("/items")
    public String create(@Valid @ModelAttribute("item") LostItem item,
                         BindingResult result, Principal p, Model model) {

        if (!"LOST".equals(item.getItemType()) &&
            !"FOUND".equals(item.getItemType())) {
            result.rejectValue("itemType", "invalid",
                    "Choose Lost or Found.");
        }

        if (result.hasErrors()) return "new-item";

        item.setReporter(users.findByEmail(p.getName()).orElseThrow());
        item.setStatus("OPEN");
        items.save(item);

        return "redirect:/items/" + item.getId() + "?created";
    }

    @GetMapping("/items/{id}")
    public String detail(@PathVariable Long id, Model model, Principal p) {

        var item = items.findById(id).orElseThrow();
        var user = users.findByEmail(p.getName()).orElseThrow();

        model.addAttribute("item", item);
        model.addAttribute("claim", new ClaimRequest());

        model.addAttribute("isOwner",
                item.getReporter().getId().equals(user.getId()));

        model.addAttribute("alreadyClaimed",
                claims.existsByItemIdAndClaimantIdAndStatus(
                        id, user.getId(), "PENDING"));

        return "item-detail";
    }

    @PostMapping("/items/{id}/claim")
    public String claim(@PathVariable Long id,
                        @ModelAttribute ClaimRequest claim,
                        Principal p) {

        var item = items.findById(id).orElseThrow();
        var user = users.findByEmail(p.getName()).orElseThrow();

        if (!item.getReporter().getId().equals(user.getId())
                && "OPEN".equals(item.getStatus())
                && claim.getMessage() != null
                && !claim.getMessage().isBlank()
                && !claims.existsByItemIdAndClaimantIdAndStatus(
                        id, user.getId(), "PENDING")) {

            claim.setItem(item);
            claim.setClaimant(user);
            claim.setStatus("PENDING");

            claims.save(claim);
        }

        return "redirect:/items/" + id + "?claimSubmitted";
    }
}
