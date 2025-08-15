require 'sqlite3'

# Connexion à la base de données
db = SQLite3::Database.new("contacts.db")

# Créer la table des contacts
db.execute <<-SQL
  CREATE TABLE IF NOT EXISTS contacts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    phone TEXT NOT NULL
  );
SQL

def add_contact(db, name, phone)
  db.execute("INSERT INTO contacts (name, phone) VALUES (?, ?)", [name, phone])
  puts "Contact #{name} ajouté."
end

def list_contacts(db)
  contacts = db.execute("SELECT id, name, phone FROM contacts")
  if contacts.empty?
    puts "Aucun contact."
  else
    contacts.each do |contact|
      puts "ID: #{contact[0]}, Nom: #{contact[1]}, Téléphone: #{contact[2]}"
    end
  end
end

def delete_contact(db, id)
  db.execute("DELETE FROM contacts WHERE id = ?", [id])
  puts "Contact ID #{id} supprimé."
end

# Menu interactif
loop do
  puts "\n1. Ajouter un contact"
  puts "2. Lister les contacts"
  puts "3. Supprimer un contact"
  puts "4. Quitter"
  print "Choix : "
  choice = gets.chomp

  case choice
  when "1"
    print "Nom : "
    name = gets.chomp
    print "Téléphone : "
    phone = gets.chomp
    add_contact(db, name, phone)
  when "2"
    list_contacts(db)
  when "3"
    print "ID du contact à supprimer : "
    id = gets.chomp
    delete_contact(db, id)
  when "4"
    break
  else
    puts "Choix invalide."
  end
end

db.close
