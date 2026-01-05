# LLM Document Decision System (Semantic RAG)

A Java-based **Retrieval-Augmented Generation (RAG)** backend that enables semantic querying over unstructured documents using vector similarity search and grounded answer generation.

The system is designed with **accuracy, explainability, and reliability** as first-class concerns, making it suitable for enterprise use cases such as audit, compliance, and document intelligence.

---

## 🚀 Key Features

* Upload and process unstructured documents (PDF/text)
* Intelligent text chunking with overlap
* Deterministic embedding generation (pluggable provider)
* **Cosine similarity–based semantic retrieval**
* Top-K relevant chunk selection
* Grounded prompt construction to prevent hallucinations
* LLM-based answer generation (optional)
* **Mock LLM mode for offline, rate-limit-safe execution**
* Clean separation between retrieval and generation layers

---

## 🧠 System Architecture (High Level)

```
Document Upload
      ↓
Text Extraction
      ↓
Chunking (overlap-aware)
      ↓
Embedding Generation
      ↓
Vector Similarity Search (Cosine)
      ↓
Top-K Relevant Chunks
      ↓
Grounded Prompt Builder
      ↓
LLM / Mock LLM Answer Generation
```

The system **always performs real semantic retrieval**.
LLM usage is optional and replaceable.

---

## 🧪 Mock LLM Mode (Important)

To ensure deterministic testing and avoid external API rate limits, the system supports a **Mock LLM execution mode**.

### What Mock Mode Does:

* Skips external LLM API calls
* Still performs:

  * Real semantic retrieval
  * Real grounding using retrieved chunks
* Returns a deterministic, explainable response

### Why This Matters:

* Enables offline development
* Enables CI/testing
* Enables reliable demos
* Provides graceful degradation when LLMs are unavailable

This is a **permanent, intentional feature**, not a workaround.

---

## ⚙️ Configuration (`application.yml`)

```yaml
llm:
  provider: openai
  model: gpt-4o-mini
  temperature: 0.0

embedding:
  provider: openai
  model: text-embedding-3-large

semantic-search:
  similarity-metric: cosine
  top-k: 5
  min-similarity-score: 0.75
```

You can switch between **mock mode** and **live LLM mode** via configuration without changing code.

---

## 📦 Tech Stack

### Backend

* Java 17
* Spring Boot
* Maven

### AI / NLP

* Retrieval-Augmented Generation (RAG)
* Cosine similarity–based vector search
* Embedding abstraction layer
* Prompt grounding

### Supporting Services

* Python embedding service
* REST APIs
* In-memory vector similarity (extensible)

---

## 🧩 Project Structure

```
llm-document-decision-system/
├── src/main/java/com/decision/llm/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── prompt/
│   └── llm/
├── src/main/resources/
│   └── application.yml
├── embedding-service/
│   ├── app.py
│   └── requirements.txt
├── pom.xml
└── README.md
```

---

## ▶️ How to Run

### Prerequisites

* Java 17+
* Maven
* Python 3.9+

### Backend

```bash
mvn clean package
mvn spring-boot:run
```

The application starts on:

```
http://localhost:8080
```

---

## 🔍 Example Workflow

1. Upload a document via REST API
2. Document is chunked and embedded
3. User submits a natural language query
4. System retrieves semantically relevant chunks
5. Prompt is grounded using retrieved context
6. Answer is generated (mock or LLM mode)

---

## 🎯 Design Goals

* Prevent hallucinations via grounding
* Separate retrieval correctness from generation availability
* Ensure explainability and traceability
* Enable deterministic testing and demos
* Keep the system extensible for future vector databases

---

## 📌 Future Extensions

* Plug-in vector databases (pgvector / FAISS)
* Persistent embedding storage
* Advanced ranking strategies
* Multi-document reasoning
* Auth & access control

---

## 👤 Author

**Harsh**
Computer Science Graduate
Focus: Backend Systems, Java, AI-assisted Decision Systems

---

## ✅ Status

* ✔ Semantic retrieval implemented
* ✔ Grounded RAG pipeline working
* ✔ Mock LLM mode enabled
* ✔ Production-ready architecture

---

### ⭐ Final Note

This project emphasizes **correct system design over hype**.
All answers are grounded in retrieved document context, and LLM usage is strictly controlled.

---

