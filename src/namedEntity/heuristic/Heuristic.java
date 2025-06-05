package namedEntity.heuristic;

import java.io.Serializable;
import java.util.Map;
import java.util.List;
import static java.util.Map.entry;

public abstract class Heuristic implements Serializable {

	private static Map<String, String> categoryMap = Map.ofEntries(
			entry("Microsft", "Organization"), 
			entry("Apple", "Organization"), 
			entry("Google", "Organization"),
			entry("Musk", "LastName"),
			entry("Biden", "LastName"),
			entry("Trump", "LastName"),
			entry("Messi", "LastName"),
			entry("Federer", "LastName"),
			entry("USA", "Country"),
			entry("Russia", "Country"),
			entry("China", "Country"),
			entry("OpenAI", "Organization"),
			entry("Argentina", "Country"),
			entry("Milei", "LastName"),
			entry("Sheinbaum", "LastName"),
			entry("Djokovic", "LastName"),
			entry("Ledecky", "LastName"),
			entry("Duplantis", "LastName"),
			entry("Mijaín", "FirstName"),
			entry("Dion", "LastName"),
			entry("France", "Country"),
			entry("Azerbaijan", "Country"),
			entry("Chile", "Country"),
			entry("Peru", "Country"),
			entry("Venezuela", "Country"),
			entry("Washington", "City"),
			entry("Dubai", "City"),
			entry("Nvidia", "Organization"),
			entry("Amazon", "Organization"),
			entry("Meta", "Organization"),
			entry("Iphone", "Product"),
			entry("Zara", "Product"),
			entry("H&M", "Product"),
			entry("Windows", "Product"),
			entry("Linux", "Product"),
			entry("Uniqlo", "Product"),
			entry("Dune", "Product"),
			entry("AirPods", "Product"),
			entry("Xbox", "Product"),
			entry("ChatGPT", "Product"),
			entry("TikTok", "Product"),
			entry("Instagram", "Product"),
			entry("Olympics", "Event"),
			entry("Elections", "Event"),
			entry("COP29", "Event"),
			entry("WorldCup", "Event"),
			entry("Lollapalooza", "Event"),
			entry("BRICS", "Event"),
			entry("Eurovision", "Event"),
			entry("Knotfest", "Event"),
			entry("Earthquake", "Event"),
			entry("Championship", "Event"),
			entry("January", "Date"),
			entry("February", "Date"),
			entry("March", "Date"),
			entry("April", "Date"),
			entry("May", "Date"),
			entry("June", "Date"),
			entry("July", "Date"),
			entry("August", "Date"),
			entry("September", "Date"),
			entry("October", "Date"),
			entry("November", "Date"),
			entry("December", "Date")
			);
	
	private static Map<String, List<String>> topicsMap = Map.ofEntries(
		entry("Microsft", List.of("Others")), 
		entry("Apple", List.of("Others")), 
		entry("Google", List.of("Others")),
		entry("Musk", List.of("Others")),
		entry("Biden", List.of("Politics", "International")),
		entry("Trump", List.of("Politics", "International")),
		entry("Messi", List.of("Sports", "Soccer")),
		entry("Federer", List.of("Sports", "Tenis")),
		entry("USA", List.of("Others")),
		entry("Russia", List.of("Others")),
		entry("China", List.of("Others")),
		entry("OpenAI", List.of("Others")),
		entry("Argentina", List.of("Others")),
		entry("Milei", List.of("Politics", "International")),
		entry("Sheinbaum", List.of("Politics", "International")),
		entry("Djokovic", List.of("Sports", "Tenis")),
		entry("Ledecky", List.of("Sports", "OthersSports")),
		entry("Duplantis", List.of("Sports", "OthersSports")),
		entry("Mijaín", List.of("Sports", "OthersSports")),
		entry("Dion", List.of("Culture", "Music")),
		entry("France", List.of("Others")),
		entry("Azerbaijan", List.of("Others")),
		entry("Chile", List.of("Others")),
		entry("Peru", List.of("Others")),
		entry("Venezuela", List.of("Others")),
		entry("Washington", List.of("Others")),
		entry("Dubai", List.of("Others")),
		entry("Nvidia", List.of("Others")),
		entry("Amazon", List.of("Others")),
		entry("Meta", List.of("Others")),
		entry("Iphone", List.of("Others")),
		entry("Zara", List.of("Culture", "OthersCulture")),
		entry("H&M", List.of("Culture", "OthersCulture")),
		entry("Windows", List.of("Others")),
		entry("Linux", List.of("Others")),
		entry("Uniqlo", List.of("Culture", "OthersCulture")),
		entry("Dune", List.of("Culture", "Cinema")),
		entry("AirPods", List.of("Others")),
		entry("Xbox", List.of("Others")),
		entry("ChatGPT", List.of("Others")),
		entry("TikTok", List.of("Others")),
		entry("Instagram", List.of("Others")),
		entry("Olympics", List.of("Sports", "OthersSports")),
		entry("Elections", List.of("Politics", "National")),
		entry("COP29", List.of("Politics", "International")),
		entry("WorldCup", List.of("Sports", "Soccer")),
		entry("Lollapalooza", List.of("Culture", "Music")),
		entry("BRICS", List.of("Politics", "International")),
		entry("Eurovision", List.of("Culture", "Music")),
		entry("Knotfest", List.of("Culture", "Music")),
		entry("Earthquake", List.of("Others")),
		entry("Championship", List.of("Sports", "OthersSports")),
		entry("January", List.of("Others")),
		entry("February", List.of("Others")),
		entry("March", List.of("Others")),
		entry("April", List.of("Others")),
		entry("May", List.of("Others")),
		entry("June", List.of("Others")),
		entry("July", List.of("Others")),
		entry("August", List.of("Others")),
		entry("September", List.of("Others")),
		entry("October", List.of("Others")),
		entry("November", List.of("Others")),
		entry("December", List.of("Others"))
	);

	Map<String, Map<String, String>> attrMap = Map.ofEntries(
			entry("Microsft", Map.of(
				"Canon", "Microsoft Corporation",
				"MemberQuantity", String.valueOf(228000),
				"OrgType", "Technology"
			)), 
			entry("Apple", Map.of(
				"Canon", "Apple Inc.",
				"MemberQuantity", String.valueOf(164000),
				"OrgType", "Technology"
			)), 
			entry("Google", Map.of(
				"Canon", "Google LLC",
				"MemberQuantity", String.valueOf(182502),
				"OrgType", "Technology"
			)),
			entry("Musk", Map.of(
				"Canon", "Musk",
				"Origin", "English"
			)),
			entry("Biden", Map.of(
				"Canon", "Biden",
				"Origin", "English"
			)),
			entry("Trump", Map.of(
				"Canon", "Trump",
				"Origin", "English"
			)),
			entry("Messi", Map.of(
				"Canon", "Messi",
				"Origin", "Italian"
			)),
			entry("Federer", Map.of(
				"Canon", "Federer",
				"Origin", "Swiss"
			)),
			entry("USA", Map.of(
				"Population", "340000000",
				"OfficialLanguage", "English"
			)),
			entry("Russia", Map.of(
				"Population", "143000000",
				"OfficialLanguage", "Russian"
			)),
			entry("China", Map.of(
				"Population", "1411000000",
				"OfficialLanguage", "Chinese"
			)),
			entry("OpenAI", Map.of(
				"Canon", "OpenAI",
				"MemberQuantity", String.valueOf(700),
				"OrgType", "Software"
			)),
			entry("Argentina", Map.of(
				"Population", "45000000",
				"OfficialLanguage", "Spanish"
			)),
			entry("Milei", Map.of(
				"Canon", "Milei",
				"Origin", "Italian"
			)),
			entry("Sheinbaum", Map.of(
				"Canon", "Sheinbaum",
				"Origin", "Jewish"
			)),
			entry("Djokovic", Map.of(
				"Canon", "Djokovic",
				"Origin", "Serbian"
			)),
			entry("Ledecky", Map.of(
				"Canon", "Ledecky",
				"Origin", "Czech"
			)),
			entry("Duplantis", Map.of(
				"Canon", "Duplantis",
				"Origin", "French"
			)),
			entry("Mijaín", Map.of(
				"Canon", "Mijaín",
				"Origin", "Spanish",
				"Alternative", "Mija"
			)),
			entry("Dion", Map.of(
				"Canon", "Dion",
				"Origin", "French"
			)),
			entry("France", Map.of(
				"Population", "68000000",
				"OfficialLanguage", "French"
			)),
			entry("Azerbaijan", Map.of(
				"Population", "10000000",
				"OfficialLanguage", "Azeri"
			)),
			entry("Chile", Map.of(
				"Population", "19000000",
				"OfficialLanguage", "Spanish"
			)),
			entry("Peru", Map.of(
				"Population", "33000000",
				"OfficialLanguage", "Spanish"
			)),
			entry("Venezuela", Map.of(
				"Population", "23000000",
				"OfficialLanguage", "Spanish"
			)),
			entry("Washington", Map.of(
				"Country", "USA",
				"Capital", "True",
				"Population", "7900000"
			)),
			entry("Dubai", Map.of(
				"Country", "United Arab Emirates",
				"Capital", "True",
				"Population", "3000000"
			)),
			entry("Nvidia", Map.of(
				"Canon", "NVIDIA Corporation",
				"MemberQuantity", String.valueOf(26196),
				"OrgType", "Technology"
			)),
			entry("Amazon", Map.of(
				"Canon", "Amazon Inc.",
				"MemberQuantity", String.valueOf(1608000),
				"OrgType", "Commerce"
			)),
			entry("Meta", Map.of(
				"Canon", "Meta Platforms Inc.",
				"MemberQuantity", String.valueOf(58604),
				"OrgType", "Technology"
			)),
			entry("Iphone", Map.of(
				"Commercial", "True",
				"Producer", "Apple"
			)),
			entry("Zara", Map.of(
				"Commercial", "True",
				"Producer", "Zara"
			)),
			entry("H&M", Map.of(
				"Commercial", "True",
				"Producer", "H&M"
			)),
			entry("Windows", Map.of(
				"Commercial", "True",
				"Producer", "Microsoft"
			)),
			entry("Linux", Map.of(
				"Commercial", "False",
				"Producer", "Linux Foundation"
			)),
			entry("Uniqlo", Map.of(
				"Commercial", "True",
				"Producer", "Uniqlo"
			)),
			entry("Dune", Map.of(
				"Commercial", "True",
				"Producer", "Frank Herbert"
			)),
			entry("AirPods", Map.of(
				"Commercial", "True",
				"Producer", "Apple"
			)),
			entry("Xbox", Map.of(
				"Commercial", "True",
				"Producer", "Microsoft"
			)),
			entry("ChatGPT", Map.of(
				"Commercial", "True",
				"Producer", "OpenAI"
			)),
			entry("TikTok", Map.of(
				"Commercial", "True",
				"Producer", "ByteDance"
			)),
			entry("Instagram", Map.of(
				"Commercial", "True",
				"Producer", "Meta"
			)),
			entry("Olympics", Map.of(
				"Canon", "Olympics",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("Elections", Map.of(
				"Canon", "Elections",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("COP29", Map.of(
				"Canon", "COP29",
				"Date", "November 2024",
				"Recurrent", "False"
			)),
			entry("WorldCup", Map.of(
				"Canon", "World Cup",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("Lollapalooza", Map.of(
				"Canon", "Lollapalooza",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("BRICS", Map.of(
				"Canon", "BRICS meeting",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("Eurovision", Map.of(
				"Canon", "Eurovision",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("Knotfest", Map.of(
				"Canon", "Knotfest",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("Earthquake", Map.of(
				"Canon", "Earthquake",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("Championship", Map.of(
				"Canon", "Others Championships",
				"Date", "Variable",
				"Recurrent", "True"
			)),
			entry("January", Map.of(
				"Canon", "January"
			)),
			entry("February", Map.of(
				"Canon", "February"
			)),
			entry("March", Map.of(
				"Canon", "March"
			)),
			entry("April", Map.of(
				"Canon", "April"
			)),
			entry("May", Map.of(
				"Canon", "May"
			)),
			entry("June", Map.of(
				"Canon", "June"
			)),
			entry("July", Map.of(
				"Canon", "July"
			)),
			entry("August", Map.of(
				"Canon", "August"
			)),
			entry("September", Map.of(
				"Canon", "September"
			)),
			entry("October", Map.of(
				"Canon", "October"
			)),
			entry("November", Map.of(
				"Canon", "November"
			)),
			entry("December", Map.of(
				"Canon", "December"
			))
	);
	
	public String getCategory(String entity){
		return categoryMap.get(entity);
	}
	
	public List<String> getTopics(String entity) {
		return topicsMap.get(entity);
	}

	public Map<String, String> getAttributes(String entity) {
		return attrMap.get(entity);
	}
	
	public abstract boolean isEntity(String word);
		
}
