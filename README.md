# CodeAlpha AI Chatbot — Nova

A console-based Java chatbot using rule-based, NLP-style text normalization and keyword matching.

## Features
- Interactive console chat
- Responses to greetings, Java, programming, internships, motivation, thanks, help, and exit
- Lowercase normalization and punctuation removal
- Keyword-based intent detection and fallback response
- Empty-input validation

## Concepts
Java, Strings, methods, conditions, loops, Scanner, and basic rule-based NLP.

## Run (JDK 8+)
```bash
javac -d out src/AIChatbot.java
java -cp out AIChatbot
```

## Structure
```text
CodeAlpha_AI_Chatbot/
├── src/AIChatbot.java
├── README.md
└── .gitignore
```

## Test checklist
1. `hello` -> greeting.
2. `What is Java?` -> Java information.
3. `Tell me about coding` -> programming guidance.
4. `internship` -> internship response.
5. `I'm confused` -> supportive response.
6. `thanks` -> polite response.
7. Blank input -> validation message.
8. Unknown topic -> fallback response.
9. `help` -> topic guide.
10. `bye` -> exit.

## Limitations
This is a rule-based demonstration, not a trained ML model or generative AI. It does not deeply understand context, connect to an external AI service, or use live information. It demonstrates simple NLP-style normalization and intent matching.

## GitHub upload
Create a public repository named `CodeAlpha_AI_Chatbot`. Upload the source file, README.md, and .gitignore using GitHub's web interface. Suggested commit message: `Add Java AI Chatbot project`.

## Demo outline
Introduce Nova; ask greetings and Java questions; ask about programming and internship; show help, fallback and blank-input validation; type `bye`.
