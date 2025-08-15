import sqlite3

# Connexion à la base de données (crée un fichier contacts.db si inexistant)
conn = sqlite3.connect('contacts.db')
cursor = conn.cursor()

# Créer la table des contacts
cursor.execute('''
    CREATE TABLE IF NOT EXISTS contacts (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        name TEXT NOT NULL,
        phone TEXT NOT NULL
    )
''')
conn.commit()

def add_contact(name, phone):
    cursor.execute("INSERT INTO contacts (name, phone) VALUES (?, ?)", (name, phone))
    conn.commit()
    print(f"Contact {name} ajouté.")

def list_contacts():
    cursor.execute("SELECT id, name, phone FROM contacts")
    contacts = cursor.fetchall()
    if not contacts:
        print("Aucun contact.")
    else:
        for contact in contacts:
            print(f"ID: {contact[0]}, Nom: {contact[1]}, Téléphone: {contact[2]}")

def delete_contact(contact_id):
    cursor.execute("DELETE FROM contacts WHERE id = ?", (contact_id,))
    conn.commit()
    print(f"Contact ID {contact_id} supprimé.")

# Exemple d'utilisation
def main():
    while True:
        print("\n1. Ajouter un contact")
        print("2. Lister les contacts")
        print("3. Supprimer un contact")
        print("4. Quitter")
        choice = input("Choix : ")

        if choice == "1":
            name = input("Nom : ")
            phone = input("Téléphone : ")
            add_contact(name, phone)
        elif choice == "2":
            list_contacts()
        elif choice == "3":
            contact_id = input("ID du contact à supprimer : ")
            delete_contact(contact_id)
        elif choice == "4":
            break
        else:
            print("Choix invalide.")

    conn.close()

if __name__ == "__main__":
    main()
