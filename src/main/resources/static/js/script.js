document.getElementById('formPodcast').addEventListener('submit', function(event) {
    event.preventDefault();

    const nomeEpisodio = document.getElementById('nomeEpisodio').value;

    // Validação do Front-end
    if (nomeEpisodio.trim() === "") {
        alert("Erro: O campo Nome do Episódio é obrigatório.");
        return;
    }

    // Pega todos os dados que você digitou na tela e empacota
    const podcastData = {
        produtor: document.getElementById('produtor').value,
        nomeEpisodio: nomeEpisodio,
        numeroEpisodio: document.getElementById('numeroEpisodio').value,
        duracao: document.getElementById('duracao').value,
        urlRepo: document.getElementById('urlRepo').value
    };

    // Manda o pacote para o nosso Controlador Java via requisição POST
    fetch('/api/podcasts', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(podcastData)
    })
    .then(response => {
        if(response.ok) {
            alert("SUCESSO ABSOLUTO! O Java pegou os dados e salvou no MySQL!");
            document.getElementById('formPodcast').reset(); // Limpa a tela
        } else {
            alert("Vish, deu algum erro ao tentar salvar.");
        }
    })
    .catch(error => {
        console.error('Erro:', error);
        alert("Erro de conexão com o servidor.");
    });
});
