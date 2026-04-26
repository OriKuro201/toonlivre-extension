# ToonLivre Extension para Mihon/Tachiyomi

Extensão não-oficial para o site [ToonLivre.net](https://toonlivre.net) (antigo MangaLivre).

## 📱 APK Pronto para Download

### Última Versão
Clique em [**Releases**](https://github.com/SEU-USUARIO/toonlivre-extension/releases) (acima) e baixe o arquivo `.apk` mais recente.

### Como Instalar
1. Baixe o arquivo APK do **Releases**
2. Transfira para seu celular
3. Abra o **Mihon** → Extensões → clique no **+**
4. Selecione o arquivo APK baixado
5. Pronto! A extensão estará instalada

---

## 🚀 Alternativa: Compilar Automaticamente no GitHub

Este repositório compila automaticamente a extensão usando **GitHub Actions**! Não é necessário instalar nada no seu PC.

### Para Gerar um Novo APK:

1. **Fork este repositório** (botão "Fork" no canto superior direito)
2. Vá na aba **Actions**
3. Clique em **"Build Extension"** → **"Run workflow"**
4. Aguarde ~5 minutos
5. O APK estará disponível em **Releases** ou em **Artifacts**

---

## 🛠️ Ajustando a Extensão

Se os mangás não carregarem (os seletores CSS mudaram no site):

1. Edite o arquivo `src/pt/toonlivre/src/eu/kanade/tachiyomi/extension/pt/toonlivre/ToonLivre.kt`
2. Altere os seletores CSS conforme a estrutura atual do site
3. Commit e push → o GitHub Actions compilará automaticamente

### Como Descobrir os Seletores Corretos:
1. Abra o [toonlivre.net](https://toonlivre.net) no Chrome
2. Aperte **F12** (Ferramentas de Desenvolvedor)
3. Clique no ícone de seletor (🖱️)
4. Passe o mouse sobre o mangá/capítulo
5. Veja a classe CSS no código
6. Atualize no arquivo `.kt`

---

## 📁 Estrutura do Repositório

```
src/pt/toonlivre/
├── build.gradle              # Configuração do build
├── AndroidManifest.xml       # Manifesto Android
├── src/.../ToonLivre.kt      # Código principal
└── res/mipmap-xxhdpi/        # Ícones
```

---

## 📝 Créditos

- Baseado no [Tachiyomi Extensions](https://github.com/tachiyomiorg/extensions)
- Site: [ToonLivre.net](https://toonlivre.net)

---

**Aviso:** Esta é uma extensão não-oficial. O site pode mudar sua estrutura a qualquer momento.
