#  API de Revenda de Veículos

### Patch notes
```bash
- Adicionada uma rota de webhook que simula o retorno de um direcionamento para pagamento externo.
- Adicionadas classes e tabelas para controle de processos de pagamentos.
- Adicionado fluxo que cancela processos de venda sem confirmação de pagamento por mais de 48h.
- Removido fluxo que cancelava intenções de compra não efetivadas com mais de 48h.
- Scheduller configurado para verificar vencimentos de venda a cada 48h.
- Adicionados manifestos k8s.
```
## ️ Como executar aplicação em sua maquina 

### Via Docker Compose

A aplicação tem um dockerfile para gerar o jar e um docker-compose para subir o container do backend e do banco de dados, portanto é necessário que você tenha docker na máquina. Tendo instalado basta executar o comando abaixo.

```bash
docker compose up --build
```
com o --build ele vai acessar o dockerfile e buildar o jar sem precisar de passos extras.


A API vai ficar disponível em `http://localhost:8080` normalmente, porém para validar os endpoints usei o swagger para expor as rotas e documentar os objetos.

### Via k8s

Esse fluxo considera a utilização do kubernetes via docker desktop (com kubeadm), dessa forma o build da imagem via docker já disponibiliza a imagem para o kubectl.
####
Primeiramente, crie a imagem da aplicação:

```bash
docker build -t revenda-veiculos-api:1.0.0 .
```
Depois, ainda na raíz execute o comando para aplicar os arquivos yml:

```bash
kubectl apply -f k8s/
```
O arquivo api-service já configura um loadbalancer que o docker desktop gerencia sem necessidade de comandos extras, de forma a permitir o acesso via `http://localhost:8080`.
```bash
IMPORTANTE: Se você mudar a versão ou nome da imagem gerada no primeiro passo, é necessário alterar o arquivo api-deployment para refletir essa alteração.
```
Para limpar os pods e as configs do k8s após testar, bastar rodar o seguinte comando:

```bash
kubectl delete -f k8s/
```


---

##  Swagger UI

Após subir a API é só acessar o swagger em:

 **[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

##  Acessar as rotas

As rotas usam spring security e portanto será necessário fazer login na rota do auth

```bash
Os usuários disponíveis são:

cliente
Senha: 123456

vendedor
Senha: 123456
```

![token](./imagens/img.png)

copiar o token (sem aspas) e inserir no canto inferior direito no botão "Authorize"

![auth](./imagens/img2.png)

Ai sim será possível acessar as rotas disponíveis para cada perfil.

Cliente só pode acessar vitrine (lista de veiculos a venda) e inserir uma intenção de compra.

Vendedor pode acessar todas as rotas menos inserir intenção de compra. (porém pode ver intenções de compra cadastradas e transformar em pedidos de venda) 

##  Funcionamento da aplicação

Inicialmente tinha considerado que por se tratar de um microserviço já viria um usuário autenticado para a rota da API, porém para fins didáticos inclui uma rota de autenticação (até para poder configurar o security).
Como é um produto caro, não tratei a aplicação como um marketplace mas sim como um intermediário.
Usuário cliente pode visualizar os carros disponiveis e indicar que quer comprar um carro, o vendedor precisa ter o contato com o cliente e confirmar (por exemplo pegar dados do cartão ou gerar o pix, coisa que deixei fora do escopo) antes de efetivar a compra.
Usuário vendedor cadastra e altera veículos, pode acessar histórico de movimentação, lista de carros vendidos e de intenções de compra.

Existe um endpoint de webhook que aguardo um retorno de uma tentativa de pagamento para finalizar, aguardar ou cancelar a compra. Processos sem confirmação de pagamento por mais de 48h são cancelados.
