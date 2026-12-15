package fr.fms.contacts;

import fr.fms.contacts.model.Category;
import fr.fms.contacts.model.Contact;
import fr.fms.contacts.repository.CategoryRepository;
import fr.fms.contacts.repository.ContactRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ContactsApplication implements CommandLineRunner {

	private final ContactRepository contactRepository;
	private final CategoryRepository categoryRepository;

	public ContactsApplication(ContactRepository contactRepository, CategoryRepository categoryRepository) {
		this.contactRepository = contactRepository;
		this.categoryRepository = categoryRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(ContactsApplication.class, args);
	}

	@Override
	public void run(String... args) {

		// Initialize categories if they do not exist
		if (!categoryRepository.existsByNameIgnoreCase("professionnel")) {
			categoryRepository.save(new Category("professionnel"));
		}

		if (!categoryRepository.existsByNameIgnoreCase("personnel")) {
			categoryRepository.save(new Category("personnel"));
		}

		if (!categoryRepository.existsByNameIgnoreCase("famille")) {
			categoryRepository.save(new Category("famille"));
		}

		if (!categoryRepository.existsByNameIgnoreCase("amis")) {
			categoryRepository.save(new Category("amis"));
		}

		if (!categoryRepository.existsByNameIgnoreCase("autres")) {
			categoryRepository.save(new Category("autres"));
		}

		// Retrieve categories
		Category professionnel = categoryRepository.findByName("professionnel").get(0);
		Category personnel = categoryRepository.findByName("personnel").get(0);
		Category famille = categoryRepository.findByName("famille").get(0);
		Category amis = categoryRepository.findByName("amis").get(0);
		Category autres = categoryRepository.findByName("autres").get(0);

		// Initialize contacts if the database is empty
		if (contactRepository.count() == 0) {
			contactRepository.save(new Contact("Michel", "Sardou", "michouLaSarde@musik.fr", "06.66.33.22.11", "2 rue du cimetière 75000 Paris", null, "anniversaire le 09 juillet", personnel));
			contactRepository.save(new Contact("Patoche", "Sebastien", "lessardines@apero.gmail", "06.14.55.27.10", "2 avenue de la jonqueira Andorre", null, null, amis));
			contactRepository.save(new Contact("Lionel", "Messie", "legoaleador@foot.com", "06.20.10.00.01", "Buenos aires Argentine", null, "Pas très fort au foot", famille));
			contactRepository.save(new Contact("Tintin", "Emilou", "herge@herge.fr", "05.58.33.42.11", "chateau de moulinsar", "bande dessinée", null, autres));
			contactRepository.save(new Contact("Trifon", "Tournesol", "pendule64@herge.com", "04.62.37.62.19", "chateau de moulinsar", null, "un peu dur de la feuille", autres));
			contactRepository.save(new Contact("Michael", "Jordan", "mimidechicago@nba.fr", "06.23.23.23.23", "2 rue du palace Chicago", "bulls", "ne pas inviter pour faire un basket", amis));
			contactRepository.save(new Contact("Samuel", "Curran", "samuelcurran@fms.fr", "07.46.32.92.69", "645 impasse de la formation 64100 Bayonne", "fms", null, professionnel));
			contactRepository.save(new Contact("Margaux", "Rossi", "margauxrossi@fms.fr", "06.96.08.32.11", "68 avenue du touring 40100 Hossegor", "fms", "anniversaire le 17 septembre", professionnel));
			contactRepository.save(new Contact("Raphael", "Audouard", "raphaaudouard@fms.fr", "09.62.73.22.01", null, "fms", null, professionnel));
			contactRepository.save(new Contact("Bittori", "Alfaro", "bittorialfaro@fms.fr", "07.56.39.42.18", "avenue de la mer 64250 Bassussary", "fms", "anniversaire le 28 avril", professionnel));
			contactRepository.save(new Contact("Jacques", "Chirac", "president@france.fr", "09.06.33.22.11", "maison l'Elysée 75000 Paris", "retraite", "penser a emmener des fleurs", personnel));
			contactRepository.save(new Contact("Pierre", "Feuillciseau", "ladeconne@blague.com", "08.65.32.24.19", null, null, null, autres));
			contactRepository.save(new Contact("Olivier", "twist", "miniature@anime.fr", "07.36.93.27.01", "2 route du mississipi", null, null, personnel));
			contactRepository.save(new Contact("Mamie", "Jeanine", "tatasuzanne@yahoo.fr", "05.06.03.02.01", "chemin de l'epad 40140 Soustons", null, "anniversaire le 02 Janvier", famille));
			contactRepository.save(new Contact("Beinjamin", "Cousin", "garsdu45@hotmail.fr", "05.65.13.82.11", null, null, "anniversaire le 29 juillet", famille));
			contactRepository.save(new Contact("Tiger", "Woods", "unpetit18trous@golfplus.fr", "02.66.37.22.81", "rue du bien planque Newyork", "golfplus", "ennervant, veux toujours aller au golf", amis));
			contactRepository.save(new Contact("Antoine", "Dupond", "toto@rugby.fr", "07.62.73.82.91", "21 avenue du cassoulet 31000 Toulouse", "canalplus", null, amis));
			contactRepository.save(new Contact("Miss", "France", "missdu59@defontenay.fr", "01.56.33.77.11", "chemin aller retour 75000 fontenay", "miss france", "elle est pour la paix dans le monde", autres));
			contactRepository.save(new Contact("Maite", "Lassale", "unboncoupdemassue@matinale.fr", "05.58.41.23.01", "7 rue du poulet grille 40600 Rion des landes", null, "cuisine très bien", professionnel));
			contactRepository.save(new Contact("Michael", "Schumarer", "unepistedeski@bravo.fr", "02.66.33....---", "55 route de l'hopital Munich", null, null, famille));
		}
	}
	}

