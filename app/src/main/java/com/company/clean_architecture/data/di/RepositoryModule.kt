package com.company.clean_architecture.data.di

import com.company.clean_architecture.data.repository.ImageRepoImpl
import com.company.clean_architecture.domain.repository.ImageRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindImageRepo(
        imageRepoImpl: ImageRepoImpl
    ): ImageRepo

}