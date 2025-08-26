package com.ss09.controller;

import com.ss09.model.Seed;
import com.ss09.service.ISeedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/seeds")
public class SeedController {
    @Autowired
    private ISeedService seedService;

    @GetMapping
    public String seeds(@RequestParam(name = "page",defaultValue = "1")int page,
                        @RequestParam(name = "size",defaultValue = "5")int size,
                        @RequestParam(name = "searchName",defaultValue = "")String searchName,
                        Model model) {
        List<Seed> seeds = seedService.findAll(page,size,searchName);
        long totalSeed = seedService.countSeed(searchName);
        int totalPage = (int) Math.ceil((double)totalSeed / size);
        List<Integer> pages = new ArrayList<>();
        for(int i = 1; i<=totalPage; i++){
            pages.add(i);
        }
        model.addAttribute("seeds",seeds);
        model.addAttribute("page",page);
        model.addAttribute("pages",pages);
        model.addAttribute("size",size);
        model.addAttribute("searchName",searchName);
        return "seeds";
    }

    @GetMapping("/delete/{id}")
    public String deleteSeed(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        boolean rs = seedService.deleteSeed(id);
        if(rs){
            redirectAttributes.addFlashAttribute("message","delete successfully");
        } else{
            redirectAttributes.addFlashAttribute("message","delete failed");
        }
        return "redirect:/seeds";
    }
}
