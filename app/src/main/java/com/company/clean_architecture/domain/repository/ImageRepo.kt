package com.company.clean_architecture.domain.repository

import com.company.clean_architecture.domain.model.DomainModel

interface ImageRepo {
    suspend fun getImageList(q: String): Result<List<DomainModel>>
}