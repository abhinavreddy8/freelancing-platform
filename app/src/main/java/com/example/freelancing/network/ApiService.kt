package com.example.freelancing.network

import com.example.freelancing.model.Bid
import com.example.freelancing.model.BidRequest
import com.example.freelancing.model.Bug
import com.example.freelancing.model.BugRequest
import com.example.freelancing.model.Job
import com.example.freelancing.model.Notification
import com.example.freelancing.model.Project
import com.example.freelancing.model.Review
import com.example.freelancing.model.Submission
import com.example.freelancing.model.SubmissionRequest
import com.example.freelancing.model.FreelancerProfile
import com.example.freelancing.model.ClientProfile
import com.example.freelancing.model.GeneratedTeam
import com.example.freelancing.model.User
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("projects/client/{clientId}")
    suspend fun getClientProjects(
        @Path("clientId") clientId: Int
    ): List<Project>

    @POST("projects")
    suspend fun createProject(
        @Body project: Project
    ): Response<Unit>

    // 🔥 ADD THIS
    @GET("projects/{id}")
    suspend fun getProjectById(
        @Path("id") id: Int
    ): Project

    @PUT("projects/{id}")
    suspend fun updateProject(
        @Path("id") id: Int,
        @Body project: Project
    ): Response<Unit>

    @DELETE("projects/{id}")
    suspend fun deleteProject(
        @Path("id") id: Int
    ): Response<Unit>

    @GET("projects")
    suspend fun getJobs(): List<Job>

    @GET("projects/{id}")
    suspend fun getJobById(@Path("id") id: Int): Job

    @POST("bids")
    suspend fun placeBid(@Body bid: BidRequest)

    @GET("bids/project/{projectId}")
    suspend fun getBids(@Path("projectId") projectId: Int): List<Bid>

    @DELETE("bids/{bidId}")
    suspend fun deleteBid(@Path("bidId") bidId: Int)

    @GET("bids/freelancer/{freelancerId}")
    suspend fun getBidsByFreelancer(
        @Path("freelancerId") freelancerId: Int
    ): List<Bid>

    @GET("bids/project/{projectId}")
    suspend fun getBidsByProject(
        @Path("projectId") projectId: Int
    ): List<Bid>

    @PUT("bids/{id}/status")
    suspend fun updateBidStatus(
        @Path("id") id: Int,
        @Query("status") status: String
    )
    @GET("bids")
    suspend fun getAllBids(): List<Bid>

    @PUT("bids/accept")
    suspend fun acceptBid(
        @Query("bidId") bidId: Int,
        @Query("projectId") projectId: Int,
        @Query("freelancerId") freelancerId: Int
    ): String

    @PUT("bids/reject")
    suspend fun rejectBid(
        @Query("bidId") bidId: Int
    ): String

    @GET("bids/client/{clientId}")
    suspend fun getBidsByClient(@Path("clientId") clientId: Int): List<Bid>

    @GET("bids/contracts/client/{clientId}")
    suspend fun getClientContracts(@Path("clientId") clientId: Int): List<Bid>

    @POST("submissions")
    suspend fun submitWork(@Body request: SubmissionRequest): String

    @GET("submissions/project/{projectId}")
    suspend fun getSubmissions(@Path("projectId") projectId: Int): List<Submission>

    @PUT("submissions/{id}/accept")
    suspend fun acceptWork(@Path("id") id: Int)

    @PUT("submissions/{id}/bug")
    suspend fun markBug(@Path("id") id: Int)
    @GET("submissions/latest/{projectId}")
    suspend fun getLatestSubmission(
        @Path("projectId") projectId: Int
    ): Submission

    @GET("bugs/project/{projectId}")
    suspend fun getBugsByProject(
        @Path("projectId") projectId: Int
    ): List<Bug>

    @POST("bugs")
    suspend fun createBug(
        @Body bug: BugRequest
    )

    @PUT("bugs/{bugId}")
    suspend fun updateBugStatus(
        @Path("bugId") bugId: Int,
        @Query("status") status: String
    )
    @GET("notifications/{userId}")
    suspend fun getNotifications(@Path("userId") userId: Int): List<Notification>

    @PUT("notifications/{id}/read")
    suspend fun markAsRead(@Path("id") id: Int)

    @GET("reviews/user/{userId}")
    suspend fun getReviews(
        @Path("userId") userId: Int
    ): List<Review>

    @POST("reviews")
    suspend fun addReview(
        @Body review: Review
    )

    @GET("freelancer-profile/{userId}")
    suspend fun getFreelancerProfile(
        @Path("userId") userId: Int
    ): FreelancerProfile

    @GET("client-profile/{userId}")
    suspend fun getClientProfile(
        @Path("userId") userId: Int
    ): ClientProfile

    @PUT("freelancer-profile")
    suspend fun updateFreelancerProfile(
        @Body profile: FreelancerProfile
    )
    @PUT("client-profile")
    suspend fun updateClientProfile(
        @Body profile: ClientProfile
    )
    @GET("/bids/generate-team/{projectId}")
    suspend fun generateTeam(

        @Path("projectId") projectId: Int,

        @Query("size") size: Int

    ): List<Bid>
@GET("/bids/generate-team/{projectId}")
suspend fun generateTeams(

    @Path("projectId")
    projectId: Int,

    @Query("size")
    size: Int

): List<GeneratedTeam>
    @POST("auth/register")
    suspend fun register(
        @Body user: User
    ): String

    @POST("auth/login")
    suspend fun login(
        @Query("email") email: String
    ): User
    @POST("freelancer-profile")
    suspend fun createFreelancerProfile(
        @Body profile: FreelancerProfile
    )

    @POST("client-profile")
    suspend fun createClientProfile(
        @Body profile: ClientProfile
    )
}