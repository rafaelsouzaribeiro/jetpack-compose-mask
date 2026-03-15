# Mask (Jetpack Compose)

Projeto Android com exemplo de **máscara em `TextField`** usando `VisualTransformation` no Jetpack Compose.

Atualmente, o app demonstra dois campos no `MainActivity`:

- **Data de nascimento** com máscara `##/##/####`
- **CNPJ** com máscara `########/####-##`

Arquivo principal: `app/src/main/java/com/example/mask/MainActivity.kt`  
Transformação de máscara: `app/src/main/java/com/example/mask/lib/Mask.kt`

---

## Exemplo visual

> Coloque a imagem de demonstração em: `doc/images/exemplo-form.png`

![Exemplo de TextFields com máscara](doc/images/exemplo-form.jpeg)

---

## Opções de teclado: `text` e `number`
Adicionando máscara com o caractere `#` 

No Compose, o tipo do teclado virtual é definido em `KeyboardOptions`.

### 1) Número (`KeyboardType.Number`)

Indicado para campos exclusivamente numéricos, como data.


### 2) Texto e número(`KeyboardType.Text`)

Indicado para campos exclusivamente alfa-numéricos, como cnpj.

```kotlin
keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)

