package com.example.quotes.quotes.configuration

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component

@Component
@ConfigurationProperties(prefix = "app")
class QuotesConfiguration {
    lateinit var quotes: MutableList<String>
}