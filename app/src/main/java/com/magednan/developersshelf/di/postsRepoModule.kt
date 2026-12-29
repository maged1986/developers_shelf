package com.magednan.developersshelf.di

import com.magednan.developersshelf.data.repo.PostsRepoImpl
import com.magednan.developersshelf.domain.repo.PostsRepo
import org.koin.dsl.module

val postsRepoModule= module {
    single <PostsRepo>{ PostsRepoImpl(get(),get()) }
}