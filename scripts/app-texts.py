#!/usr/bin/env python3
"""Textes du site qui seraient faux dans l'appli Android, remplacés dans www/.

Le site mesure son audience (Plausible), s'installe après une première visite en ligne et est
hébergé chez AWS ; l'appli embarque tout, et le jeu ne se connecte à aucun serveur (l'appli ne
s'adresse qu'à Google Play : au lancement, pour savoir s'il existe une version plus récente, et
pour télécharger la voix d'une autre langue quand le joueur l'accepte). Dans www/ :
- l'écran « Politique de confidentialité » montre la politique de l'appli, celle de la fiche
  Google Play (confidentialite-android.html du site, en français et en anglais) ;
- l'écran « Mentions légales » dit d'abord qu'il décrit le site, pas l'appli ;
- les textes qui parlent du site (« Questions fréquentes » : hors ligne, écrans, données,
  voix ; voix d'« À propos » ; note de confidentialité de l'accueil) décrivent l'appli : rien
  à installer, les seules voix embarquées, la progression gardée sur l'appareil ; ceux qui
  nomment le navigateur (« Sauvegarde des joueurs », messages de place manquante) nomment
  l'appareil, et le script échoue si un autre texte en parle encore ; la voix de l'appareil
  n'est promise que si le site sait la demander à l'appli (plugin LeapMultixSpeech, synthèse
  vocale d'Android) : avec un site plus ancien, la page de l'appli n'en a pas, et aucun texte
  ne la promet (même garde-fou) ;
- la section « Sauvegarde des joueurs » de « Qui joue ? » reste quand le site sait confier le
  fichier à l'appli (plugin LeapMultixFiles, fenêtre « Enregistrer sous » d'Android) ; avec un
  site plus ancien elle est cachée : la WebView ne télécharge rien, le bouton ne ferait rien ;
- les données pour moteurs de recherche (JSON-LD), invisibles et sans objet dans une appli,
  partent : elles répétaient les réponses du site.
Chaque remplacement doit trouver son texte exactement une fois, sinon le script échoue.

Usage : app-texts.py [--fdroid] <www> <confidentialite-android.html> [<langue à voix enregistrée>…]

Les langues données en plus sont celles dont l'appli embarque la voix (scripts/voice-languages.sh) :
chacune doit décrire sa voix enregistrée (écrite ici, ou « phone_voice » dans son fichier), et
aucune autre ne doit la promettre. Sans elles (appli sans voix), ce contrôle n'a pas lieu.

--fdroid : la variante F-Droid, sans Google Play et avec ses propres voix enregistrées. Ses textes
(scripts/fdroid/texts.json, dans chaque langue) passent après ceux de l'appli, sa politique de
confidentialité et sa note des mentions légales viennent de scripts/fdroid/policy.json, les liens
vers la fiche Google Play et leurs badges partent, et le script échoue si un texte montré au joueur
nomme encore Google Play.
"""
import json
import re
import sys
from pathlib import Path
from urllib.parse import urlsplit

TEXTS = {
    "fr": {
        "faq_a3": "Oui : tout le jeu est dans l'appli. Les 6 modes, les 7 jeux d'arcade, les "
        "bruitages, la voix enregistrée de la langue de votre appareil et les vidéos "
        "fonctionnent sans Internet. La voix d'une autre langue se télécharge une fois, si "
        "vous l'acceptez, puis fonctionne elle aussi sans Internet. La progression est "
        "sauvegardée sur l'appareil.",
        "faq_a6": "Oui. La progression de votre enfant reste sur votre appareil, sans compte ni "
        "adresse e-mail : l'appli ne la transmet ni à l'éditeur ni à un tiers. Elle ne mesure "
        "aucune audience et n'affiche aucune publicité. Le jeu ne se connecte à aucun serveur ; "
        "l'appli ne s'adresse qu'à Google Play : au lancement, pour savoir s'il existe une "
        "version plus récente, et pour télécharger la voix d'une autre langue quand vous "
        "l'acceptez.",
        "faq_a5": "Absolument ! LeapMultix est fait pour tous les écrans : téléphone et tablette. "
        "L'interface s'adapte automatiquement à la taille de l'écran.",
        "faq_a8": "Une voix de synthèse enregistrée, livrée avec l'appli dans la langue de "
        "votre appareil : Lucie en français (créée avec ElevenLabs), Sulafat en anglais, en "
        "espagnol, en portugais, en allemand, en italien, en hindi, en arabe, en japonais et en coréen (créée avec "
        "Google Cloud Text-to-Speech). Si vous mettez le "
        "jeu dans une autre de ces langues, l'appli propose de télécharger sa voix depuis "
        "Google Play ; dans les autres langues du jeu, il lit avec la voix de l'appareil. "
        "Les phrases sont enregistrées à l'avance : pendant une partie, l'appli n'envoie rien "
        "à ces services.",
        "about_features_voice": "Lecture à voix haute : voix enregistrées (Lucie en français, "
        "Sulafat en anglais, en espagnol, en portugais, en allemand, en italien, en hindi, en arabe, en japonais et "
        "en coréen)",
        "privacy_info_text": "Ta progression et tes préférences sont sauvegardées sur cet "
        "appareil.",
        "players_backup_hint": "Les joueurs sont gardés dans cette appli, sur cet appareil. "
        "Enregistre-les aussi dans un fichier\u00a0: tu pourras les reprendre si l’appli est "
        "désinstallée, ou sur un autre appareil.",
    },
    "en": {
        "faq_a3": "Yes: the whole game is inside the app. The 6 modes, the 7 arcade games, the "
        "sound effects, the recorded voice for your device's language and the videos work "
        "without the internet. The voice for another language is downloaded once, if you "
        "accept it, and then works without the internet too. Progress is saved on the "
        "device.",
        "faq_a6": "Yes. Your child's progress stays on your device, with no account or email "
        "address: the app sends it neither to the publisher nor to any third party. It "
        "measures no audience and shows no ads. The game connects to no server; the app only "
        "talks to Google Play: at launch, to ask whether a newer version exists, and to "
        "download the voice for another language when you accept it.",
        "faq_a5": "Absolutely! LeapMultix is made for all screens: phone and tablet. The "
        "interface adapts automatically to the screen size.",
        "faq_a8": "A recorded synthetic voice, delivered with the app in your device's "
        "language: Lucie in French (made with ElevenLabs), Sulafat in English, Spanish, "
        "Portuguese, German, Italian, Hindi, Arabic, Japanese and Korean (made with Google Cloud "
        "Text-to-Speech). If you switch the game to another "
        "of these languages, the app offers to download its voice from Google Play; in the "
        "game's other languages, it reads with the device's voice. The sentences are "
        "recorded in advance: during a game, the app sends nothing to these services.",
        "about_features_voice": "Read-aloud with recorded voices (Lucie in French, Sulafat in "
        "English, Spanish, Portuguese, German, Italian, Hindi, Arabic, Japanese and Korean)",
        "privacy_info_text": "Your progress and preferences are saved on this device.",
        "players_backup_hint": "Players are kept in this app, on this device. Save them to a "
        "file too: you can bring them back if the app is uninstalled, or on another device.",
    },
    "es": {
        "faq_a3": "Sí: todo el juego está en la aplicación. Los 6 modos, los 7 juegos de arcade, "
        "los efectos de sonido, la voz grabada del idioma de tu dispositivo y los vídeos "
        "funcionan sin internet. La voz de otro idioma se descarga una sola vez, si lo "
        "aceptas, y después también funciona sin internet. El progreso se guarda en el "
        "dispositivo.",
        "faq_a6": "Sí. Los progresos se quedan en tu dispositivo, sin cuenta ni correo "
        "electrónico: la aplicación no los envía ni al editor ni a terceros. No mide ninguna "
        "audiencia ni muestra publicidad. El juego no se conecta a ningún servidor; la "
        "aplicación solo se dirige a Google Play: al abrirse, para saber si existe una versión "
        "más reciente, y para descargar la voz de otro idioma cuando lo aceptas.",
        "faq_a5": "¡Absolutamente! LeapMultix está hecho para todas las pantallas: teléfono y "
        "tableta. La interfaz se adapta automáticamente al tamaño de la pantalla.",
        "faq_a8": "Una voz sintética grabada, entregada con la aplicación en el idioma de tu "
        "dispositivo: Lucie en francés (creada con ElevenLabs) y Sulafat en inglés, en español, "
        "en portugués, en alemán, en italiano, en hindi, en árabe, en japonés y en coreano (creada con "
        "Google Cloud "
        "Text-to-Speech). Si pones el juego en otro "
        "de estos idiomas, la aplicación propone descargar su voz desde Google Play; en los "
        "demás idiomas del juego, lee con la voz del dispositivo. Las frases se graban "
        "de antemano: durante una partida, la aplicación no envía nada a estos servicios.",
        "about_features_voice": "Lectura en voz alta con voces grabadas (Lucie en francés, "
        "Sulafat en inglés, en español, en portugués, en alemán, en italiano, en hindi, en árabe, en "
        "japonés y en "
        "coreano)",
        "privacy_info_text": "Tu progreso y preferencias se guardan en este dispositivo.",
        "players_backup_hint": "Los jugadores se guardan en esta aplicación, en este "
        "dispositivo. Guárdalos también en un archivo: podrás recuperarlos si se desinstala la "
        "aplicación o en otro dispositivo.",
    },
    "pt": {
        "faq_a3": "Sim: o jogo inteiro está no aplicativo. Os 6 modos, os 7 jogos de arcade, os "
        "efeitos sonoros, a voz gravada do idioma do seu aparelho e os vídeos funcionam sem "
        "internet. A voz de outro idioma é baixada uma única vez, se você aceitar, e depois "
        "também funciona sem internet. O progresso fica salvo no aparelho.",
        "faq_a6": "Sim. O progresso da criança fica no seu aparelho, sem conta nem endereço de "
        "e-mail: o aplicativo não o envia nem ao desenvolvedor nem a terceiros. Ele não mede "
        "nenhuma audiência e não mostra nenhum anúncio. O jogo não se conecta a nenhum "
        "servidor; o aplicativo só se comunica com o Google Play: ao abrir, para saber se "
        "existe uma versão mais recente, e para baixar a voz de outro idioma quando você aceita.",
        "faq_a5": "Com certeza! O LeapMultix é feito para todas as telas: celular e tablet. A "
        "interface se adapta automaticamente ao tamanho da tela.",
        "faq_a8": "Uma voz sintética gravada, que vem com o aplicativo no idioma do seu "
        "aparelho: Lucie em francês (criada com ElevenLabs), Sulafat em inglês, em espanhol, "
        "em português, em alemão, em italiano, em híndi, em árabe, em japonês e em coreano (criada com "
        "Google Cloud "
        "Text-to-Speech). Se você colocar o jogo em outro "
        "desses idiomas, o aplicativo oferece baixar a voz dele pelo Google Play; nos outros "
        "idiomas do jogo, ele lê com a voz do aparelho. As frases são "
        "gravadas com antecedência: durante uma partida, o aplicativo não envia nada a esses "
        "serviços.",
        "about_features_voice": "Leitura em voz alta: vozes gravadas (Lucie em francês, Sulafat "
        "em inglês, em espanhol, em português, em alemão, em italiano, em híndi, em árabe, em japonês e "
        "em coreano)",
        "privacy_info_text": "Seu progresso e suas preferências ficam salvos neste aparelho.",
        "players_backup_hint": "Os jogadores ficam guardados neste aplicativo, neste aparelho. "
        "Salve-os também em um arquivo: você poderá recuperá-los se o aplicativo for "
        "desinstalado, ou em outro aparelho.",
    },
}

# Messages que le jeu affiche sans qu'ils soient écrits dans la page : ils nommaient le navigateur
MESSAGES = {
    "fr": {
        "save_failed": "L’appareil refuse d’enregistrer : rien n’a été sauvegardé (place "
        "manquante).",
        "trash_failed": "«\u00a0{name}\u00a0» n’a pas pu être supprimé\u00a0: l’appareil manque de "
        "place.",
        "import_storage_full": "L’appareil manque de place\u00a0: aucun joueur n’a été ajouté.",
        "video_not_supported": "Ton appareil ne peut pas lire cette vidéo.",
    },
    "en": {
        "save_failed": "The device refused to store it: nothing was saved (out of space).",
        "trash_failed": "{name} couldn’t be deleted: the device is out of space.",
        "import_storage_full": "The device is out of space: no player was added.",
        "video_not_supported": "Your device can't play this video.",
    },
    "es": {
        "save_failed": "El dispositivo se niega a guardarlo: no se ha guardado nada (falta de "
        "espacio).",
        "trash_failed": "No se ha podido eliminar a {name}: el dispositivo no tiene espacio.",
        "import_storage_full": "El dispositivo no tiene espacio: no se ha añadido ningún jugador.",
        "video_not_supported": "Tu dispositivo no puede reproducir este vídeo.",
    },
    "pt": {
        "save_failed": "O aparelho se recusa a salvar: nada foi salvo (falta de espaço).",
        "trash_failed": "Não foi possível excluir “{name}”: o aparelho está sem espaço.",
        "import_storage_full": "O aparelho está sem espaço: nenhum jogador foi adicionado.",
        "video_not_supported": "Seu aparelho não consegue reproduzir este vídeo.",
    },
}
# La page de l'appli n'a pas de synthèse vocale (speechSynthesis absent de la WebView d'Android,
# mesuré sur téléphone). Un site qui sait demander la voix du téléphone à l'appli (plugin
# LeapMultixSpeech) garde ses textes : « Voix enregistrée » décochée, le jeu lit avec la voix de
# l'appareil, et les deux textes de l'appli qui décrivent la voix le disent aussi.
PHONE_VOICE = {
    "fr": {
        "faq_a8": " Pour la voix de l'appareil, décochez « Voix enregistrée » dans "
        "Personnalisation.",
        "about_features_voice": " ou voix de l'appareil",
    },
    "en": {
        "faq_a8": " To use your device's voice, uncheck “Recorded voice” in Personalization.",
        "about_features_voice": " or the device's voice",
    },
    "es": {
        "faq_a8": " Para usar la voz del dispositivo, desmarca «Voz grabada» en Personalización.",
        "about_features_voice": " o la voz del dispositivo",
    },
    "pt": {
        "faq_a8": " Para usar a voz do aparelho, desmarque “Voz gravada” na Personalização.",
        "about_features_voice": " ou voz do aparelho",
    },
}
# Avec un site plus ancien, rien n'est lu une fois « Voix enregistrée » décochée : la fin de
# chaque explication de ce réglage (une par fournisseur de voix) le dit.
VOICE_OFF = {
    "fr": ("Décochée, le jeu lit avec la voix de l'appareil.",
           "Décochée, le jeu ne lit plus à voix haute."),
    "en": ("When unchecked, the game reads with the device's voice.",
           "When unchecked, the game no longer reads aloud."),
    "es": ("Desmarcada, el juego lee con la voz del dispositivo.",
           "Desmarcada, el juego ya no lee en voz alta."),
    "pt": ("Desmarcada, o jogo lê com a voz do aparelho.",
           "Desmarcada, o jogo não lê mais em voz alta."),
}
DEVICE_VOICE = re.compile(
    r"voix de\s+l.appareil|device.s voice|voz del dispositivo|voz do aparelho", re.I
)
# Seul texte qui peut encore nommer le navigateur : celui du bouton de refus de la mesure
# d'audience, que la politique de l'appli n'affiche pas
BROWSER_WORDS = ["navigateur", "browser", "navegador"]
BROWSER_ALLOWED = {"audience_status_unavailable"}
# Langues écrites ci-dessus : leur voix enregistrée est dans l'appli
WRITTEN_HERE = frozenset(TEXTS)
# Les autres langues du jeu, un fichier par langue (scripts/app-texts/<langue>.json) : « texts »
# et « messages » comme ci-dessus, « voice_off » (les deux fins de VOICE_OFF), « browser_words »
# (les formes du mot « navigateur » dans les traductions de cette langue). Une langue qui a sa
# voix enregistrée dans l'appli la décrit dans ses textes et ajoute « phone_voice » (comme
# PHONE_VOICE) ; sans voix enregistrée, ses textes disent que le jeu y lit avec la voix du
# téléphone, et elle n'a pas de « phone_voice ».
OTHER_LANGUAGES = Path(__file__).resolve().parent / "app-texts"
FDROID = Path(__file__).resolve().parent / "fdroid"
GOOGLE_PLAY = re.compile(r"google play|play store|play\.google|policies\.google", re.I)
# Textes du jeu que la variante F-Droid ne montre jamais : le lien vers la fiche Google Play
# (retiré de la page) et le téléchargement d'une voix (le plugin répond qu'il n'y en a aucune)
FDROID_UNSEEN = re.compile(r"android_app_|voice_download_")

LEGAL_NOTE = """<div class="legal-section">
                <h2 class="section-title">Appli Android</h2>
                <p>
                  Ces mentions légales sont celles du site «&nbsp;leapmultix.jls42.org&nbsp;».
                  L'appli Android LeapMultix embarque tout le jeu&nbsp;: elle ne mesure aucune
                  audience et le jeu ne se connecte à aucun serveur. L'appli ne s'adresse qu'à
                  Google Play&nbsp;: au lancement, pour savoir s'il existe une version plus
                  récente, et pour télécharger la voix d'une autre langue quand vous l'acceptez.
                  Ce qui est dit plus bas de l'hébergement et de la mesure d'audience ne concerne
                  que le site. La politique de confidentialité de l'appli est affichée dans
                  l'écran «&nbsp;Politique de confidentialité&nbsp;».
                </p>
              </div>
              """


def load_other_languages():
    """Ajoute aux textes ci-dessus ceux des langues de scripts/app-texts/."""
    for path in sorted(OTHER_LANGUAGES.glob("*.json")):
        lang = path.stem
        if lang in TEXTS:
            sys.exit(f"app-texts : {path.name} redit une langue déjà écrite dans le script")
        data = json.loads(read(path))
        if set(data["texts"]) != set(TEXTS["fr"]) or set(data["messages"]) != set(MESSAGES["fr"]):
            sys.exit(f"app-texts : {path.name} n'a pas les mêmes clés que le français")
        if len(data["voice_off"]) != 2 or not data["browser_words"]:
            sys.exit(f"app-texts : {path.name} : voice_off ou browser_words incomplet")
        TEXTS[lang] = data["texts"]
        MESSAGES[lang] = data["messages"]
        # Sans voix enregistrée, la réponse sur la voix parle déjà de la voix de l'appareil
        phone_voice = data.get("phone_voice", {})
        if not set(phone_voice) <= set(PHONE_VOICE["fr"]):
            sys.exit(f"app-texts : {path.name} : phone_voice ne complète que "
                     f"{', '.join(PHONE_VOICE['fr'])}")
        PHONE_VOICE[lang] = phone_voice
        VOICE_OFF[lang] = tuple(data["voice_off"])
        BROWSER_WORDS.extend(data["browser_words"])


def browser_word():
    """Le mot « navigateur », dans toutes les langues de l'appli."""
    return re.compile("|".join(re.escape(word) for word in dict.fromkeys(BROWSER_WORDS)), re.I)


def read(path):
    # Chemins donnés par scripts/bundle-www.sh sur le poste de construction, jamais par un tiers
    return path.read_text(encoding="utf-8")  # NOSONAR


def write(path, text):
    # Même raison que read() : le fichier écrit est dans le www/ que le script de construction donne
    path.write_text(text, encoding="utf-8")  # NOSONAR


def cut_blocks(text, opening, closing, limit=None):
    """Retire les blocs `opening`…`closing` (les premiers `limit`, tous sans limite) et les blancs
    qui les précèdent ; rend le texte et le nombre de blocs retirés."""
    kept = []
    count = 0
    at = 0
    while limit is None or count < limit:
        start = text.find(opening, at)
        end = text.find(closing, start + len(opening)) if start >= 0 else -1
        if end < 0:
            break
        kept.append(text[at:start].rstrip())
        at = end + len(closing)
        count += 1
    kept.append(text[at:])
    return "".join(kept), count


def once(pattern, replacement, text, what):
    """Remplace `pattern` qui doit se trouver une seule fois dans `text`."""
    result, count = re.subn(pattern, lambda _: replacement, text, flags=re.S)
    if count != 1:
        sys.exit(f"app-texts : « {what} » trouvé {count} fois, attendu 1")
    return result


def article(policy, lang):
    """Corps de la politique de l'appli dans une langue, sans son titre (l'écran a le sien)."""
    found = re.search(rf'<article class="legal-body" lang="{lang}">(.*?)</article>', policy, re.S)
    if not found:
        sys.exit(f"app-texts : politique de l'appli sans article « {lang} »")
    body, _ = cut_blocks(found.group(1), "<h1>", "</h1>", limit=1)
    # Mêmes blocs que les autres écrans juridiques du jeu : une section par titre
    head, *sections = re.split(r"(?=<h2>)", body)
    blocks = "".join(
        '<div class="privacy-section">'
        + part.replace("<h2>", '<h2 class="section-title">', 1).rstrip()
        + "</div>\n"
        for part in sections
    )
    return f'<div class="legal-body" lang="{lang}">{head}{blocks}</div>'


def section(page, slide):
    """Bornes de l'écran `slide` dans la page."""
    start = page.index(f'<section id="{slide}"')
    return start, page.index("</section>", start)


def reworded(text, changes, what):
    """Applique des remplacements écrits sur une ligne à un texte qui, lui, va à la ligne."""
    for change in changes:
        pattern = r"\s+".join(re.escape(word) for word in change["from"].split())
        text, count = re.subn(pattern, lambda _, new=change["to"]: new, text)
        if count != change.get("times", 1):
            sys.exit(f"app-texts : {what} : passage trouvé {count} fois : {change['from'][:80]}")
    return text


def fdroid_variant(policy):
    """Textes de la variante F-Droid, à la place de ceux de l'appli ; rend sa politique de
    confidentialité et sa note des mentions légales."""
    texts = json.loads(read(FDROID / "texts.json"))
    if set(texts) != set(TEXTS):
        sys.exit("app-texts : fdroid/texts.json n'a pas les langues de l'appli "
                 f"({', '.join(sorted(set(texts) ^ set(TEXTS)))})")
    for lang, changed in texts.items():
        if set(changed) != set(texts["fr"]) or not set(changed) <= set(TEXTS[lang]):
            sys.exit(f"app-texts : fdroid/texts.json : clés inattendues ({lang})")
        TEXTS[lang].update(changed)
        PHONE_VOICE[lang] = {}
    wording = json.loads(read(FDROID / "policy.json"))
    note = reworded(LEGAL_NOTE, [wording["legal_note"]], "note des mentions légales")
    policy = reworded(policy, wording["policy"], "politique de confidentialité")
    if GOOGLE_PLAY.search(article(policy, "fr") + article(policy, "en") + note):
        sys.exit("app-texts : un texte juridique de la variante F-Droid nomme encore Google Play")
    return policy, note


def block_end(page, start):
    """Fin du bloc `<div>` qui commence à `start`, blocs imbriqués compris."""
    depth = 0
    for tag in re.compile(r"<div\b|</div>").finditer(page, start):
        depth += 1 if tag.group() == "<div" else -1
        if depth == 0:
            return tag.end()
    sys.exit("app-texts : bloc <div> sans fin dans index.html")


def link_hosts(page):
    """Sites vers lesquels la page a une adresse."""
    return {urlsplit(address).hostname for address in re.findall(r"https?://[^\s\"'<>]+", page)}


def drop_play_links(page):
    """Retire les liens vers la fiche Google Play (masqués dans l'appli) et leurs badges."""
    mark = "data-android-app-link"
    if mark not in page:
        sys.exit("app-texts : lien vers la fiche Google Play introuvable")
    while mark in page:
        start = page.rindex("<div", 0, page.index(mark))
        page = page[:start].rstrip() + page[block_end(page, start):]
    if any(host == "play.google.com" for host in link_hosts(page)):
        sys.exit("app-texts : lien vers la fiche Google Play encore dans la page")
    return page


def check_fdroid_wording(texts, lang):
    left = [key for key in keys_matching(texts, GOOGLE_PLAY)
            if not FDROID_UNSEEN.match(key)]
    if left:
        sys.exit(f"app-texts : {lang}.json nomme encore Google Play ({', '.join(left)})")


def privacy_screen(page, policy):
    start, end = section(page, "slide10")
    screen = page[start:end]
    # La date et la langue sont celles de chaque article de la politique de l'appli
    screen = once(r'\s*<p class="last-updated" data-translate="privacy_last_updated">.*?</p>',
                  "", screen, "date de la politique du site")
    screen = once(r'\s*<p class="legal-language-note"[^>]*>.*?</p>', "", screen,
                  "note « en français seulement »")
    screen = once(r'<div class="legal-body" lang="fr">.*?(?=\s*<!-- Navigation traduite)',
                  article(policy, "fr") + "\n            " + article(policy, "en"),
                  screen, "corps de la politique du site")
    if "Plausible" in screen or "plausible" in screen:
        sys.exit("app-texts : la politique affichée dans l'appli parle encore de Plausible")
    return page[:start] + screen + page[end:]


def legal_screen(page, note):
    start, end = section(page, "slide9")
    screen = once(r'(?<=<div class="legal-body" lang="fr">\n)\s*(?=<div class="legal-section">)',
                  "              " + note, page[start:end], "début des mentions légales")
    return page[:start] + screen + page[end:]


def hide_players_backup(page):
    return once(r'<section class="players-backup"(?! hidden)',
                '<section class="players-backup" hidden', page, "section Sauvegarde des joueurs")


def drop_search_engine_data(page):
    page, count = cut_blocks(page, '<script type="application/ld+json">', "</script>")
    if count < 1:
        sys.exit("app-texts : aucune donnée JSON-LD trouvée dans index.html")
    return page


def app_texts(lang, phone_voice):
    """Textes de l'appli dans une langue ; avec la voix du téléphone, ceux de la voix la nomment."""
    texts = dict(TEXTS[lang])
    if phone_voice:
        for key, more in PHONE_VOICE[lang].items():
            texts[key] += more
    return texts


def voice_off_hints(texts, lang, phone_voice):
    """Fin des explications de « Voix enregistrée » : la voix de l'appareil, si l'appli l'a."""
    old, new = VOICE_OFF[lang]
    hints = [key for key in texts if key.startswith("recorded_voice_hint")]
    if not hints:
        sys.exit(f"app-texts : aucune explication de « Voix enregistrée » dans {lang}.json")
    for key in hints:
        if texts[key].count(old) != 1:
            sys.exit(f"app-texts : fin attendue introuvable dans {key} ({lang}.json)")
        if not phone_voice:
            texts[key] = texts[key].replace(old, new)


# Un nombre écrit seul (« 7 jeux »), pas les chiffres d'une adresse (« jls42 »)
NUMBER = re.compile(r"\b\d+\b")


def replace_texts(texts, lang, phone_voice):
    """Met les textes de l'appli à la place de ceux du site ; chaque clé doit déjà exister."""
    for key, answer in {**app_texts(lang, phone_voice), **MESSAGES[lang]}.items():
        if key not in texts:
            sys.exit(f"app-texts : clé {key} absente de {lang}.json")
        # Un texte de l'appli redit les nombres du site (modes, jeux d'arcade) : un jeu ajouté
        # au site doit l'être ici aussi, sinon la construction s'arrête
        if NUMBER.findall(answer) != NUMBER.findall(texts[key]):
            sys.exit(f"app-texts : {key} ({lang}) ne donne pas les mêmes nombres que le site "
                     f"({NUMBER.findall(answer)} ici, {NUMBER.findall(texts[key])} sur le site)")
        texts[key] = answer


def keys_matching(texts, word, allowed=()):
    """Clés dont le texte contient encore `word`, hors celles où c'est voulu."""
    return [key for key, text in texts.items()
            if isinstance(text, str) and word.search(text) and key not in allowed]


def check_wording(texts, lang, phone_voice):
    left = keys_matching(texts, browser_word(), BROWSER_ALLOWED)
    if left:
        sys.exit(f"app-texts : {lang}.json parle encore du navigateur ({', '.join(left)})")
    left = keys_matching(texts, DEVICE_VOICE)
    if left and not phone_voice:
        sys.exit(f"app-texts : {lang}.json promet encore la voix de l'appareil "
                 f"({', '.join(left)})")


def translated_texts(www, phone_voice, fdroid):
    translations = www / "assets" / "translations"
    missing = sorted({path.stem for path in translations.glob("*.json")} - set(TEXTS))
    if missing:
        sys.exit(f"app-texts : aucun texte de l'appli pour {', '.join(missing)} "
                 "(scripts/app-texts/<langue>.json)")
    for lang in TEXTS:
        path = translations / f"{lang}.json"
        texts = json.loads(read(path))
        replace_texts(texts, lang, phone_voice)
        voice_off_hints(texts, lang, phone_voice)
        check_wording(texts, lang, phone_voice)
        if fdroid:
            check_fdroid_wording(texts, lang)
        write(path, json.dumps(texts, ensure_ascii=False, indent=2) + "\n")


def between_tags(text):
    """Remplacement qui garde la balise ouvrante et la fermante, et met `text` entre les deux."""
    return lambda found: found.group(1) + text + found.group(3)


def texts_in_page(page, phone_voice):
    """Le français est aussi écrit dans la page, avant que les traductions ne se chargent."""
    for key, text in app_texts("fr", phone_voice).items():
        # La balise fermante est celle de la balise ouvrante (« </span\n> » compris)
        pattern = rf'(<(p|li|span)\b[^>]*data-translate="{key}"[^>]*>).*?(</\2\s*>)'
        page, count = re.subn(pattern, between_tags(text), page, flags=re.S)
        if count != 1:
            sys.exit(f"app-texts : texte « {key} » trouvé {count} fois dans la page, attendu 1")
    return page


def describes_recorded_voice(lang):
    """Les textes de l'appli dans cette langue décrivent-ils la voix enregistrée ?"""
    return lang in WRITTEN_HERE or bool(PHONE_VOICE[lang])


def check_voiced_language(lang):
    """Une langue dont l'appli embarque la voix a ses textes, et ils décrivent cette voix."""
    if lang not in TEXTS:
        sys.exit(f"app-texts : {lang} a sa voix dans l'appli, mais aucun texte de l'appli")
    if not describes_recorded_voice(lang):
        sys.exit(f"app-texts : {lang} a sa voix dans l'appli, mais app-texts/{lang}.json "
                 "dit encore la voix du téléphone (pas de phone_voice)")


def check_voiced(voiced):
    """Les textes d'une langue disent la voix qu'elle a dans l'appli, ni plus ni moins.

    Sans liste (appli construite sans voix, SANS_VOIX=1), il n'y a rien à comparer."""
    if not voiced:
        return
    for lang in voiced:
        check_voiced_language(lang)
    promised = {lang for lang in TEXTS if describes_recorded_voice(lang)}
    if not promised <= set(voiced):
        sys.exit("app-texts : textes qui décrivent une voix absente de l'appli : "
                 f"{', '.join(sorted(promised - set(voiced)))}")


def main():
    args = sys.argv[1:]
    fdroid = args[:1] == ["--fdroid"]
    www, policy_path, *voiced = args[1:] if fdroid else args
    www = Path(www)
    load_other_languages()
    check_voiced(voiced)
    policy, legal_note = read(Path(policy_path)), LEGAL_NOTE
    if fdroid:
        if voiced:
            sys.exit("app-texts : les voix de la variante F-Droid sont décrites par fdroid/texts.json")
        policy, legal_note = fdroid_variant(policy)
    index = www / "index.html"
    page = read(index)
    page = privacy_screen(page, policy)
    page = legal_screen(page, legal_note)
    if fdroid:
        page = drop_play_links(page)
    # Un site qui sait demander la voix du téléphone à l'appli : ses textes sur la voix restent
    phone_voice = "LeapMultixSpeech" in read(www / "js/speech.js")
    page = texts_in_page(page, phone_voice)
    voice_off = r"Décochée, le jeu lit avec la voix de\s+l'appareil\."
    if phone_voice:
        if len(re.findall(voice_off, page)) != 1:
            sys.exit("app-texts : explication de « Voix enregistrée » introuvable dans la page")
    else:
        page = once(voice_off, VOICE_OFF["fr"][1], page, "explication de « Voix enregistrée »")
    # Un site d'avant le plugin ne sait que télécharger : son bouton ne ferait rien dans l'appli
    if "LeapMultixFiles" not in read(www / "js/components/playerTools.js"):
        page = hide_players_backup(page)
    page = drop_search_engine_data(page)
    for word in ("Plausible Analytics, hébergé", "première visite en ligne", "iOS et Android",
                 "Marie en français", "dans ton navigateur"):
        if word in page:
            sys.exit(f"app-texts : « {word} » encore écrit dans la page de l'appli")
    if DEVICE_VOICE.search(page) and not phone_voice:
        sys.exit("app-texts : la page de l'appli promet encore la voix de l'appareil")
    write(index, page)
    translated_texts(www, phone_voice, fdroid)


if __name__ == "__main__":
    main()
