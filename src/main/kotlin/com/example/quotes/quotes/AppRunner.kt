package com.example.quotes.quotes

import com.example.quotes.quotes.service.RandomQuoteService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.stereotype.Component


@Component
class AppRunner @Autowired constructor (val randomQuoteService: RandomQuoteService): ApplicationRunner {
    override fun run(args: ApplicationArguments) {
       print(randomQuoteService.getQuoteOfTheDay())
    }
}