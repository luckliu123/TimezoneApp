package com.timezoneapp

import java.io.File

/**
 * 媒体文件检测工具类
 */
object MediaFileUtils {

    private val IMAGE_EXTENSIONS = listOf(
        ".jpg", ".jpeg", ".png", ".gif", ".bmp", ".webp", ".heic", ".heif"
    )

    private val VIDEO_EXTENSIONS = listOf(
        ".mp4", ".avi", ".mov", ".wmv", ".flv", ".mkv", ".webm", ".3gp"
    )

    /**
     * 判断文件是否为媒体文件（图片或视频）
     */
    fun isMediaFile(file: File): Boolean = isMediaFileName(file.name)

    /**
     * 根据文件名判断是否为媒体文件
     */
    fun isMediaFileName(fileName: String): Boolean {
        val lowerName = fileName.lowercase()
        return IMAGE_EXTENSIONS.any { lowerName.endsWith(it) } ||
               VIDEO_EXTENSIONS.any { lowerName.endsWith(it) }
    }
}
