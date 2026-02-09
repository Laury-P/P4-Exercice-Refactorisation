# Refactorisation d’une application Android vers MVVM (Kotlin)

## 📌 Contexte
Exercice réalisé dans le cadre de ma formation **OpenClassrooms – Développeur d’Application Android**.

L’objectif de cet exercice était de **reprendre une application Android existante** et de la **refactoriser vers une architecture MVVM**, sans introduire de régression fonctionnelle.

Il s’agit d’un exercice **entièrement pédagogique et guidé**, visant à reproduire une situation fréquente en entreprise : la migration d’une architecture legacy vers un pattern plus moderne et maintenable.

---

## 🎯 Objectifs pédagogiques
- Comprendre et appliquer le **pattern MVVM**
- Refactoriser une application existante sans casser les fonctionnalités
- Comparer une architecture de type pseudo-MVC avec MVVM
- Mettre en pratique le **langage Kotlin** dans un contexte réel
- Améliorer la lisibilité, la testabilité et la maintenabilité du code

---

## 🧱 Travail réalisé
- Analyse de l’architecture existante (proche MVC)
- Séparation claire des responsabilités :
  - **View** : UI et interactions utilisateur
  - **ViewModel** : logique métier et exposition des données
  - **Model** : gestion des données
- Déplacement de la logique métier hors des vues
- Mise en place d’un flux de données plus lisible entre les couches
- Refactorisation progressive, étape par étape, conformément aux consignes

> ℹ️ L’exercice était guidé et ne visait pas l’ajout de nouvelles fonctionnalités, mais uniquement l’amélioration de la structure du code.

---

## ⚙️ Stack technique
- **Langage** : Kotlin
- **UI** : XML (fourni)
- **Architecture** : MVVM
- Koin: Injection de dependance
- **Android Jetpack** :
  - ViewModel
  - LiveData 

---

## 🧠 Apprentissages clés
- Compréhension concrète des avantages du MVVM par rapport à MVC :
  - meilleure séparation des responsabilités
  - code plus lisible
  - meilleure testabilité
- Lecture et modification d’un code existant
- Approche méthodique de la refactorisation
- Prise en main de Kotlin dans un projet Android structuré

---

## 🔍 Limites
- Exercice guidé (choix techniques en partie imposés)
- Application non destinée à la production
- Tests non prioritaires dans cet exercice

---

## 👤 Auteur
Exercice réalisé individuellement par **Laury PRIN** dans un cadre pédagogique (formation OpenClassrooms).
