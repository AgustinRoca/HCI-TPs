# HCI-TPs

Trabajos prácticos de Interacción Hombre-Computadora (ITBA): una aplicación de hogar inteligente para controlar
dispositivos (luces, puertas, aires acondicionados, etc.) desde la web y desde Android.

- `WebApp/`: aplicación web en Vue 2 y Vuetify.
- `AndroidApp/`: aplicación Android en Java (HouseITBA), SDK 24 a 28.
- `Diseños/`: diseños de las interfaces web y móvil en Adobe XD.
- `Docs/DeviceTypes.json`: los tipos de dispositivo que expone la API.

Las dos aplicaciones usan la API de dispositivos que provee la cátedra, que no está en este repositorio. Esperan que
corra en el puerto 8080 (`http://localhost:8080/api/` en la web; la IP se configura en el código de la app Android).

## Correr la aplicación web

Requiere Node 12 (la versión de `node-sass` del lockfile no compila con versiones más nuevas) y yarn.

```bash
cd WebApp
yarn install
yarn dev
```

`yarn test:unit` corre los tests de las funciones auxiliares (`src/js/utils.js`).

## Correr la aplicación Android

Abrir `AndroidApp/` con Android Studio y correrla en un emulador o dispositivo.

## Integración continua

GitHub Actions compila las dos aplicaciones en cada push (`.github/workflows/ci.yml`): la web con Node 12 (tests y
build) y la de Android con JDK 8 (`assembleDebug` y tests unitarios). No hay tests contra la API, porque no está en el
repositorio.

## Créditos y contenido de terceros

- La aplicación web parte de la plantilla
  [Vuetify Material Dashboard](https://github.com/creativetimofficial/vuetify-material-dashboard) de Creative Tim
  (MIT, Copyright (c) 2019 Creative Tim). Su licencia está en
  [`WebApp/LICENSE-vuetify-material-dashboard.md`](WebApp/LICENSE-vuetify-material-dashboard.md). Las imágenes del
  menú lateral se cargan desde la demo de Creative Tim (`demos.creative-tim.com`).
- Origen no identificado: las imágenes `WebApp/src/assets/defaultRoomImage.jpg` y
  `WebApp/src/assets/defaultRoutineImage.jpg`, los avatares `Defual_Profile.jpeg` y `Defualt_Profile_Male.jpeg` (sin
  uso) y el ícono de la app Android. No sabemos de dónde salieron ni bajo qué licencia están.

## Licencia

[MIT](LICENSE), salvo el contenido de terceros de la sección anterior.
