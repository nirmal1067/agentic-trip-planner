package org.nirmal.agentic.ai.patterns.trip.planner;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

import static dev.langchain4j.model.openai.OpenAiChatModelName.GPT_4_O;

public class TripPlannerAgent {
    public static String apiKey = "Your Open api key";


    public static void main(String[] args) {
        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName(GPT_4_O)
                .logRequests(true)  // Add this
                .logResponses(true)
                .temperature(0.7) // Higher for creativity in Drafter
                .build();


        TripOrchestrator planner = AiServices.builder(TripOrchestrator.class)
                .chatLanguageModel(model)
                .tools(new HotelDetailsService(),new TravelPriceService(),new WeatherFetcherService())
                .build();

        TripCritic critic = AiServices.builder(TripCritic.class)
                .chatLanguageModel(model)
                .build();
        String userRequest = "I want to visit Jersey city . I will departure from Sane Diego and date 21 march 2026";
        String result  = execute(userRequest,critic,planner);
        System.out.println(result);
    }

    public static String execute(String userRequest,TripCritic critic,TripOrchestrator planner) {
        String currentRequest = userRequest;
        String latestPlan = null;
        TripCritic.CriticReview latestReview = null;

        for (int round = 1; round <= 3; round++) {
            latestPlan = planner.planTrip(currentRequest);
            latestReview = critic.review(latestPlan.toString());

            System.out.println("======== ROUND " + round + " PLAN ========");
            System.out.println(latestPlan);

            System.out.println("======== ROUND " + round + " REVIEW ========");
            System.out.println(latestReview);

            boolean shouldStop = latestReview.overallScore() >= 6;

            if (shouldStop) {
                return """
                        FINAL APPROVED PLAN

                        %s

                        FINAL REVIEW

                        %s
                        """.formatted(latestPlan, latestReview);
            }

            currentRequest = """
                    Original user request:
                    %s

                    Previous draft:
                    %s

                    Critic feedback:
                    %s

                    Please improve the trip plan based on the critic feedback.
                    Focus especially on low-scoring areas.
                    """.formatted(userRequest, latestPlan, latestReview);
        }

        return """
                MAX REVIEW ROUNDS REACHED

                LAST PLAN

                %s

                LAST REVIEW

                %s
                """.formatted(latestPlan, latestReview);
    }




}
