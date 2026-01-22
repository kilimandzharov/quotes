package com.example.quotes.quotes.service

import com.example.quotes.quotes.configuration.QuotesConfiguration
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Repository

@Repository
class QuotesProvider @Autowired constructor(val quotesConfiguration: QuotesConfiguration) {
    fun getQuotes() = quotesConfiguration.quotes
}