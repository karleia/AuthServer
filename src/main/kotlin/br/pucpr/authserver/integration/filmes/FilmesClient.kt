package br.pucpr.authserver.integration.filmes

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClientException
import org.springframework.web.client.RestTemplate

@Component
class FilmesClient(
    private val restTemplate: RestTemplate
) {

    fun deleteFilmesToUser(userId: Long) {
        try {
            val url = "http://localhost:8081/filmes/user/$userId"
            restTemplate.delete(url)
        } catch (error: RestClientException) {
            log.error("Problems retrieving filmes", error)
        }
    }

    companion object {
        private val log = LoggerFactory.getLogger(FilmesClient::class.java)
    }
}