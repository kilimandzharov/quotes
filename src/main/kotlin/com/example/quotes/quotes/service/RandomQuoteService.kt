package com.example.quotes.quotes.service

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class RandomQuoteService @Autowired constructor(val quotesProvider: QuotesProvider)  {
    fun getQuoteOfTheDay(): String {
        return this.quotesProvider.getQuotes().random();
    }
}