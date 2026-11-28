const http = require('http');
const fs = require('fs');
const path = require('path');
const os = require('os');

let PORT = 8080;
const filePath = path.join(__dirname, 'CaldePro_BR_Simulador.html');

function getLocalIp() {
    const interfaces = os.networkInterfaces();
    for (const name of Object.keys(interfaces)) {
        for (const iface of interfaces[name]) {
            if (iface.family === 'IPv4' && !iface.internal) {
                return iface.address;
            }
        }
    }
    return 'localhost';
}

const server = http.createServer((req, res) => {
    fs.readFile(filePath, (err, data) => {
        if (err) {
            res.writeHead(500, { 'Content-Type': 'text/plain; charset=utf-8' });
            res.end('Erro ao carregar CaldePro_BR_Simulador.html');
            return;
        }
        res.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
        res.end(data);
    });
});

server.on('error', (err) => {
    if (err.code === 'EADDRINUSE') {
        console.log(`  [AVISO] Porta ${PORT} em uso. Tentando porta ${PORT + 1}...`);
        PORT++;
        server.listen(PORT, '0.0.0.0');
    } else {
        console.error('Erro no servidor:', err);
    }
});

server.listen(PORT, '0.0.0.0', () => {
    const localIp = getLocalIp();
    console.log(`\n======================================================================`);
    console.log(`        CALDEPRO BR - SERVIDOR LOCAL ATIVO PARA O CELULAR            `);
    console.log(`======================================================================\n`);
    console.log(`  1. Certifique-se de que seu celular está no mesmo Wi-Fi deste PC.\n`);
    console.log(`  2. No navegador do seu celular (Chrome / Edge / Safari), acesse:`);
    console.log(`     👉 http://${localIp}:${PORT}\n`);
    console.log(`     Ou no computador:`);
    console.log(`     👉 http://localhost:${PORT}\n`);
    console.log(`  3. DICA DE OFICINA:`);
    console.log(`     No Chrome do celular, toque nos [ 3 pontinhos ] e selecione:`);
    console.log(`     "Adicionar à tela inicial" ou "Instalar Aplicativo".`);
    console.log(`     O CaldePro BR ganhará ícone de aplicativo nativo no celular!\n`);
    console.log(`======================================================================`);
    console.log(`  Pressione Ctrl + C nesta janela quando desejar encerrar.`);
    console.log(`======================================================================\n`);
});
