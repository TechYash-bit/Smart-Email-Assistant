package com.TechYash_Bit.SmartEmailAssistance;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {
    Client client= new Client();


    public String askGemini(String prompt) {


        GenerateContentResponse response=client.models.generateContent(
                "gemini-2.5-flash",
                "Genrate  for response to below Email .dont add any thing only templete "+prompt,
                null
        );

        return response.text();

    }
}
