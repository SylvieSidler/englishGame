package englishProject;

import englishProject.database.QuestionDAO;

public class BibliothequeBuilder {

    public static void createDatabase() {

        QuestionDAO.addQuestion(
                "/images/Big_Ben.jpg",
                "Big Ben",
                "Big Ben is located in London and is a famous clock tower.",
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/Bath.jpg",
                "Bath",
                "Bath is a famous city known for it's roman bath",
                "monuments",
                "England"
        );

        QuestionDAO.addQuestion(
                "/images/bison.jpeg",
                "Buffalo",
                "Buffalos are ", // TODO
                "animals",
                "USA");

        QuestionDAO.addQuestion(
                "/images/Brooklyn_Bridge.jpg", // FIXME
                "Brooklyn Bridge",
                "Brooklyn Bridge is a historic suspension bridge connecting Manhattan and Brooklyn, offering stunning views",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/Buckingham_Palace.jpg",
                "Buckingham Palace",
                "Buckingham Palace is the official residence of the British monarch in London",
                "monuments",
                "England");


        QuestionDAO.addQuestion(
                "/images/Calais_stones.jpeg", // FIXME
                "Calais Stones",
                "Cal", // TODO
                "monuments",
                "Scotland");

        QuestionDAO.addQuestion(
                "/images/cambridge_university.jpg",
                "Cambridge University",
                "Cambridge University is one of the world’s most prestigious universities, known for their historic colleges and academic excellence",
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/Capitol.jpg",
                "U.S. Capitol",
                "U.S. Capitol (Washington, D.C.) is the seat of the U.S. Congress, featuring an iconic dome.",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/caribou.jpg",
                "Caribou",
                "Caribou is a famous animal from Canada",
                "animals",
                "Canada");

        QuestionDAO.addQuestion(
                "/images/castor.jpg",
                "Beaver",
                "Beaver is a famous animal from Canada",
                "animals",
                "Canada");

        QuestionDAO.addQuestion(
                "/images/Central_Park.jpg",
                "Central Park",
                "Central Park is a massive urban park in the heart of Manhattan, known for its scenic beauty and landmarks ",
                "places",
                "USA");

        //QuestionDAO.addQuestion( // FIXME ?
        //        "/images/chardon.jpeg"
        //);

        QuestionDAO.addQuestion(
                "/images/chateau_dublin.jpg",
                "Dublin Castle",
                "Dublin Castle is a historic fortress and former seat of British rule in Ireland",
                "monuments",
                "Ireland");

        QuestionDAO.addQuestion(
                "/images/chutes_du_niagara.jpg",
                "Niagara Falls",
                "Niagara Falls are is ne of the world’s most famous waterfalls, straddling the border between Canada and the U.S ",
                "places",
                "USA");

        // Avant : USA and Canada : passe pas en DB qui vérifie zone IN ('England', 'Scotland', 'USA', 'Australia', 'Ireland', 'Canada', 'New Zealand')

        QuestionDAO.addQuestion(
                "/images/chutes_du_niagara.jpg",
                "Niagara Falls",
                "Niagara Falls are is ne of the world’s most famous waterfalls, straddling the border between Canada and the U.S ",
                "places",
                "Canada");

        QuestionDAO.addQuestion(
                "/images/cloud_gate.jpeg",
                "Cloud gate",
                "Cloud gate is a reflective sculpture, also known as \"The Bean,\" located in Millennium Park (Chicago)",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/colline_du_parlement.jpg",
                "Parliament Hill",
                "Parliament Hill is the political heart of Canada, home to the country’s government buildings",
                "monuments",
                "Canada");

        QuestionDAO.addQuestion(
                "/images/donegal.jpg",
                "Giant's Causeway",
                "Giant’s Causeway is a natural wonder featuring thousands of hexagonal basalt columns formed by volcanic activity.",
                "places",
                "Ireland");

        QuestionDAO.addQuestion(
                "/images/edinburgh_castle.jpg",
                "Edinburgh Castle",
                "Edinburgh Castle is a historic fortress on Castle Rock, overlooking the Scottish capital",
                "monuments",
                "Scotland");

        QuestionDAO.addQuestion(
                "/images/empire_state_building.jpg",
                "Empire State Building",
                "The Empire State Building (New York) is a famous Art Deco skyscraper offering breathtaking views from its observation deck",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/Gherkin.jpg", // FIXME
                "Gherkin",
                "fpeqkf", // TODO
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/golden-gate-bridge.jpg",
                "Golden Gate Bridge",
                "The Golden Gate Bridge (San Francisco)is one of the world’s most famous suspension bridges, known for its red-orange color and stunning views",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/grand_canyon.jpg",
                "Grand Canyon",
                "Grand Canyon (Arizona) is a breathtaking natural wonder, known for its vast size and stunning landscapes",
                "places",
                "USA");

        QuestionDAO.addQuestion(
                "/images/Hadrian's_Wall.jpg",
                "Hadrian's Wall",
                "Hadrian’s Wall is a Roman-era fortification marking the northern boundary of the Roman Empire in Britain.",
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/harbour_bridge.jpeg",
                "Sydney Harbour Bridge",
                "Sydney Harbour Bridge is a massive steel bridge connecting the city’s northern and southern shores.",
                "monuments",
                "Australia");

        QuestionDAO.addQuestion(
                "/images/harvard.jpg",
                "Harvard University",
                "", // TODO
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/Hobbiton.jpg",
                "Hobbiton",
                "Hobbiton is the real-life movie set of the Shire from The Lord of the Rings and The Hobbit",
                "places",
                "New Zealand");

        QuestionDAO.addQuestion(
                "/images/Holyroodhouse.jpg",
                "The Palace of Holyroodhouse",
                "The Palace of Holyroodhouse is the official residence of King Charles the 3rd when he visits Edinburgh.",
                "monuments",
                "Scotland");

        QuestionDAO.addQuestion(
                "/images/kangourou.jpg",
                "Kangaroo",
                "Kangaroo is a famous animal from Autralia",
                "animals",
                "Australia");

        QuestionDAO.addQuestion(
                "/images/koala.jpg",
                "Koala",
                "Koala is a famous animal from Autralia",
                "animals",
                "Australia");

        QuestionDAO.addQuestion(
                "/images/lincoln_memorial.jpg",
                "Lincoln Memorial",
                "Lincoln Memorial (Washington, D.C.) is a monument honoring Abraham Lincoln, with a grand statue of the former president.",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/loch_ness.jpg",
                "Loch Ness",
                "", // TODO
                "places",
                "Scotland");

        QuestionDAO.addQuestion(
                "/images/london_eye.jpg",
                "London Eye",
                "London Eye is a giant Ferris wheel on the South Bank of the Thames, offering panoramic views of London",
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/london_tower.jpg",
                "London Tower",
                "London Tpwer is a medieval fortress and former royal palace, home to the Crown Jewels and a history of intrigue",
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/london_tower_bridge.jpg",
                "London Tower Bridge",
                "London Tower Bridge is a 19th-century bascule and suspension bridge, famous for its architecture and stunning views of the Thames.",
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/lynx.jpeg",
                "Lynx",
                "Lynx is a famous animal from Canada",
                "animals",
                "Canada"
        );

        QuestionDAO.addQuestion(
                "/images/maison_blanche.jpg",
                "White House",
                "White House (Washington, D.C.) is the official residence and workplace of the U.S. president.",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/milford_sound.jpg",
                "Milford Sound",
                "Milford Sound a breathtaking fjord known for its dramatic cliffs and waterfalls",
                "places",
                "New Zealand");

        QuestionDAO.addQuestion(
                "/images/Mont_Cook.jpg",
                "Mont Cook",
                "Mount Cook is the New Zealand’s highest peak, offering stunning alpine scenery",
                "places",
                "New Zealand");

        QuestionDAO.addQuestion(
                "/images/monument_valley.jpg",
                "Monument Valley",
                "", // TODO
                "places",
                "USA");

        QuestionDAO.addQuestion(
                "/images/morse.jpg",
                "Morse",
                "Morse is a famous animal from Canada",
                "animals",
                "Canada");

        QuestionDAO.addQuestion(
                "/images/Mount_Rushmore.jpg",
                "Mount Rushmore",
                "Mount Rushmore (South Dakota) is a massive sculpture featuring the faces of four U.S. presidents carved into a mountain",
                "places",
                "USA");

        QuestionDAO.addQuestion(
                "/images/National_Mall.jpg",
                "National Mall",
                "", // TODO
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/old_quebec.jpg",
                "Old Quebec",
                "", // TODO
                "monuments",
                "Canada");

        QuestionDAO.addQuestion(
                "/images/orignal.jpg",
                "Moose",
                "Moose is a famous animal from Canada",
                "animals",
                "Canada");

        QuestionDAO.addQuestion(
                "/images/ornithorynque.jpg",
                "Platypus",
                "Platypus is a famous animal from Australia",
                "animals",
                "Australia");

        QuestionDAO.addQuestion(
                "/images/Pygargue_tete_blanche.jpg",
                "", // FIXME
                "", // TODO
                "animals",
                "USA");

        QuestionDAO.addQuestion(
                "/images/quokka.jpg",
                "Quokka",
                "Quokka is a famous animal from Australia",
                "animals",
                "Australia"

        );

        QuestionDAO.addQuestion(
                "/images/rotorua.jpg",
                "Rotorua Geysers",
                "Rotorua Geysers is a geothermal wonderland with hot springs, mud pools, and erupting geysers",
                "places",
                "New Zealand");

        QuestionDAO.addQuestion(
                "/images/skara_brae.jpg",
                "Skara Brae",
                "", // TODO
                "places",
                "Scotland");

        QuestionDAO.addQuestion(
                "/images/Smithsonian_institution.jpg",
                "Smithsonian Institution",
                "Smithsonian Institution (Washington, D.C.) is a network of museums, including the National Air and Space Museum and the Natural History Museum.",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/St_Patrick's_Cathedral.jpg",
                "St Patrick's Cathedral",
                "", // TODO
                "monuments",
                "Ireland");

        QuestionDAO.addQuestion(
                "/images/statue_of_liberty.jpeg",
                "Statue of Liberty",
                "Statue of Liberty (New York) is a symbol of freedom and democracy, gifted by France in 1886",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/stonehenge.jpg",
                "Stonehenge",
                "Stonehenge is a mysterious prehistoric stone circle in England, believed to have been used for rituals.",
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/Sydneyoperahouse.jpg",
                "Sydney Opera House",
                "Sydney Opera House is an architectural masterpiece and cultural icon, known for its sail-like design",
                "monuments",
                "Australia");

        QuestionDAO.addQuestion(
                "/images/tour_cn.jpg",
                "CN Tower",
                "CN Tower (Toronto) is one of the tallest towers in the world, offering stunning city views.",
                "monuments",
                "Canada");

        //QuestionDAO.addQuestion(
        //        "/images/trefle.jpeg"
        //);

        QuestionDAO.addQuestion(
                "/images/uluru.jpeg",
                "Uluru",
                "Uluru (Ayers Rock) is a sacred red rock formation in the Australian Outback, significant to the Aboriginal people",
                "monuments",
                "Australia");

        QuestionDAO.addQuestion(
                "/images/Washington_Monument.jpg",
                "Washington Monument",
                "Washington Monument (Washington, D.C.) is a tall obelisk commemorating the first U.S. president, George Washington",
                "monuments",
                "USA");

        QuestionDAO.addQuestion(
                "/images/westminster_abbey.jpg",
                "Westminster Abbey",
                "Westminster Abbey is a historic site where British monarchs are crowned and many notable figures are buried.",
                "monuments",
                "England");

        QuestionDAO.addQuestion(
                "/images/wombat.jpeg",
                "Wombat",
                "Wombat is a famous animal from Australia",
                "animals",
                "Australia"
        );

        QuestionDAO.addQuestion(
                "/images/Cliffs_Moher.jpeg",
                "Cliffs of Moher",
                "Cliffs of Moher is towering sea cliffs offering spectacular views of the Atlantic Ocean.",
                "places",
                "Ireland");

    }
}
