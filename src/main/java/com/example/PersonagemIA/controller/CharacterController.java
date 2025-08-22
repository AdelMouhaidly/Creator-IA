package com.example.PersonagemIA.controller;

import com.example.PersonagemIA.model.Character;
import com.example.PersonagemIA.model.Species;
import com.example.PersonagemIA.repository.CharacterRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/characters")
@RequiredArgsConstructor
public class CharacterController {
    
    private final CharacterRepository characterRepository;
    
    @GetMapping
    public String listCharacters(Model model) {
        List<Character> characters = characterRepository.findAll();
        model.addAttribute("characters", characters);
        return "characters/list";
    }
    
    @GetMapping("/new")
    public String showNewCharacterForm(Model model) {
        model.addAttribute("character", new Character());
        model.addAttribute("species", Species.values());
        return "characters/form";
    }
    
    @PostMapping("/new")
    public String createCharacter(@Valid @ModelAttribute Character character, 
                                BindingResult bindingResult, 
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("species", Species.values());
            return "characters/form";
        }
        
        characterRepository.save(character);
        redirectAttributes.addFlashAttribute("success", "character.created.success");
        return "redirect:/characters";
    }
}
