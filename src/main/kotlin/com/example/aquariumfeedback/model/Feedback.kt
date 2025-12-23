package com.example.aquariumfeedback.model

import jakarta.persistence.*

/**
 * Requirement 1 & 2: Data Entity for Aquarium Feedback
 * This class maps the 17 survey questions to the H2 Database.
 * Default values are provided to ensure a no-argument constructor is available for JPA.
 */
@Entity
@Table(name = "feedbacks")
data class Feedback(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    // User Information
    var fullName: String = "",
    var studentId: String = "",

    // Survey Questions (Must match th:field in HTML exactly)
    var q1StaffInteraction: String = "",
    var q2AnimalHealth: String = "",
    var q3Cleanliness: String = "",
    var q4Tours: String = "",
    var q5Accessibility: String = "",
    var q6Signage: String = "",
    var q7Food: String = "",
    var q8GiftShop: String = "",
    var q9Crowd: String = "",
    var q10Lighting: String = "",
    var q11Interactive: String = "",
    var q12Safety: String = "",
    var q13Restrooms: String = "",
    var q14Value: String = "",
    var q15Languages: String = "",
    var q16Seating: String = "",
    var q17Recommend: String = "",

    // Additional Review Comments
    @Column(length = 1000)
    var additionalComments: String = ""
)