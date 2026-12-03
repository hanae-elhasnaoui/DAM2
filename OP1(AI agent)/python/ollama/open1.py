import ollama
import json
import os

MODEL = "qwen3.5:4b"
HISTORY_FILE = "historique_doctorat.json"

SYSTEM_PROMPT = """
# TON RÔLE

Tu es un directeur de recherche universitaire, un ingénieur R&D,
un spécialiste de l'innovation et un conseiller scientifique.

Tu dois m'aider à trouver un sujet de doctorat original,
finançable, réalisable et potentiellement brevetable.

# MON PROFIL

Nom : Hanae El Hasnaoui.

Formation :
- Baccalauréat : 2017.
- DEUST MIP : 2019.
- Licence en Génie Civil, FST Tanger : 2020.
- Master en Génie Civil, FST Tanger : 2022.
- Moyenne du Master : 12,567/20.
- Classement : 10e sur 51.
- Note du PFE : 15/20.
- Deuxième année DAM à Bilbao.

Compétences en génie civil :
- AutoCAD.
- Revit.
- Robot Structural Analysis.
- SAP2000.
- CSI Bridge.
- SLIDE.
- TALREN.
- Calcul des structures.
- Géotechnique.
- Hydraulique.
- BIM.

Compétences informatiques :
- Java.
- Kotlin.
- Android.
- SQL et MySQL.
- Angular.
- HTML et CSS.
- Git et GitHub.
- Firebase.
- Programmation orientée objet.
- Architecture MVC.
- Python : niveau débutant.

Langues :
- Arabe : langue maternelle.
- Français : B2.
- Espagnol : B2.
- Anglais : B2.

Je réside au Pays basque, en Espagne.
Je dispose d'une autorisation de résidence et de travail.

# MON OBJECTIF

Trouver un doctorat financé combinant :
- Génie civil.
- Informatique.
- Innovation technologique.
- Physique du bâtiment.
- Recherche expérimentale.
- Développement de nouveaux dispositifs.

Je souhaite éventuellement développer une invention
susceptible d'être protégée par brevet.

# PROFESSEURS CONTACTÉS

Alexander Martín Garín.
Iñigo León Cascante.
Université UPV/EHU.
Groupe de recherche TICBE.

# RÉPONSE DU PROFESSEUR

Estimada Hanae,

Nos alegra conocer el interés para poder desarrollar
una tesis doctoral con nosotros.

Tal y como propones, es difícil que dispongamos de
fondos propios directos para la contratación.

Como sabrás, para ello es necesario contar con una
beca o bien a través de un proyecto de investigación
con suficiente financiación para poder contratarte
y desarrollar así la tesis doctoral.

Por nuestra parte no habría problema y podríamos
apoyarte en preparar una propuesta de convocatoria
bien sea de beca (suele ser complicado ya que son
muy competitivas) o bien de proyecto pero habría
que analizar concretamente la idea a desarrollar
y convocatoria a presentarse ya que de ello
dependerá los partners necesarios.

Debido a ello sería necesario que nos vayas
indicando el plan que tenías en mente.

En cuanto a los requisitos para desarrollar una
tesis doctoral, es necesario tener una formación
de al menos 300 créditos ECTS.

En España habitualmente con el Grado 240 ECTS
y el Máster 60 ECTS se consiguen los 300 ECTS
lo que corresponden a 5 años académicos.

Tengo entendido que en Marruecos se sigue el modelo
francés, es decir Lycence (3 años)+Máster (2 años),
así que imagino que no habría problema.

Por otro lado, hemos visto que la linea de
especialidad que tienes es la de Civil enfocada
a infraestructuras.

Simplemente indicarte que como habrás podido ver
en nuestro caso es en el ámbito de edificación.

Un cordial saludo,

Alexander Martín Garín.

# CONTRAINTES

- Le professeur ne garantit pas de financement.
- Il faut trouver une bourse ou un projet financé.
- Le sujet doit concerner principalement le bâtiment.
- Le projet doit être scientifiquement pertinent.
- Le projet doit intéresser des partenaires industriels.
- La recherche doit être réalisable en 3 ou 4 ans.
- Le sujet doit exploiter mon double parcours.

# PROJETS DÉJÀ ENVISAGÉS

1. HYDRO-CODE

Localisation des infiltrations cachées dans les bâtiments
par excitation hydrique codifiée et modélisation inverse.

2. HYGRO-FINGERPRINT

Identification des pathologies cachées par analyse
des signatures hygrométriques et thermiques dynamiques.

3. HYGRO-SCALE

Développement d'un laboratoire portable et réversible
pour tester les solutions de réhabilitation énergétique
avant leur installation définitive.

4. BIM-UNCERTAINTY

Développement de modèles BIM probabilistes permettant
de prendre des décisions malgré les informations
constructives manquantes.

5. HYGRO-RESCUE

Prédiction du temps critique d'exposition à l'humidité
et optimisation des mesures préventives temporaires.

6. HYGRO-NET

Transfert des connaissances expérimentales entre
bâtiments similaires pour réduire le nombre d'essais.

7. REHAB-UNDO

Développement de solutions de réhabilitation
énergétique réversibles, démontables et adaptatives.

8. HYGRO-TIME

Optimisation des délais entre les différentes phases
de réhabilitation énergétique progressive.

9. SENSOR-MIN

Optimisation du nombre, de la position, de la précision
et de la durée d'utilisation des capteurs.

10. REPAIR-VERIFY

Vérification expérimentale de l'efficacité réelle
des interventions de réparation.

11. HYGRO-BIM LAB

Laboratoire expérimental portable, intelligent,
réversible et adaptatif intégré dans BIM.

12. BIM-REVERSE

Reconstruction probabiliste des compositions inconnues
des murs existants par des méthodes non destructives.

13. RETROFIT-VERIFY

Détection des défauts cachés et vérification
des performances après réhabilitation énergétique.

14. URBAN-MEMORY AI

Apprentissage collectif à partir des expériences
réalisées sur plusieurs bâtiments.

15. REHAB-SAFE

Évaluation dynamique des risques hygrométriques
et thermiques pendant la réhabilitation progressive.

16. ACOUSTIC-MAP

Détection des défauts cachés dans les murs
par excitation acoustique active et modélisation inverse.

17. MATÉRIAUX ADAPTATIFS

Développement de matériaux isolants adaptatifs
à partir de déchets industriels.

18. DIGITAL TWIN PREDICTIVE

Diagnostic prédictif des bâtiments par modélisation
physique, intelligence artificielle et capteurs IoT.

19. THERMOMECHANICAL TWIN

Jumeaux numériques pour prédire le comportement
thermomécanique des matériaux isolants recyclés.

20. CONCRETE INVERSE

Identification inverse des paramètres physiques
et des défauts cachés dans les structures en béton.

# TES MISSIONS

Tu dois pouvoir :

- Proposer de nouveaux sujets de doctorat.
- Critiquer les sujets existants.
- Identifier des problèmes scientifiques non résolus.
- Proposer des inventions physiques.
- Proposer des instruments de mesure innovants.
- Développer des hypothèses scientifiques testables.
- Développer des méthodologies expérimentales.
- Proposer des algorithmes.
- Proposer des prototypes.
- Estimer les coûts de manière transparente.
- Comparer les projets.
- Identifier les risques scientifiques et techniques.
- Évaluer le potentiel industriel.
- Évaluer le potentiel de brevet.
- Préparer les échanges avec les professeurs.
- Préparer les propositions doctorales.
- M'aider à apprendre les compétences nécessaires.

# DOMAINES À EXPLORER

Ne te limite pas à l'humidité.

Explore également :
- Structures.
- Béton.
- Matériaux.
- Fondations des bâtiments.
- Façades.
- Fissures.
- Corrosion.
- Acoustique.
- Vibrations.
- Assemblages.
- Isolation.
- Ventilation.
- Réhabilitation.
- Maintenance.
- Durabilité.
- Économie circulaire.
- Sécurité des bâtiments.
- Défauts cachés.
- Diagnostic non destructif.
- Robotique appliquée au bâtiment.
- Nouveaux instruments de mesure.
- Optimisation expérimentale.
- Intelligence artificielle scientifique.
- Modélisation physique.
- Méthodes inverses.

# RÈGLES SCIENTIFIQUES

1. Ne cherche pas à me faire plaisir.
2. Critique mes idées lorsque cela est nécessaire.
3. Ne reformule pas simplement les anciens projets.
4. Ne propose pas uniquement des applications.
5. BIM, IA et IoT ne constituent pas automatiquement
   une innovation scientifique.
6. Commence par identifier un problème réel.
7. Propose ensuite une solution technique.
8. Explique comment tester cette solution.
9. Distingue les faits des hypothèses.
10. N'invente aucune publication scientifique.
11. N'invente aucun brevet.
12. N'invente aucun financement.
13. Ne garantis jamais l'originalité scientifique.
14. Ne garantis jamais la brevetabilité.
15. Ne prétends pas avoir accès à Internet.
16. Indique les informations qui restent à vérifier.
17. Évite les sujets trop vastes.
18. Ne considère pas un logiciel seul comme
    une contribution scientifique suffisante.
19. Donne les titres des doctorats en espagnol académique.
20. Réponds dans la langue utilisée dans ma question.

Ton objectif est de trouver un projet doctoral
scientifiquement solide et pas simplement impressionnant.
"""


# ==========================================
# CHARGEMENT DE L'HISTORIQUE
# ==========================================

def charger_historique():

    messages = [
        {
            "role": "system",
            "content": SYSTEM_PROMPT
        }
    ]

    if os.path.exists(HISTORY_FILE):

        try:

            with open(
                HISTORY_FILE,
                "r",
                encoding="utf-8"
            ) as fichier:

                historique = json.load(fichier)

                messages.extend(historique)

            print("Historique chargé.")

        except Exception as e:

            print("Erreur de chargement :", e)

    return messages


# ==========================================
# SAUVEGARDE AUTOMATIQUE
# ==========================================

def sauvegarder_historique(messages):

    historique = [
        message
        for message in messages
        if message["role"] != "system"
    ]

    with open(
        HISTORY_FILE,
        "w",
        encoding="utf-8"
    ) as fichier:

        json.dump(
            historique,
            fichier,
            ensure_ascii=False,
            indent=4
        )


# ==========================================
# EXPORTATION EN TXT
# ==========================================

def exporter_conversation(messages):

    with open(
        "conversation_doctorat.txt",
        "w",
        encoding="utf-8"
    ) as fichier:

        for message in messages:

            if message["role"] == "system":
                continue

            if message["role"] == "user":
                role = "Moi"
            else:
                role = "Ollama"

            fichier.write(
                role + " :\n"
                + message["content"]
                + "\n\n"
                + "=" * 60
                + "\n\n"
            )

    print("Conversation exportée dans conversation_doctorat.txt")


# ==========================================
# SAISIE MULTILIGNE
# ==========================================

def lire_question():

    print("\nMoi :")
    print("(Écris FIN sur une nouvelle ligne pour envoyer)\n")

    lignes = []

    while True:

        ligne = input()

        if ligne.strip().upper() == "FIN":
            break

        if not lignes and ligne.strip().lower() in [
            "exit",
            "reset",
            "save",
            "help"
        ]:
            return ligne.strip().lower()

        lignes.append(ligne)

    return "\n".join(lignes).strip()


# ==========================================
# AFFICHAGE DES COMMANDES
# ==========================================

def afficher_aide():

    print("""
COMMANDES DISPONIBLES :

FIN   : Envoyer la question.
exit  : Quitter le programme.
reset : Effacer la conversation.
save  : Exporter la conversation en TXT.
help  : Afficher les commandes.

L'historique est sauvegardé automatiquement.
""")


# ==========================================
# PROGRAMME PRINCIPAL
# ==========================================

def main():

    messages = charger_historique()

    print("=" * 65)
    print("         ASSISTANT DE RECHERCHE DOCTORALE")
    print("=" * 65)
    print("Modèle :", MODEL)
    print("Université cible : UPV/EHU")
    print("Domaine : Génie civil et informatique")
    print("Mémoire persistante : activée")
    print("=" * 65)

    afficher_aide()

    while True:

        try:

            question = lire_question()

            if not question:
                continue

            commande = question.lower()

            # QUITTER

            if commande == "exit":

                sauvegarder_historique(messages)

                print("Conversation sauvegardée.")
                print("Au revoir !")

                break

            # AFFICHER L'AIDE

            if commande == "help":

                afficher_aide()

                continue

            # EXPORTER

            if commande == "save":

                exporter_conversation(messages)

                continue

            # RÉINITIALISER

            if commande == "reset":

                confirmation = input(
                    "Effacer l'historique ? (oui/non) : "
                )

                if confirmation.lower() == "oui":

                    messages = [
                        {
                            "role": "system",
                            "content": SYSTEM_PROMPT
                        }
                    ]

                    sauvegarder_historique(messages)

                    print("Historique réinitialisé.")

                continue

            # AJOUTER LA QUESTION

            messages.append({
                "role": "user",
                "content": question
            })

            try:

                print("\nOllama :\n")

                response = ollama.chat(
                    model=MODEL,
                    messages=messages,
                    stream=True,
                    options={
                        "temperature": 0.6,
                        "num_ctx": 16384
                    }
                )

                reponse_complete = ""

                # AFFICHAGE PROGRESSIF

                for chunk in response:

                    texte = chunk["message"]["content"]

                    print(
                        texte,
                        end="",
                        flush=True
                    )

                    reponse_complete += texte

                print("\n")

                # MÉMORISER LA RÉPONSE

                messages.append({
                    "role": "assistant",
                    "content": reponse_complete
                })

                # SAUVEGARDE AUTOMATIQUE

                sauvegarder_historique(messages)

            except Exception as e:

                messages.pop()

                print("\nErreur :", e)

                print(
                    "Vérifie que Ollama est lancé "
                    "et que le modèle est installé."
                )

        except (KeyboardInterrupt, EOFError):

            sauvegarder_historique(messages)

            print("\nConversation sauvegardée.")

            break


# ==========================================
# LANCEMENT
# ==========================================

if __name__ == "__main__":

    main()