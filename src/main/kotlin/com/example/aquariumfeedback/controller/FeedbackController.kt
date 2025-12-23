package com.example.aquariumfeedback.controller

import com.example.aquariumfeedback.model.Feedback
import com.example.aquariumfeedback.repository.FeedbackRepository
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping

@Controller
class FeedbackController(private val repository: FeedbackRepository) {

    /**
     * Requirement 4: Display Student Name and ID on the form
     * This loads the main feedback form.
     */
    @GetMapping("/")
    fun showForm(model: Model): String {
        // Replace these with your actual details as per assignment requirements
        model.addAttribute("displayName", "Your Full Name")
        model.addAttribute("displayId", "Your Student ID")

        // Provide a fresh Feedback object for the form to bind to
        model.addAttribute("feedback", Feedback())
        return "feedbackForm"
    }

    /**
     * Saves the 17 questions and comments into the H2 Database
     */
    @PostMapping("/submit")
    fun submitFeedback(@ModelAttribute("feedback") feedback: Feedback): String {
        repository.save(feedback)
        // After submitting, redirect to the admin view to see the results
        return "redirect:/admin/view"
    }

    /**
     * Requirement: Admin Dashboard
     * Accessible at http://localhost:8080/admin/view
     */
    @GetMapping("/admin/view")
    fun showAdminView(model: Model): String {
        val allFeedbacks = repository.findAll()
        model.addAttribute("feedbacks", allFeedbacks)
        return "adminView"
    }
}