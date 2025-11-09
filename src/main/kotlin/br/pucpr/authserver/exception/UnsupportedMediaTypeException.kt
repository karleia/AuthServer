package br.pucpr.authserver.exception

import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatus.NOT_FOUND
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
class UnsupportedMediaTypeException(
    message: String = "Unsupported media type",
    cause: Throwable? = null
) : IllegalArgumentException(message, cause) {
    constructor(vararg types: String, cause: Throwable? = null) :
            this("Unsupported media type. Supported type = ${types.toList()}", cause )
}