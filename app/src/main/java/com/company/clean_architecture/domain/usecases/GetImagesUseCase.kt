package com.company.clean_architecture.domain.usecases

import com.company.clean_architecture.domain.model.DomainModel
import com.company.clean_architecture.domain.repository.ImageRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetImagesUseCase @Inject constructor(
    private val repository: ImageRepo
) {

    operator fun invoke(q: String) = flow<Result<List<DomainModel>>> {
        val response = repository.getImageList(q)
        emit(response)
    }.catch {
        emit(Result.failure(it))
    }.flowOn(Dispatchers.IO)

}