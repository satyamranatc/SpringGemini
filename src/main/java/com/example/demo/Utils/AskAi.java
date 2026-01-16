package com.example.demo.Utils;

import org.springframework.stereotype.Component;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Component
public class AskAi {
    Client client = Client.builder().apiKey("").build();

    public String ask(String p) {
        String prompt = "Give me The Top 5 Best Movie Names Simlar to The Topic of "+p+"the response shoud be a valid json format with no extra text and symbols not even backticks or quotation marks with *SRRICT RULS: 1. THE RESPONSE SHOULD BE A VALID JSON FORMAT. 2: THE JSON SHOUD FOLLOW THIS EXCAT FORMAT = {'MOVIES:'[{'movieName':'','movieDesc':'','mainActor':'', 'directedBy':''},]}";
        GenerateContentResponse response = client.models.generateContent(
                "gemini-3-flash-preview",
                prompt,
                null);

        System.out.println(response.text());
        return response.text();
    }

}
