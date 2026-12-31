<div align="center">

<img src="docs/hero.svg" alt="Meta do Dia — quanto você precisa ganhar hoje para pagar as contas e bater as metas" width="100%">

<br>

<a href="https://meta-do-dia-apk.lovable.app"><img src="docs/btn-baixar.svg" alt="Baixar o app grátis" height="52"></a>
&nbsp;
<a href="https://meta-do-dia-apk.lovable.app"><img src="docs/btn-site.svg" alt="Site oficial" height="52"></a>
&nbsp;
<a href="download/"><img src="docs/btn-apk.svg" alt="APK neste repositório" height="52"></a>

<br><br>

![versão](https://img.shields.io/badge/versão-2.9.2-f5c518?style=for-the-badge&labelColor=2b1146)
![android](https://img.shields.io/badge/Android-7.0%2B-22c55e?style=for-the-badge&logo=android&logoColor=white&labelColor=2b1146)
![offline](https://img.shields.io/badge/100%25-offline-3b82f6?style=for-the-badge&labelColor=2b1146)
![idiomas](https://img.shields.io/badge/idiomas-8-ec4899?style=for-the-badge&labelColor=2b1146)
![moedas](https://img.shields.io/badge/moedas-17-a855f7?style=for-the-badge&labelColor=2b1146)

</div>

<br>

<img src="docs/h-sobre.svg" alt="01 · O que é o Meta do Dia" width="100%">

**Meta do Dia** é um app de organização financeira em **pixel art 16 bits** feito para quem ganha por dia: lojistas, ambulantes, vendedores, autônomos e também quem é CLT e quer sair do aperto.

Você cadastra suas **contas** (aluguel, luz, financiamento, cartão, boleto…) e suas **metas** (viagem, reserva, compra). O app faz a conta por você e mostra **um único número: quanto você precisa ganhar hoje**. Cada venda enche a barra dourada. Quando ela passa de 100%, a tela comemora com confete e carrinhos azuis.

<table>
<tr>
<td width="62%" valign="top">

### Por que ele resolve o problema
- 🟨 **Uma meta por dia, não um boleto gigante no fim do mês.** R$ 1.200 de aluguel daqui a 12 dias vira R$ 100 por dia.
- 🟩 **Usa o dinheiro que você já tem.** O saldo dos bancos e o dinheiro vivo cobrem primeiro as contas que vencem antes. A meta só cobra o que falta.
- 🟦 **Sem planilha e sem cadastro.** Tudo fica no seu celular, funciona sem internet e não pede login.
- 🟪 **Dá vontade de abrir.** XP, níveis, personagens, conquistas e uma comemoração toda vez que a meta é batida.

</td>
<td width="38%" align="center">
<img src="docs/meta-batida.gif" alt="Animação de meta batida" width="260">
<br><sub><b>META BATIDA!</b> — confete e carrinhos ao passar de 100%</sub>
</td>
</tr>
</table>

<br>

<img src="docs/h-telas.svg" alt="02 · Telas do app" width="100%">

<div align="center">
<img src="docs/telas.png" alt="Telas Hoje, Contas, Agenda, Resumo, Gastos e Perfil" width="100%">
</div>

<br>

<img src="docs/h-funciona.svg" alt="03 · Como funciona" width="100%">

```
  CONTAS + METAS ─────► quanto ainda falta em cada uma
         │
         ▼
  SALDO DOS BANCOS ───► cobre primeiro as que vencem antes
         │
         ▼
  DIAS ATÉ VENCER ────► divide o que sobrou pelos dias
         │
         ▼
  ★ META DE HOJE ★ ───► soma de tudo, arredondada para cima
```

**1. A meta diária.** Para a próxima parcela de cada conta e de cada meta com prazo, o app olha quanto ainda falta (descontando o que já está guardado) e divide pelos **dias que restam até o vencimento**. A soma de tudo é a meta do dia. A data de cadastro de cada conta fica registrada, então a meta **não sobe sozinha** de um dia para o outro. Vendas, ganhos e gastos do dia só mexem na meta **ao encerrar o dia**.

**2. O dinheiro que você já tem.** O saldo de todos os bancos (inclusive o *Dinheiro vivo*) é distribuído automaticamente, cobrindo primeiro as contas que vencem antes. Você também pode **separar à mão** um valor para uma conta específica.

**3. Vendas e ganhos.** Cada venda, salário, comissão ou renda extra entra em um banco. O app mostra o saldo antes e depois (*"Nubank: tinha R$ 905 → agora R$ 950"*). Na **venda casada**, o custo da peça é descontado e o lucro aparece separado.

**4. Encerrar o dia.** Ao tocar em **ENCERRAR META DO DIA**, o dinheiro do dia é depositado em cada conta e meta:
- **Bateu a meta:** cada conta recebe a parte do dia, e o lucro completa **as que vencem antes**.
- **Vendeu menos que a meta:** o dinheiro vai só para **as contas mais próximas**.
- **Gastou:** o valor sai primeiro da conta **mais distante** e vai chegando até a mais próxima.
- Se as próximas parcelas já estão cobertas, o saldo adianta as seguintes. Quanto mais guardado, menor a meta do dia seguinte.
- **Organizar dinheiro** (novo na 2.9): quem vem de uma versão antiga tem o dinheiro já guardado reorganizado nessa mesma ordem ao abrir o app, com um aviso do antes e depois. O botão também fica em **CONTAS/METAS**, com opção de desfazer.

**5. Pagar a conta.** Na hora de pagar, o app pergunta de qual banco saiu. Se você pagar menos, o restante fica pendente. Se pagar mais, a diferença é abatida da próxima parcela.

<br>

<img src="docs/h-recursos.svg" alt="04 · Recursos" width="100%">

<table>
<tr>
<td valign="top" width="33%">

**💰 Dinheiro**
- Meta diária automática
- Contas mensais, semanais, a cada 2 semanas ou em semanas escolhidas do mês
- Parcelas pelo total ou pelo valor da parcela
- Vários bancos + Dinheiro vivo
- Transferência entre bancos
- Gastos pessoais e **da loja** (fornecedor, peças, estoque)
- Salário por dia útil, adiantamento, comissão, renda extra
- Leitura de **código de barras** de boletos

</td>
<td valign="top" width="33%">

**📅 Organização**
- Agenda pessoal e **agenda da loja**
- Dias bons em verde, ruins em vermelho
- Confirmação de recebimentos
- Histórico de mudanças da meta
- Melhores e piores dias
- Lembretes às 20h e às 22h, mesmo com o app fechado
- Backup e restauração
- **Widgets da tela inicial** em 5 tamanhos (versão Completa)
- Relatórios

</td>
<td valign="top" width="33%">

**🎮 Diversão**
- XP e níveis que liberam itens
- 15+ personagens em pixel art
- Acessórios, roupas, pets e efeitos de toque
- Fundos temáticos (Floresta e outros)
- Comemoração com veículos e enfeites
- Conquistas ao lado do nome
- Assistente (bot) com regras, **sem IA**
- 8 idiomas e 17 moedas

</td>
</tr>
</table>

**Versões**

| Versão | Para quem | Limites |
|---|---|---|
| **Meta do Dia (Completo)** v2.9.2 | Uso sem limites | Nenhum |
| **Meta do Dia Básico** v1.9.2 | Porta de entrada | 5 contas, 1 meta, 2 bancos |
| **Meta do Dia Demo** v2.9.2 | Conhecer o app | Cada uso dura 25 minutos |

<br>

<img src="docs/h-baixar.svg" alt="05 · Como baixar e instalar" width="100%">

O app é **gratuito** e distribuído pelo site oficial, fora da Google Play.

1. **Baixe o APK** no site oficial: **https://meta-do-dia-apk.lovable.app**
   (ou na pasta [`download/`](download/) deste repositório).
2. Abra o arquivo baixado. Se o Android avisar, toque em **Configurações → Permitir desta fonte** (o navegador precisa ter permissão para *instalar apps desconhecidos*).
3. Toque em **Instalar** e depois em **Abrir**.
4. Faça o cadastro rápido: perfil, bancos, contas e metas. No fim, um tutorial mostra cada parte do app.

> [!IMPORTANT]
> **Já tem uma versão anterior?** Instale a 2.9.2 por cima, **sem desinstalar**. Ela foi assinada com a chave antiga autorizando a chave oficial da RicStudios. Por segurança, gere antes um backup em **Perfil → Backup dos dados**.

<details>
<summary><b>Conferir a assinatura do APK (opcional)</b></summary>

```bash
apksigner verify --print-certs Meta-do-Dia-v2.9.2.apk
# SHA-256 do certificado oficial:
# 83:59:B8:DD:B0:6B:91:A3:D9:12:59:BA:45:A5:0B:4C:EF:42:BF:BA:D5:DF:9D:D1:70:56:AE:CE:B3:48:44:0B
```
</details>

<br>

<img src="docs/h-feito.svg" alt="06 · Como foi feito" width="100%">

O Meta do Dia nasceu de uma necessidade real: o dono de uma loja de peças automotivas queria saber, todo dia, quanto precisava vender para pagar o aluguel, o carro e as contas da casa. Uma barra dourada de meta virou um app completo.

| Camada | Como é feita |
|---|---|
| **App** | Um único arquivo HTML (~500 KB) com HTML, CSS e **JavaScript puro**, sem frameworks e sem dependências |
| **Visual** | Pixel art 16 bits feita em CSS e `<canvas>`, com a fonte *Press Start 2P* embutida |
| **Dados** | `localStorage` no próprio aparelho. Nada vai para servidor |
| **Idiomas** | Dicionário próprio com 8 idiomas (pt, en, es, zh, ja, ko, it, ar) |
| **Android** | *Wrapper* WebView em Java, compilado **sem Gradle**: `aapt2` → `javac` → `d8` → `zipalign` → `apksigner` / `bundletool` |
| **Notificações** | Ponte JavaScript → Java (`AndroidApp.schedule`) que agenda alarmes nativos e os recria após reiniciar o celular |
| **Câmera** | `BarcodeDetector` para ler o código de barras dos boletos |
| **Patrocínio** | O app lê um `patrocinio.json` público do site e mostra o card patrocinado |
| **Testes** | Cenários automatizados com Playwright para a meta diária, o encerramento do dia e os pagamentos |

Projeto da **RicStudios**, desenvolvido com a ajuda do **Claude** (Anthropic) como parceiro de programação. Cada versão passou por testes automáticos antes de virar APK.

<br>

<img src="docs/h-estrutura.svg" alt="07 · Estrutura do projeto" width="100%">

```
meta-do-dia/
├── app/
│   ├── meta-do-dia.html          ← o app completo (abre direto no navegador)
│   ├── meta-do-dia-basico.html   ← versão Básica
│   └── meta-do-dia-demo.html     ← demo de 25 minutos
├── android/
│   ├── src/br/com/metadodia/app/ ← MainActivity, alarmes e ponte JS
│   ├── res/                      ← ícones e temas
│   ├── AndroidManifest.xml
│   ├── variantes/{basico,demo}/  ← manifestos das outras versões
│   └── build.sh                  ← gera APK e AAB sem Gradle
├── download/                     ← APKs prontos para instalar
├── loja/                         ← política de privacidade, textos e artes da loja
└── docs/                         ← imagens deste README
```

> [!TIP]
> Quer só ver o app funcionando? Baixe `app/meta-do-dia.html` e abra no navegador do computador ou do celular.

<br>

<img src="docs/h-compilar.svg" alt="08 · Compilar o APK" width="100%">

Para quem quer gerar o APK a partir do código (Ubuntu/Debian):

```bash
sudo apt install openjdk-17-jdk-headless aapt2 apksigner zipalign dalvik-exchange zip unzip
# coloque em android/tools/: android-34.jar (android.jar da API 34) e bundletool.jar

cd android
KS=sua-chave.jks KP='sua-senha' AL=seu-alias VC=22 VN=2.9.2 bash build.sh                 # completo
KS=sua-chave.jks KP='sua-senha' AL=seu-alias VC=11 VN=1.9.2 VARIANTE=basico bash build.sh  # básico
KS=sua-chave.jks KP='sua-senha' AL=seu-alias VC=22 VN=2.9.2 VARIANTE=demo bash build.sh    # demo
```

A saída fica em `android/build/`. A chave de assinatura **nunca** vai para o repositório (veja o `.gitignore`).

<br>

<img src="docs/h-patrocinio.svg" alt="09 · Patrocínio" width="100%">

O app tem um espaço de patrocínio nas abas **Hoje** e **Gastos**. Ele aparece para quem controla vendas e contas todos os dias: lojistas, vendedores e autônomos. A arte é trocada pelo site, **sem atualizar o app**.

<details>
<summary><b>Formato do <code>patrocinio.json</code></b></summary>

```json
{
  "itens": [
    {
      "id": "minha-marca",
      "nome": "Minha Marca",
      "texto": "Frase curta da oferta.",
      "img": "https://.../banner.png",
      "link": "https://wa.me/5531999999999",
      "botao": "QUERO SABER",
      "cor": "#22c55e",
      "onde": ["hoje", "gastos"],
      "inicio": "2027-01-01",
      "fim": "2027-01-31"
    }
  ]
}
```
</details>

📩 **Quer anunciar?** Fale com a gente: **metadodia00@gmail.com**

<br>

<img src="docs/h-autor.svg" alt="10 · Quem fez" width="100%">

<div align="center">

<a href="https://ricstudios.vercel.app"><img src="docs/ricstudios.jpg" alt="RicStudios — Sites e apps que trazem clientes" width="100%"></a>

**RicStudios** cria sites, apps e sistemas para negócios que querem vender mais.
Ouvimos o seu plano, montamos a solução do seu jeito e entregamos rápido, já integrado ao que você usa.

[**Ver portfólio →**](https://ricstudios.vercel.app) &nbsp;·&nbsp; [**Site do Meta do Dia**](https://meta-do-dia-apk.lovable.app) &nbsp;·&nbsp; 📩 metadodia00@gmail.com

<sub>© 2026 RicStudios. Todos os direitos reservados. Veja <a href="LICENSE">LICENSE</a>.</sub>

</div>
