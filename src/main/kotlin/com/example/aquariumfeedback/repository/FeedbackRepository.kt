package com.example.aquariumfeedback.repository

import com.example.aquariumfeedback.model.Feedback
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface FeedbackRepository : JpaRepository<Feedback, Long>
// JpaRepository provides all the necessary methods like save(), findAll(), etc.