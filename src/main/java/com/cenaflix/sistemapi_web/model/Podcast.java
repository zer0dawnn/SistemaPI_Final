package com.cenaflix.sistemapi_web.model;

import jakarta.persistence.*;

@Entity
@Table(name = "podcasts")
public class Podcast {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String produtor;
    private String nomeEpisodio;
    private Integer numeroEpisodio;
    private String duracao;
    private String urlRepo;

    // GERANDO OS GETTERS E SETTERS AUTOMATICAMENTE:
    // 1. Clique aqui nesta linha em branco.
    // 2. Aperte as teclas "Alt + Insert" (ou clique com botão direito e vá em "Insert Code").
    // 3. Escolha "Getter and Setter".
    // 4. Marque a caixinha lá em cima para selecionar todas as variáveis e clique em "Generate".

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProdutor() {
        return produtor;
    }

    public void setProdutor(String produtor) {
        this.produtor = produtor;
    }

    public String getNomeEpisodio() {
        return nomeEpisodio;
    }

    public void setNomeEpisodio(String nomeEpisodio) {
        this.nomeEpisodio = nomeEpisodio;
    }

    public Integer getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(Integer numeroEpisodio) {
        this.numeroEpisodio = numeroEpisodio;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    public String getUrlRepo() {
        return urlRepo;
    }

    public void setUrlRepo(String urlRepo) {
        this.urlRepo = urlRepo;
    }
}
