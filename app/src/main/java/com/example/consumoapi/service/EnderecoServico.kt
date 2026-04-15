package com.example.consumoapi.service

import com.example.consumoapi.model.Endereco
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface EnderecoServico {
    @GET("{cep}/json/")
    suspend fun getEnderecoByCep(@Path(value = "cep") cep: String): Endereco

    @GET("{uf}/{cidade}/{rua}/json/")
    suspend fun getEnderecosByUfCidadeRua(
        @Path(value = "uf") uf: String,
        @Path(value = "cidade") cidade: String,
        @Path(value = "rua") rua: String
    ): List<Endereco>


}