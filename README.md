# 📚 Progetto Biblioteca

Un'applicazione Java con interfaccia grafica per la gestione di una piccola biblioteca. Include funzionalità di login, aggiunta e ricerca dei libri, con persistenza su file.

---

## 🧪 Analisi del Progetto

### 🔐 BibliotecaLogin

- L'interfaccia di login permette l'inserimento di **nome utente** e **password**.
- Pulsante **ENTRA** per effettuare l'accesso.
- Se le credenziali sono corrette (`utente` / `utente`), si accede al menu principale.
- In caso contrario, viene visualizzato un **messaggio di errore**.

---

### 🏠 BibliotecaMenu

- Mostra due opzioni principali:
  - `AGGIUNGI UN LIBRO`
  - `RICERCA UN LIBRO`
- Visualizza l'elenco dei libri disponibili all'interno di un campo di testo.
- Ogni pulsante apre rispettivamente:
  - `BibliotecaAggiungiLibro`
  - `BibliotecaRicercaLibro`

---

### ➕ BibliotecaAggiungiLibro

- Permette l'inserimento di un nuovo libro nei seguenti campi:
  - Titolo
  - Autore
  - ISBN
  - Genere
  - Quantità
- Il pulsante **AGGIUNGI**:
  - Esegue controlli sui dati inseriti.
  - Aggiunge il libro al file `libri.txt`.

---

### 🔍 BibliotecaRicercaLibro

- L'utente può cercare un libro tra quelli registrati.
- Cliccando su **AVVIA LA RICERCA LIBRO**, vengono analizzati i dati nel file `libri.txt`.
- I risultati vengono mostrati nella **JTextArea** dell’interfaccia.

---

## 🔑 Credenziali di Accesso

- **Nome utente:** `utente`
- **Password:** `utente`

---

## 🖼️ Interfaccia Grafica

Per una preview grafica del design dell'app, consulta il prototipo su Figma:

👉 [Visualizza il progetto su Figma](https://www.figma.com/design/6ezdyXfj7V28Aopua9piJJ/Progetto-Biblioteca-Informatica-APP-Figma?node-id=0%3A1&t=VvQknI17Pn2IzHYX-1)

---

## 📊 Diagramma UML

![Diagramma UML](./uml.png)

Il diagramma UML mostra le relazioni principali tra le classi e componenti dell'applicazione.

---

## 🗂️ File di persistenza

- Tutti i libri sono salvati nel file `libri.txt` nel formato testuale.
- Ogni operazione di aggiunta o ricerca avviene leggendo/scrivendo su questo file.

---

## 🚀 Tecnologie Utilizzate

- **Java**
- **Swing** (per l'interfaccia grafica)
- **File I/O** (per salvataggio e lettura dati)