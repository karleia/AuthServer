package br.pucpr.authserver.integration.quotes

import com.fasterxml.jackson.annotation.JsonProperty

data class QuoteResponse(
    val data: List<Quote>
)

data class Quote (
    @JsonProperty("q")
    val text: String,

    @JsonProperty("a")
    val author: String,
)
