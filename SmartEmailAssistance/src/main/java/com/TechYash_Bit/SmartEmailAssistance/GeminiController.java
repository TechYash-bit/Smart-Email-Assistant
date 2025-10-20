package com.TechYash_Bit.SmartEmailAssistance;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gemini")

public class GeminiController {

    private final GeminiService geminiService;

    GeminiController (GeminiService geminiService){
        this.geminiService=geminiService;
    }
    @GetMapping("/ask")
    public String askModel(@RequestBody String prompt) {
        return geminiService.askGemini(prompt);
    }
}
