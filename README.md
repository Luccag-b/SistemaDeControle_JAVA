# ⏱️ Sistema de Controle de Expediente

Sistema simples desenvolvido em **Java** para calcular o **saldo de horas de trabalho** com base no horário de entrada, carga horária diária e horário real de saída.

O programa informa:

* horário de entrada
* horário de saída previsto
* horário de saída real
* saldo de horas (extra ou faltante)

O sistema é executado **via terminal** e utiliza as bibliotecas modernas de **data e hora do Java (`java.time`)**.

---

# 🚀 Funcionalidades

* Registro do horário de entrada
* Definição da carga horária diária
* Registro do horário real de saída
* Cálculo automático do horário de saída previsto
* Cálculo de saldo de horas
* Identificação de **hora extra** ou **hora faltante**

---

# 🛠️ Tecnologias Utilizadas

* **Java**
* **Java Time API**

  * `LocalTime`
  * `Duration`
  * `DateTimeFormatter`
* **Scanner (entrada de dados pelo terminal)**

---

# 📂 Estrutura do Projeto

```
SistemaControleExpediente
│
├── src
│   └── Main.java
│
└── SistemaControleExpediente.iml
```

O projeto possui uma classe principal chamada **Main**, responsável por executar toda a lógica do sistema.

---

# 💻 Como Executar o Projeto

### 1️⃣ Clone o repositório

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

### 2️⃣ Abra o projeto no IntelliJ IDEA (ou outra IDE Java)

### 3️⃣ Execute a classe

```
Main.java
```

---

# 📊 Exemplo de Uso

```
Digite Horário de entrada (HH:mm): 08:00
Digite sua carga horária (em HORAS): 8
Digite Horário real de saída: 17:00
```

Saída do sistema:

```
Horário Entrada: 08:00
Horário Saída Previsto: 16:00
Horário Saída: 17:00
Saldo de horas: +1h 0min
```

O sistema identifica automaticamente se houve:

* **hora extra (+)**
* **hora faltante (-)**
* **saldo zerado**

---

# 🧠 Lógica do Sistema

O cálculo é feito comparando o **horário de saída previsto** com o **horário de saída real**.

O sistema usa:

* `LocalTime` para manipular horários
* `Duration` para calcular diferença entre horários
* `DateTimeFormatter` para padronizar entrada no formato `HH:mm`

A diferença entre os horários determina o **saldo final de horas**. 

---

# 📚 Aprendizados com o Projeto

Este projeto pratica conceitos importantes de Java:

* manipulação de horários
* entrada de dados no terminal
* lógica condicional
* cálculo de duração entre horários
* uso da API moderna de data e tempo do Java

---

# 👨‍💻 Autor

**Lucca G**

GitHub:
[https://github.com/Luccag-b](https://github.com/Luccag-b)

---

⭐ Se este projeto te ajudou ou serviu de aprendizado, considere dar um **Star no repositório**.

