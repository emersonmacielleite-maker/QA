#language: pt

  Funcionalidade: login
    Como funcionaquero
    Quero acessar os sistemas
  Para aproveitar dos beneficios

  Cenario: usuario e senha
    Dado que possuo usuario e senha
    Quando clico
    Então resultado apresenta OK

  Cenario: preencher errado
    Dado que tenho usuario e senha
    E preencho errado
    Quando clico em salva
    Então aparece a mensagem de erro