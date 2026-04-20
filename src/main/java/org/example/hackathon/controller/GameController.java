package org.example.hackathon.controller;

import org.example.hackathon.model.GameDisk;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping
public class GameController {
    List<GameDisk> gameDiskList = new ArrayList<>(
            Arrays.asList(
                    new GameDisk(1L, "God of War: Ragnarok", "Hành động", 15, "null"),
                    new GameDisk(2L, "EA Sport FC 24", "Thể thao", 30, "null")
            )
    );

    @GetMapping("/")
    public String home(){
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("gameDiskList", gameDiskList);
        return "game-list";
    }

    @GetMapping("form")
    public String handleAdd(Model model) {
        model.addAttribute("newGameDisk", new GameDisk());
        return "game-form";
    }

    @GetMapping("add")
    public String handleAdd() {
        return "redirect:/list";
    }

    @PostMapping("add")
    public String handleSubmit(){
        return "redirect:/list";
    }
}
