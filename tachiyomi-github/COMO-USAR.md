# 🎯 COMO OBTER O APK - GUIA COMPLETO

## OPÇÃO 1: GitHub Actions (RECOMENDADO - Não precisa instalar nada!)

Você vai criar um repositório no GitHub que compila automaticamente a extensão e gera o APK.

### PASSO A PASSO:

#### 1. Criar Conta no GitHub (se não tiver)
- Acesse https://github.com
- Clique em "Sign up" e crie uma conta grátis

#### 2. Criar Novo Repositório
1. Faça login no GitHub
2. Clique no **+** (canto superior direito) → **New repository**
3. Nome: `toonlivre-extension`
4. Deixe como **Público**
5. Clique em **Create repository**

#### 3. Fazer Upload dos Arquivos

Baixe os arquivos desta pasta `tachiyomi-github` do seu computador:

1. No seu novo repositório GitHub, clique em **"uploading an existing file"**
2. Arraste TODOS os arquivos da pasta `tachiyomi-github`:
   - `.github/workflows/build.yml`
   - `src/pt/toonlivre/...` (toda a pasta)
   - `README.md`
3. Clique em **Commit changes**

#### 4. Executar o Build (Compilar)

1. No repositório, clique na aba **Actions**
2. Clique em **"Build Extension"** (no menu lateral esquerdo)
3. Clique no botão **"Run workflow"** (direita) → **Run workflow**
4. Aguarde de 3 a 5 minutos (fique na página vendo o progresso)

#### 5. Baixar o APK

Quando terminar (marca verde ✓):

**Opção A - Pela aba Actions:**
1. Clique no workflow que acabou de rodar
2. Role para baixo até **Artifacts**
3. Baixe `toonlivre-apk`
4. Extraia o ZIP → você terá o arquivo `.apk`

**Opção B - Pela aba Releases (mais fácil):**
1. Clique na aba **Releases** (ao lado de Pull requests)
2. Baixe o APK diretamente

#### 6. Instalar no Mihon

1. Transfira o APK para seu celular (email, WhatsApp, cabo USB, etc)
2. Abra o **Mihon** no celular
3. Vá em **Extensões** → clique no **+** (botão vermelho)
4. Selecione o arquivo APK
5. Pronto! A extensão ToonLivre estará instalada

---

## OPÇÃO 2: Repositório Keiyoushi (MAIS FÁCIL AINDA!)

Se você não quiser criar repositório, use este método:

### No Celular:
1. Abra o **Mihon**
2. Vá em **Mais (☰)** → **Configurações** → **Extensões**
3. Toque em **Repositórios de extensões**
4. Toque no **+**
5. Digite: `https://raw.githubusercontent.com/keiyoushi/extensions/repo`
6. Volte, atualize a lista de extensões
7. Procure por **"ToonLivre"** (se estiver disponível lá)

Se não encontrar, use a **Opção 1** acima.

---

## OPÇÃO 3: Android Studio (Se você quiser programar)

Se quiser modificar a extensão no PC:

1. Baixe e instale o [Android Studio](https://developer.android.com/studio)
2. Clone o repositório de extensões: `git clone https://github.com/tachiyomiorg/extensions.git`
3. Copie a pasta `toonlivre` para `extensions/src/pt/`
4. Abra no Android Studio
5. Clique em **Build** → **Build APK**

---

## 🆘 PROBLEMAS COMUNS

### "Não encontro o APK nos Releases"
- O workflow ainda está rodando, aguarde 5 minutos
- Ou vá em **Actions** → último workflow → **Artifacts**

### "O APK não instala no celular"
1. Ative **"Fontes desconhecidas"** nas configurações do Android
2. Ou use um gerenciador de arquivos para instalar

### "A extensão instala mas não carrega mangás"
O site mudou a estrutura. Você precisa ajustar os seletores:

1. Abra o [toonlivre.net](https://toonlivre.net) no Chrome do PC
2. Aperte **F12** → clique no ícone de seletor (🖱️ canto superior esquerdo)
3. Passe o mouse sobre um mangá e veja a classe CSS
4. Edite o arquivo `ToonLivre.kt` no GitHub
5. Rode o workflow novamente

---

## 📱 CHECKLIST

- [ ] Criei conta no GitHub
- [ ] Criei repositório `toonlivre-extension`
- [ ] Fiz upload dos arquivos
- [ ] Rodei o workflow Actions
- [ ] Baixei o APK
- [ ] Instalei no Mihon
- [ ] Testei a extensão

---

**DÚVIDAS?** Me pergunte que eu te ajudo! 🤝
