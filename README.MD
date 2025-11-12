## 🛡️ Padrão de Projeto: Proxy de Proteção em Conta Bancária

Este projeto demonstra a implementação do padrão de projeto estrutural __Proxy__ em Java, especificamente um __Proxy de Proteção (Protection Proxy)__, para controlar o acesso à operação de saque (`sacar`) de uma conta bancária.

***

### 💡 O Que é o Padrão Proxy?

O padrão __Proxy__ fornece um substituto ou um __placeholder__ para outro objeto para controlar o acesso a ele. Ele atua como um intermediário que possui a mesma interface do objeto real.

__Tipos de Proxy__

Existem vários tipos, sendo o implementado aqui o:

- __Proxy de Proteção (Protection Proxy)__: Controla o acesso ao objeto real, permitindo ou negando a execução de operações com base em permissões ou nível de acesso.

***

### 🎯 Objetivo Principal

O objetivo é adicionar uma __camada de segurança e controle de acesso__ à funcionalidade crítica de saque de uma conta bancária, sem modificar o código da classe de conta real.

***

### 🛠️ Estrutura do Projeto

O código está organizado em três componentes principais, que refletem os papéis do Padrão Proxy:

__1. Interface Comum (Subject)__
- `negocio.ContaBancaria`:<br>
    - Define o contrato (`depositar`, `sacar`, `getSaldo`) que deve ser implementado tanto pelo objeto real quanto pelo proxy.

__2. Objeto Real (Real Subject)__
- `negocio.ContaBancariaReal`: <br>
    - Contém a lógica de negócio principal (o saldo e as operações de depósito/saque).
    - Implementa a interface `ContaBancaria`.

__3. Objeto Proxy (Proxy)__
- `negocio.ProxySegurancaConta`:
    - Implementa a mesma interface `ContaBancaria`.
    - __Encapsula__ uma instância do objeto real (`ContaBancariaReal`).
    - __Intercepta__ as chamadas de método para injetar a lógica de segurança.

__Lógica de Proteção__: O método `sacar()` no proxy verifica o `nivelAcesso`. Se o nível for `ADMIN`, a operação é delegada ao objeto real (`ContaBancariaReal`). Caso contrário, o acesso é negado antes que a conta real seja tocada.    

![Texto Alternativo](img/acessoNegado.png)

***

### 🚀 Demonstração (`apresentacao.Main`)

O programa principal demonstra como o cliente interage apenas com a interface `ContaBancaria`, mas obtém comportamentos diferentes dependendo se está usando o objeto real ou o proxy, e qual nível de acesso está configurado no proxy.

#### Cenário de Teste:

__1. Usuário ADMIN (Autorizado)__: O `ProxySegurancaConta` permite a execução do método `sacar()`.

__2. Usuário CLIENTE (Não Autorizado)__: O `ProxySegurancaConta` bloqueia a chamada ao método `sacar()`, implementando a proteção.

    proxyAdmin.sacar(200); // OK
    proxyCliente.sacar(200); // Bloqueado pelo Proxy

***