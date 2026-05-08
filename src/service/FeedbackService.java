package service;

import interfaces.IFeedbackService;
import model.Feedback;



/**
 * FeedbackService Class
 * 
 * SRP: This class only handles feedback processing logic.
 * It does not hold feedback data - that is Feedback's job.
 * 
 * DIP: We depend on IFeedbackService abstraction (interface),
 * not on any concrete implementation.
 * 
 * ISP: IFeedbackService is small and focused - only one method.
 */


public class FeedbackService implements IFeedbackService {

	@Override
	public boolean submitFeedback(Feedback feedback) {
		 // validate first
        if (feedback == null) {
            System.out.println("Error: Feedback cannot be null.");
            return false;
        }

        if (feedback.getDescription() == null || feedback.getDescription().trim().isEmpty()) {
            System.out.println("Error: Feedback description cannot be empty.");
            return false;
        }

        // process the feedback
        boolean result = feedback.submit();

        if (result) {
            System.out.println("------------------------------------------");
            System.out.println("FEEDBACK RECEIVED");
            System.out.println("ID          : " + feedback.getFeedbackId());
            System.out.println("Description : " + feedback.getDescription());
            System.out.println("Status      : " + feedback.getStatus());
            System.out.println("------------------------------------------");
        }

        return result;
    }


}
