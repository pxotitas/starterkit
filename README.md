<p align="center"><img src="assets/banner.png" alt="starterkit"></p>

# Documentação do StarterKit

O StarterKit dá um kit pros jogadores novos na primeira vez que entram. Cada IP recebe uma vez e cada conta recebe uma vez, então trocar de IP ou criar outra conta não rende kit extra.

[Read in English](https://github.com/pxotitas/starterkit/tree/docs)

- [Configuração](configuracao.md)
- [Comandos e permissões](comandos.md)

## Requisitos

- Paper 26.3
- Java 25
- Internet na primeira inicialização, pra o Paper baixar a biblioteca padrão do Kotlin

## Instalação

1. Coloque o `starterkit-1.0.0.jar` em `plugins/`.
2. Reinicie o servidor.
3. Se quiser outro kit, edite `plugins/StarterKit/config.yml` e rode `/starterkit reload`.

## O kit padrão

- Espada, machado, pá e enxada de pedra
- Picareta de ferro
- 96 pães (um pack e meio)

## Como funciona

1. Um jogador entra.
2. Se o IP ou a conta dele já pegou o kit, nada acontece.
3. Se não, os dois são marcados em `plugins/StarterKit/claims.yml` e o kit chega um segundo depois.
4. O que não couber no inventário cai no chão, nos pés do jogador.

Funciona bem junto com o [IPGuard](https://github.com/pxotitas/ipguard), mas não precisa dele.
