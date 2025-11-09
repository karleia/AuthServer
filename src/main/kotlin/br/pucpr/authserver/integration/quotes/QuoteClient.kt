package br.pucpr.authserver.integration.quotes

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClientException
import org.springframework.web.client.RestTemplate

@Component
class QuoteClient {
    fun randomQuote(): Quote? =
        try {
            val array = RestTemplate().getForObject(
                "https://zenquotes.io/api/quotes",
                Array<Quote>::class.java
            )
            val response = QuoteResponse(data = array?.toList() ?: emptyList())
            response.data.randomOrNull()
        } catch (error: RestClientException ) {
            log.error("Problems retrieving random quote", error)
            null
        }

    companion object {
        private val log = LoggerFactory.getLogger(QuoteClient::class.java)
    }
}