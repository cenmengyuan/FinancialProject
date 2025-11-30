package com.xzit.springbootninetestproject.tools;

import com.xzit.springbootninetestproject.entity.AuthorInfo;

/**
 * 用户上下文持有类，使用ThreadLocal存储当前线程下用户的信息
 */
public class AuthorContextHolder {

    // 使用ThreadLocal来存储用户信息，每个线程有独立的副本
    private static final ThreadLocal<AuthorInfo> currentAuthor = new ThreadLocal<>();
    private static final ThreadLocal<String> requestTranceId = new ThreadLocal<>();

    /**
     * 设置当前用户信息
     */
    public static void setCurrentAuthor(AuthorInfo authorInfo) {
        currentAuthor.set(authorInfo);
    }

    /**
     * 获取当前用户信息
     */
    public static AuthorInfo getCurrentAuthor() {
        return currentAuthor.get();
    }

    /**
     * 获取当前用户ID
     */
    public static int getAuthorId() {
        AuthorInfo authorInfo = currentAuthor.get();
        return authorInfo.getId();
    }

    /**
     * 获取当前用户名
     */
    public static String getAuthorUserName() {
        AuthorInfo authorInfo = currentAuthor.get();
        return authorInfo.getUserName();
    }

    /**
     * 设置请求ID（用于链路跟踪）
     */
    public static void setRequestTranceId(String requestId) {
        requestTranceId.set(requestId);
    }

    /**
     * 获取请求ID
     */
    public static String getRequestTranceId() {
        return requestTranceId.get();
    }

    /**
     * 清除所有上下文信息（重要！防止内存泄漏）
     */
    public static void clear() {
        currentAuthor.remove();
        requestTranceId.remove();
    }

}
