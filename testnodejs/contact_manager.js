const sqlite3 = require('sqlite3').verbose();
const readline = require('readline');

// Connexion à la base de données
const db = new sqlite3.Database('contacts.db');

// Créer la table des contacts
db.run(`
  CREATE TABLE IF NOT EXISTS contacts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    phone TEXT NOT NULL
  )
`);

const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout
});

function addContact(name, phone) {
  db.run("INSERT INTO contacts (name, phone) VALUES (?, ?)", [name, phone], (err) => {
    if (err) console.error(err.message);
    else console.log(`Contact ${name} ajouté.`);
  });
}

function listContacts() {
  db.all("SELECT id, name, phone FROM contacts", [], (err, rows) => {
    if (err) console.error(err.message);
    else if (rows.length === 0) console.log("Aucun contact.");
    else rows.forEach(row => console.log(`ID: ${row.id}, Nom: ${row.name}, Téléphone: ${row.phone}`));
  });
}

function deleteContact(id) {
  db.run("DELETE FROM contacts WHERE id = ?", [id], (err) => {
    if (err) console.error(err.message);
    else console.log(`Contact ID ${id} supprimé.`);
  });
}

function main() {
  function prompt() {
    console.log("\n1. Ajouter un contact");
    console.log("2. Lister les contacts");
    console.log("3. Supprimer un contact");
    console.log("4. Quitter");
    rl.question("Choix : ", (choice) => {
      if (choice === "1") {
        rl.question("Nom : ", (name) => {
          rl.question("Téléphone : ", (phone) => {
            addContact(name, phone);
            prompt();
          });
        });
      } else if (choice === "2") {
        listContacts();
        prompt();
      } else if (choice === "3") {
        rl.question("ID du contact à supprimer : ", (id) => {
          deleteContact(id);
          prompt();
        });
      } else if (choice === "4") {
        db.close();
        rl.close();
      } else {
        console.log("Choix invalide.");
        prompt();
      }
    });
  }
  prompt();
}

main();
