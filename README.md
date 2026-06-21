# Git examples

## Consideraciones previas

### 1.- Git es un SCM (Source Code Management)
- Sistema de control de versiones distribuido.
- Versiona código en formato texto.
- Trabaja con ramas.

#### Entonces
- No se debería versionar binarios (exe, jar, class, etc.)
- Crear fichero *.gitignore* para filtrar contenido que no se debe versionar.

### 2.- Se debe definir una fuente de verdad
- Desde donde empiece y termine todo evolución del código.
- Generalmente se llama "master" o "main". En lo que sigue la denominaremos rama principal.

#### Entonces
- Toda rama debe crearse a partir de la rama principal y debe finalizar allí.
- El contenido de una rama en desarrollo no se considera "verdad" hasta que se fusione con la rama principal.
- No se debería crear una rama a partir de otra en desarrollo.

### 3.- El desarrollar es amo y señor de la rama donde trabaja / una rama por desarrollador
- Es el responsable de la evolución del código en la rama.
- Puede elegir como trabajar en ella.

#### Entonces
- Debe estar pendiente de los cambios introducidos en la rama principal.
- Puede decidir hacer uno o varios commits
- Elige como sincronizar su rama con la principal.

## Escenario Inicial
```mermaid
gitGraph
    commit id: "Initial commit"
    commit id: "Structure project"
    
    branch feature/add-vargas-llosa
    checkout feature/add-vargas-llosa
    commit id: "Add Vargas Llosa"
    
    checkout main
    commit id: "Update README.md"
    
    branch feature/add-garcia-marquez
    checkout feature/add-garcia-marquez
    commit id: "Add Garcia Marquez"
    
```
## Escenario 1: Commit único, amend, merge main into feature
```mermaid
gitGraph
    commit id: "Initial commit"
    commit id: "Structure project"
    commit id: "Update README.md"
    
    branch feature/add-garcia-marquez
    checkout feature/add-garcia-marquez
    commit id: "Add Garcia Marquez"
    
```
``` bash
git commit --amend
```
``` bash
git fetch origin
git merge main
```
``` bash
git push --force origin feature/add-garcia-marquez
```
## Escenario 2: Commit único, squash, rebase feature onto main
``` bash
git add .
git commit -m "Update README.md"
git add .
git commit -m "Remove trailing spaces"
```
```mermaid
gitGraph
    commit id: "Initial commit"
    commit id: "Structure project"
    
    branch feature/add-vargas-llosa
    checkout feature/add-vargas-llosa
    commit id: "Add Vargas Llosa"
    commit id: "Update README.md"
    commit id: "Remove trailing spaces"
    
```
```mermaid
gitGraph
    commit id: "Initial commit"
    commit id: "Structure project"
    
    branch feature/add-vargas-llosa
    checkout feature/add-vargas-llosa
    commit id: "Add Vargas Llosa"
    
```
``` bash
git fetch origin
git rebase main
```
``` bash
git push --force origin feature/add-vargas-llosa
```