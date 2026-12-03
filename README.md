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

Requiere Node y npm.

```bash
cd WebApp
npm install
npm run dev
```

## Correr la aplicación Android

Abrir `AndroidApp/` con Android Studio y correrla en un emulador o dispositivo.

## Licencia

[MIT](LICENSE)
