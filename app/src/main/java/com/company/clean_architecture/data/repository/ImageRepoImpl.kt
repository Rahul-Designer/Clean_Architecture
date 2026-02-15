package com.company.clean_architecture.data.repository

import android.util.Log
import com.company.clean_architecture.data.remote.ApiService
import com.company.clean_architecture.domain.model.DomainModel
import com.company.clean_architecture.domain.repository.ImageRepo
import javax.inject.Inject

class ImageRepoImpl @Inject constructor(
    private val apiService: ApiService
) : ImageRepo {

    override suspend fun getImageList(q: String): Result<List<DomainModel>> {
        return try {
            val response = apiService.getImages(query = q)
            val listOfDomainModel = response.hits.map { DomainModel(it.largeImageURL) }
            Log.d("response",listOfDomainModel.toString())
            Result.success(listOfDomainModel)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}