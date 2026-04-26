package com.apex.engine

/**
 * AdBlocker - Blocks ads, trackers, and malicious domains
 * Uses built-in filter lists and supports custom rules
 */
class AdBlocker {
    
    // Built-in blocklist patterns (simplified version)
    private val blocklistPatterns = listOf(
        "doubleclick.net",
        "adservice.google.com",
        "googleadservices.com",
        "googlesyndication.com",
        "facebook.com/tr",
        "analytics.google.com",
        "stats.g.doubleclick.net",
        "adsystem.",
        "adserver.",
        "tracking.",
        "telemetry.",
        ".ads.",
        "/ads/",
        "/banner/",
        "/popunder/",
        "/popup/"
    )
    
    // Custom user-defined blocked domains
    private val customBlockedDomains = mutableSetOf<String>()
    
    // Custom user-defined allowed domains (whitelist)
    private val customAllowedDomains = mutableSetOf<String>()
    
    fun shouldBlock(url: String): Boolean {
        // Check whitelist first
        if (customAllowedDomains.any { url.contains(it) }) {
            return false
        }
        
        // Check custom blocklist
        if (customBlockedDomains.any { url.contains(it) }) {
            return true
        }
        
        // Check built-in patterns
        return blocklistPatterns.any { pattern ->
            url.contains(pattern, ignoreCase = true)
        }
    }
    
    fun addBlockedDomain(domain: String) {
        customBlockedDomains.add(domain)
    }
    
    fun removeBlockedDomain(domain: String) {
        customBlockedDomains.remove(domain)
    }
    
    fun addAllowedDomain(domain: String) {
        customAllowedDomains.add(domain)
    }
    
    fun removeAllowedDomain(domain: String) {
        customAllowedDomains.remove(domain)
    }
    
    fun getBlockedDomains(): Set<String> = customBlockedDomains.toSet()
    fun getAllowedDomains(): Set<String> = customAllowedDomains.toSet()
    
    fun clearCustomRules() {
        customBlockedDomains.clear()
        customAllowedDomains.clear()
    }
    
    /**
     * Load filter lists from assets or remote source
     * This is a simplified implementation - in production you would load
     * EasyList, EasyPrivacy, or other standard filter lists
     */
    fun loadFilterLists() {
        // TODO: Load from assets or download from remote source
        // Example sources:
        // - https://easylist.to/easylist.txt
        // - https://easylist.to/easyprivacy.txt
    }
}
