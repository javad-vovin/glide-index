package com.example.glideindex

import android.content.Context
import com.android.volley.toolbox.Volley
import com.bumptech.glide.Glide
import com.bumptech.glide.GlideBuilder
import com.bumptech.glide.Registry
import com.bumptech.glide.annotation.Excludes
import com.bumptech.glide.annotation.GlideModule
import com.bumptech.glide.integration.volley.VolleyLibraryGlideModule
import com.bumptech.glide.integration.volley.VolleyUrlLoader
import com.bumptech.glide.load.DecodeFormat
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.engine.cache.LruResourceCache
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator
import com.bumptech.glide.load.model.GlideUrl
import com.bumptech.glide.module.AppGlideModule
import com.bumptech.glide.request.RequestOptions
import java.io.InputStream

@GlideModule
@Excludes(VolleyLibraryGlideModule::class)
class CustomGlideModule : AppGlideModule() {
    override fun isManifestParsingEnabled(): Boolean = true

    override fun applyOptions(
        context: Context,
        builder: GlideBuilder,
    ) {
        super.applyOptions(context, builder)
        val memorySizeCalculator =
            MemorySizeCalculator
                .Builder(context)
                .setMaxSizeMultiplier(0.125f)
                .setLowMemoryMaxSizeMultiplier(0.1f)
                .build()
        builder
            .setDiskCache(null)
            .setMemoryCache(LruResourceCache(memorySizeCalculator.memoryCacheSize.toLong()))
        builder.setDefaultRequestOptions(
            RequestOptions()
                .format(DecodeFormat.PREFER_ARGB_8888)
                .diskCacheStrategy(DiskCacheStrategy.NONE),
        )
    }

    override fun registerComponents(
        context: Context,
        glide: Glide,
        registry: Registry,
    ) {
        // create a custom volley image queue
        registry.replace(
            GlideUrl::class.java,
            InputStream::class.java,
            VolleyUrlLoader.Factory(Volley.newRequestQueue(context)),
        )
    }
}
