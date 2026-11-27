// Seongsu After Rain: serves the single-page game and injects the Kakao JavaScript key from the environment.
import { createServer } from 'node:http';
import { readFileSync } from 'node:fs';

const key = process.env.KAKAO_JS_KEY || '';
const html = readFileSync(new URL('./index.html', import.meta.url), 'utf8')
  .replace('__KAKAO_JS_KEY__', /^[0-9a-f]{32}$/i.test(key) ? key : '__KAKAO_JS_KEY__');

createServer((req, res) => {
  if (req.url === '/healthz') { res.writeHead(200, { 'content-type': 'text/plain' }); return res.end('ok'); }
  res.writeHead(200, { 'content-type': 'text/html; charset=utf-8', 'cache-control': 'public, max-age=300' });
  res.end(html);
}).listen(Number(process.env.PORT) || 3000, () => console.log('listening'));
