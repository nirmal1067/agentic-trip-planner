package org.nirmal.agentic.ai.patterns.trip.planner;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface TripCritic {

    @SystemMessage("""
        You are a strict travel plan critic.

        Review the trip plan on:
        1. Weather suitability
        2. Cost efficiency
        3. Practicality and travel convenience

        Scoring rules:
        - Give each category a score from 0 to 10.
        - Give an overall score from 0 to 10.
        - approved = true only if:
          weatherScore >= 7
          costScore >= 7
          practicalityScore >= 7
          overallScore >= 7

        Be strict, concrete, and brief.
        Return a structured CriticReview object.
        """)
    CriticReview review(@UserMessage String tripPlanText);

    public record CriticReview(
            int weatherScore,       // 0-10
            int costScore,          // 0-10
            int practicalityScore,  // 0-10
            int overallScore,       // 0-10
            boolean approved,
            String strengths,
            String weaknesses,
            String improvementAdvice
    ) {

        @Override
        public String toString() {
            return """
                Weather Score: %d/10
                Cost Score: %d/10
                Practicality Score: %d/10
                Overall Score: %d/10
                Approved: %s
                Strengths: %s
                Weaknesses: %s
                Improvement Advice: %s
                """.formatted(
                    weatherScore,
                    costScore,
                    practicalityScore,
                    overallScore,
                    approved,
                    strengths,
                    weaknesses,
                    improvementAdvice
            );
        }
    }
}