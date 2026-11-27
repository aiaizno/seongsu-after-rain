# Seongsu After Rain

A walkable night-time map of Seongsu-dong, Seoul. Streets and buildings come from OpenStreetMap (© OpenStreetMap contributors, ODbL); four real shops have menus with sourced prices; F opens Kakao Roadview at your position.

- `index.html` is the whole game.
- GitHub Pages serves `index.html` directly; the Kakao JavaScript key is in the page (it is domain-restricted in Kakao Developers). `server.js` is an optional Node server that can inject `KAKAO_JS_KEY` instead.
- Deploy: Railway, start command `npm start`.
