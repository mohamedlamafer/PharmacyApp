# 📱 Pharmacies de Garde - Android App

## 🎓 TP de Synthèse — M206  
**ISTA NTIC SAFI**  
Année : 2025/2026  
Module : Développement Android  
Encadrant : Abderazzak EL MERNISSI  

---

## 🎯 Objectif du projet

Ce projet a été réalisé dans le cadre du TP de synthèse du module Android.

L’objectif est de développer une application Android sécurisée permettant de consulter les pharmacies de garde, même en mode hors ligne.

L’application intègre :

- ✅ Consommation d’une API REST (Retrofit)
- ✅ Persistance locale des données (Room)
- ✅ Gestion de session utilisateur (SharedPreferences)
- ✅ Synchronisation Online / Offline
- ✅ Architecture organisée et claire

---

## 🧠 Contexte professionnel

Dans le cadre d’une startup spécialisée en e-santé, l’application permet aux utilisateurs de :

- Récupérer les pharmacies depuis une API
- Stocker les données localement
- Accéder aux données même sans connexion Internet
- Gérer une session utilisateur sécurisée

---

## 🔐 Fonctionnalités implémentées

### 1️⃣ Authentification (SharedPreferences)

- Écran de login
- Vérification des identifiants simulés :
Email : admin@gmail.com
Mot de passe : 1234

text

- Sauvegarde de session
- Redirection automatique si déjà connecté

---

### 🌐 2️⃣ API REST (Retrofit)

- Création d’une interface Retrofit
- Appel API pour récupérer la liste des pharmacies
- Gestion des erreurs réseau

Exemple de structure JSON :

```json
[
{
  "id": 1,
  "name": "Pharmacie Centrale",
  "address": "Marrakech",
  "phone": "0612345678"
}
]
