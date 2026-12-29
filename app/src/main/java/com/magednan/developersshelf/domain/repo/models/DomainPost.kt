package com.magednan.developersshelf.domain.repo.models

import kotlinx.serialization.Serializable

@Serializable
data class DomainPost(  val id:Int,
                        val title :String,
                        val description:String?=null,
                        val  coverImage:String?= null,
                        val publishedAt:String?=null,
                        val url:String?=null,
                        val readablePublishDate:String?=null,
                        val bodyMarkdown: String? = null,
                        val user: DomainUser? =null)