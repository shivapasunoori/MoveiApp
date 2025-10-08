package com.venya.core_network.dto

import com.google.gson.annotations.SerializedName

data class MovieDto(

	@field:SerializedName("createdAt")
	val createdAt: Int? = null,

	@field:SerializedName("cast")
	val cast: List<String?>? = null,

	@field:SerializedName("duration_minutes")
	val durationMinutes: Int? = null,

	@field:SerializedName("release_date")
	val releaseDate: Long? = null,

	@field:SerializedName("director")
	val director: String? = null,

	@field:SerializedName("genre")
	val genre: List<String?>? = null,

	@field:SerializedName("rating")
	val rating: Rating? = null,

	@field:SerializedName("poster_url")
	val posterUrl: String? = null,

	@field:SerializedName("description")
	val description: String? = null,

	@field:SerializedName("id")
	val id: String? = null,

	@field:SerializedName("title")
	val title: String? = null,

	@field:SerializedName("box_office_usd")
	val boxOfficeUsd: Int? = null
)

data class Rating(

	@field:SerializedName("imdb")
	val imdb: Double? = null
)
