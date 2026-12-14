# Resolució examen
## Llegeix amb atenció:

A l'arxiu [1a_part.kt](./1a_part.kt) hi ha el resultat (incorrecte en alguns punts) d'un prompt en què hem demanat una app
amb un llistat de tasques amb categories i estats.
L'app carrega en un RecyclerView una llista de tasques i les diferencia per l'estat.

També incorpora un filtre per la categoria de la tasca i fa alguns efectes visuals.

A l'arxiu [2a_part.kt](./2a_part.kt) hi ha el resultat que ens ha donat la IA per afegir una pantalla per veure el detall de la tasca.

Mostra de com queda:

| Llista de tasques |  Detall tasca |
| ----------------- | ------------- |
| ![resultat final](./screenshot.png) | ![detall tasca](./editartasca.png)|


## Tasques:

- Grava la pantalla durant tot l'examen, des del pas 0 fins al lliurament.

- Realitza els passos que veuràs a continuació, en l'ordre indicat.

- Has d'anar fent commits cada vegada que assoleixis alguna fita (segons el teu criteri), amb una descripció molt breu. Pots fer referència als punts de l'examen.


Cal que facis funcionar l'app, amb un resultat semblant a l'indicat.

# Passos

## 0. Desactivar l'assistent d'IA a Settings

Abans de crear el projecte, comença a gravar la pantalla (la gravació ha de continuar durant tot l'examen)
i mostra com desactives l'assistent d'IA per a tot Android Studio, des de la pantalla de benvinguda
(sense cap projecte obert):

1. A la pantalla **Welcome to Android Studio**, ves a **Plugins**.
2. Obre la pestanya **Installed** i cerca `gemini`.
3. Desactiva el plugin **Gemini** (desmarca la casella o prem **Disable**).

![desactivar plugin Gemini](./disable_gemini_plugin.png)

4. Ves a **Settings** → **Tools** → **AI** → **Editor** i desmarca **Enable AI predictions**.

![desactivar prediccions IA](./disable_ia_prediction.png)

5. Reinicia Android Studio perquè els canvis tinguin efecte.



## 1. Primera part

Crea un projecte nou de tipus Empty Views Activity a Android Studio, lliga'l a un repositori de git i fes el primer commit.

Arxiu: 1a_part.kt


### 1.1 Creació dels arxius necessaris i correcció de les primeres fallades evidents (1 punt)

Separa el codi en arxius, un per a cada classe. Soluciona els primers errors (fins al punt següent).

### 1.2 fragment_tasques.xml (2 punts)
Arregla el layout del fragment_tasques. Hi falten alguns components i atributs.

En aquest punt, la teva aplicació ja hauria de compilar.

### 1.3 Afegir a la MainActivity un BottomNavigationView amb 3 opcions (home, wifi, send) (1 punt)
No cal que funcioni ni que tingui cap comportament. Només fes el layout i que es mostri per pantalla.


### 1.4 Iniciar el TasquesFragment (1 punt)

La MainActivity ha de carregar (per codi) el TasquesFragment a l'inici.

### 1.5 Finalitza la programació del holder (2 punts)
Acaba les variables necessàries i la funció de renderitzar que falta al holder. La MainActivity ha de mostrar el llistat de tasques.

Posa de color diferent el text "Estat" (vista tvEstat) de la tasca en funció de si està:
- No començada: #A84E00
- En curs: #1565C0
- Finalitzada: #1B5E20

> Nota: els colors que es veuen a la captura de pantalla són orientatius. Cal fer servir els colors indicats en aquest apartat.


## 2. Segona part

Afegeix el codi que veuràs a l'arxiu 2a_part.kt.

Fes que, en fer clic en una tasca del RecyclerView, es carregui el fragment per editar la tasca (no cal desar els canvis).

El botó tancar torna a la MainActivity.

### 2.1 Modificació del TasquesAdapter (1 punt)
Hauràs de modificar la classe adapter en els llocs necessaris per passar-li un listener.

### 2.2 Modificació del TasquesFragment (1 punt)
Hauràs de modificar el fragment per afegir-hi el listener.

### 2.3 Adequació del codi i dels layouts (1 punt)

(S'avaluarà la solució en general.)

- L'aplicació funciona com s'espera.
- Utilitza preferiblement la sintaxi pròpia de Kotlin.
- Utilitza el layout més adient en cada cas.
- Els layouts han d'estar correctament dimensionats. Fes atenció a si falten marges, si els elements se surten del seu parent, etc.
- Utilitza recursos en lloc de valors escrits directament al codi o als layouts: textos a `strings.xml` i colors a `colors.xml` (també els de l'apartat 1.5).
- Té en compte l'accessibilitat: descripcions (`contentDescription`) als elements gràfics que ho necessitin, contrast suficient entre text i fons, i mides de text i d'àrees tàctils adequades.

> Nota: només s'avaluarà l'aplicació amb el tema clar. No cal adaptar els colors al mode fosc.