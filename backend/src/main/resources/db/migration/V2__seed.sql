-- Seed user (password set up properly in Phase 3 when auth lands)
INSERT INTO users (username, password_hash)
VALUES ('aaron', 'placeholder-set-in-phase-3');

-- Small starter catalog. Replaced by the real Scryfall oracle_cards bulk import in Phase 3.
INSERT INTO cards (id, name, mana_cost, cmc, type_line, oracle_text, color_identity, legality_commander) VALUES
('1a2b3c40-11aa-4b01-9c01-000000000001', 'Plains', NULL, 0, 'Basic Land - Plains', '({T}: Add {W}.)', 'W', 'legal'),
('1a2b3c40-11aa-4b02-9c02-000000000002', 'Island', NULL, 0, 'Basic Land - Island', '({T}: Add {U}.)', 'U', 'legal'),
('1a2b3c40-11aa-4b03-9c03-000000000003', 'Swamp', NULL, 0, 'Basic Land - Swamp', '({T}: Add {B}.)', 'B', 'legal'),
('1a2b3c40-11aa-4b04-9c04-000000000004', 'Mountain', NULL, 0, 'Basic Land - Mountain', '({T}: Add {R}.)', 'R', 'legal'),
('1a2b3c40-11aa-4b05-9c05-000000000005', 'Forest', NULL, 0, 'Basic Land - Forest', '({T}: Add {G}.)', 'G', 'legal'),
('2b3c4d50-22bb-4c01-9d01-000000000006', 'Krenko, Mob Boss', '{3}{R}', 4, 'Legendary Creature - Goblin Warrior', '{T}: Create X 1/1 red Goblin creature tokens, where X is the number of Goblins you control.', 'R', 'legal'),
('2b3c4d50-22bb-4c02-9d02-000000000007', 'Atraxa, Praetors'' Voice', '{G}{W}{U}{B}', 4, 'Legendary Creature - Phyrexian Angel Horror', 'Flying, vigilance, deathtouch, lifelink. At the beginning of your end step, proliferate.', 'WUBG', 'legal'),
('2b3c4d50-22bb-4c03-9d03-000000000008', 'Muldrotha, the Gravetide', '{3}{B}{G}{U}', 6, 'Legendary Creature - Elemental Avatar', 'During each of your turns, you may play a land and cast a permanent spell of each permanent type from your graveyard.', 'UBG', 'legal'),
('2b3c4d50-22bb-4c04-9d04-000000000009', 'Edgar Markov', '{3}{R}{W}{B}', 6, 'Legendary Creature - Vampire Knight', 'Eminence: create a 1/1 Vampire token whenever you cast a Vampire spell.', 'WBR', 'legal'),
('2b3c4d50-22bb-4c05-9d05-000000000010', 'The Ur-Dragon', '{4}{W}{U}{B}{R}{G}', 9, 'Legendary Creature - Dragon Avatar', 'Eminence: Dragon spells you cast cost {1} less.', 'WUBRG', 'legal'),
('2b3c4d50-22bb-4c06-9d06-000000000011', 'Thrasios, Triton Hero', '{G}{U}', 2, 'Legendary Creature - Merfolk Wizard', 'Partner. {4}: Scry 1, then reveal the top card of your library.', 'GU', 'legal'),
('2b3c4d50-22bb-4c07-9d07-000000000012', 'Tymna the Weaver', '{1}{W}{B}', 3, 'Legendary Creature - Human Cleric', 'Partner. Lifelink-ish card draw for combat damage to players.', 'WB', 'legal'),
('3c4d5e60-33cc-4d01-9e01-000000000013', 'Sol Ring', '{1}', 1, 'Artifact', '{T}: Add {C}{C}.', '', 'legal'),
('3c4d5e60-33cc-4d02-9e02-000000000014', 'Arcane Signet', '{2}', 2, 'Artifact', '{T}: Add one mana of any color in your commander''s color identity.', '', 'legal'),
('3c4d5e60-33cc-4d03-9e03-000000000015', 'Command Tower', NULL, 0, 'Land', '{T}: Add one mana of any color in your commander''s color identity.', '', 'legal'),
('3c4d5e60-33cc-4d04-9e04-000000000016', 'Counterspell', '{U}{U}', 2, 'Instant', 'Counter target spell.', 'U', 'legal'),
('3c4d5e60-33cc-4d05-9e05-000000000017', 'Lightning Bolt', '{R}', 1, 'Instant', 'Lightning Bolt deals 3 damage to any target.', 'R', 'legal'),
('3c4d5e60-33cc-4d06-9e06-000000000018', 'Swords to Plowshares', '{W}', 1, 'Instant', 'Exile target creature. Its controller gains life equal to its power.', 'W', 'legal'),
('3c4d5e60-33cc-4d07-9e07-000000000019', 'Path to Exile', '{W}', 1, 'Instant', 'Exile target creature. Its controller may search for a basic land.', 'W', 'legal'),
('3c4d5e60-33cc-4d08-9e08-000000000020', 'Cultivate', '{2}{G}', 3, 'Sorcery', 'Search for two basic lands: one onto the battlefield tapped, one to hand.', 'G', 'legal'),
('3c4d5e60-33cc-4d09-9e09-000000000021', 'Kodama''s Reach', '{2}{G}', 3, 'Sorcery - Arcane', 'Search for two basic lands: one onto the battlefield tapped, one to hand.', 'G', 'legal'),
('3c4d5e60-33cc-4d10-9e10-000000000022', 'Farseek', '{1}{G}', 2, 'Sorcery', 'Search your library for a Plains, Island, Swamp, or Mountain card.', 'G', 'legal'),
('3c4d5e60-33cc-4d11-9e11-000000000023', 'Llanowar Elves', '{G}', 1, 'Creature - Elf Druid', '{T}: Add {G}.', 'G', 'legal'),
('3c4d5e60-33cc-4d12-9e12-000000000024', 'Birds of Paradise', '{G}', 1, 'Creature - Bird', 'Flying. {T}: Add one mana of any color.', 'G', 'legal'),
('3c4d5e60-33cc-4d13-9e13-000000000025', 'Rhystic Study', '{2}{U}', 3, 'Enchantment', 'Whenever an opponent casts a spell, you may draw a card unless they pay {1}.', 'U', 'legal'),
('3c4d5e60-33cc-4d14-9e14-000000000026', 'Cyclonic Rift', '{1}{U}', 2, 'Instant', 'Return target nonland permanent you don''t control to its owner''s hand. Overload {6}{U}.', 'U', 'legal'),
('3c4d5e60-33cc-4d15-9e15-000000000027', 'Smothering Tithe', '{3}{W}', 4, 'Enchantment', 'Whenever an opponent draws a card, you may create a Treasure unless they pay {2}.', 'W', 'legal'),
('3c4d5e60-33cc-4d16-9e16-000000000028', 'Wrath of God', '{2}{W}{W}', 4, 'Sorcery', 'Destroy all creatures. They can''t be regenerated.', 'W', 'legal'),
('3c4d5e60-33cc-4d17-9e17-000000000029', 'Blasphemous Act', '{8}{R}', 9, 'Sorcery', 'This spell costs {1} less for each creature. Deals 13 damage to each creature.', 'R', 'legal'),
('3c4d5e60-33cc-4d18-9e18-000000000030', 'Demonic Tutor', '{1}{B}', 2, 'Sorcery', 'Search your library for a card and put it into your hand.', 'B', 'legal'),
('3c4d5e60-33cc-4d19-9e19-000000000031', 'Zulaport Cutthroat', '{1}{B}', 2, 'Creature - Human Rogue Ally', 'Whenever this or another creature you control dies, each opponent loses 1 life.', 'B', 'legal'),
('3c4d5e60-33cc-4d20-9e20-000000000032', 'Gray Merchant of Asphodel', '{3}{B}{B}', 5, 'Creature - Zombie', 'When it enters, each opponent loses X life where X is your devotion to black.', 'B', 'legal'),
('3c4d5e60-33cc-4d21-9e21-000000000033', 'Eternal Witness', '{1}{G}{G}', 3, 'Creature - Human Shaman', 'When it enters, return target card from your graveyard to your hand.', 'G', 'legal'),
('3c4d5e60-33cc-4d22-9e22-000000000034', 'Craterhoof Behemoth', '{5}{G}{G}{G}', 8, 'Creature - Beast', 'Haste. When it enters, creatures you control get +X/+X and trample.', 'G', 'legal'),
('3c4d5e60-33cc-4d23-9e23-000000000035', 'Brainstorm', '{U}', 1, 'Instant', 'Draw three cards, then put two cards from your hand on top of your library.', 'U', 'legal'),
('3c4d5e60-33cc-4d24-9e24-000000000036', 'Beast Within', '{2}{G}', 3, 'Instant', 'Destroy target permanent. Its controller creates a 3/3 Beast token.', 'G', 'legal'),
('4d5e6f70-44dd-4e01-9f01-000000000037', 'Goblin Chieftain', '{1}{R}{R}', 3, 'Creature - Goblin', 'Haste. Other Goblins you control get +1/+1 and have haste.', 'R', 'legal'),
('4d5e6f70-44dd-4e02-9f02-000000000038', 'Skirk Prospector', '{R}', 1, 'Creature - Goblin', 'Sacrifice a Goblin: Add {R}.', 'R', 'legal'),
('4d5e6f70-44dd-4e03-9f03-000000000039', 'Impact Tremors', '{1}{R}', 2, 'Enchantment', 'Whenever a creature you control enters, deal 1 damage to each opponent.', 'R', 'legal'),
('4d5e6f70-44dd-4e04-9f04-000000000040', 'Purphoros, God of the Forge', '{3}{R}', 4, 'Legendary Enchantment Creature - God', 'Whenever a creature you control enters, deal 2 damage to each opponent.', 'R', 'legal'),
('4d5e6f70-44dd-4e05-9f05-000000000041', 'Goblin Matron', '{2}{R}', 3, 'Creature - Goblin', 'When it enters, search your library for a Goblin card and reveal it into your hand.', 'R', 'legal'),
('4d5e6f70-44dd-4e06-9f06-000000000042', 'Goblin Recruiter', '{1}{R}', 2, 'Creature - Goblin', 'When it enters, search your library for any number of Goblin cards.', 'R', 'legal'),
('4d5e6f70-44dd-4e07-9f07-000000000043', 'Coat of Arms', '{5}', 5, 'Artifact', 'Each creature gets +1/+1 for each other creature that shares a creature type with it.', '', 'legal'),
('5e6f7a80-55ee-4f01-9a01-000000000044', 'Mana Crypt', '{0}', 0, 'Artifact', 'At upkeep, flip a coin; lose 3 life on a loss. {T}: Add {C}{C}.', '', 'banned'),
('5e6f7a80-55ee-4f02-9a02-000000000045', 'Jeweled Lotus', '{0}', 0, 'Artifact', '{T}, Sacrifice: Add three mana of any one color. Spend only to cast your commander.', '', 'banned'),
('5e6f7a80-55ee-4f03-9a03-000000000046', 'Dockside Extortionist', '{1}{R}', 2, 'Creature - Goblin Pirate', 'When it enters, create a Treasure for each artifact and enchantment your opponents control.', 'R', 'banned'),
('5e6f7a80-55ee-4f04-9a04-000000000047', 'Nadu, Winged Wisdom', '{G}{U}', 2, 'Legendary Creature - Bird Wizard', 'Creatures you control gain a triggered draw ability when targeted.', 'GU', 'banned'),
('5e6f7a80-55ee-4f05-9a05-000000000048', 'Flash', '{1}{U}', 2, 'Instant', 'You may put a creature card from your hand onto the battlefield.', 'U', 'banned'),
('5e6f7a80-55ee-4f06-9a06-000000000049', 'Paradox Engine', '{5}', 5, 'Legendary Artifact', 'Whenever you cast a spell, untap all nonland permanents you control.', '', 'banned'),
('5e6f7a80-55ee-4f07-9a07-000000000050', 'Golos, Tireless Pilgrim', '{5}', 5, 'Legendary Artifact Creature - Scout', 'When it enters, search for a land. Activated ability plays cards for free.', 'WUBRG', 'banned'),
('5e6f7a80-55ee-4f08-9a08-000000000051', 'Hullbreacher', '{2}{U}', 3, 'Creature - Merfolk Pirate', 'Flash. Replaces opponents'' extra draws with Treasures for you.', 'U', 'banned'),
('5e6f7a80-55ee-4f09-9a09-000000000052', 'Black Lotus', '{0}', 0, 'Artifact', '{T}, Sacrifice: Add three mana of any one color.', '', 'banned'),
('6f7a8b90-66ff-4a01-9b01-000000000053', 'Davriel, Soul Broker', '{2}{B}', 4, 'Legendary Planeswalker - Davriel', 'Arena-only card: accept one of Davriel''s offers.', 'B', 'not_legal');

-- Sample deck so the UI has something to show
INSERT INTO decks (user_id, title, description)
VALUES (1, 'Krenko Goblin Swarm', 'Mono-red goblin tribal. Make tokens, turn sideways.');

INSERT INTO deck_cards (deck_id, card_id, quantity, is_commander) VALUES
(1, '2b3c4d50-22bb-4c01-9d01-000000000006', 1, TRUE),
(1, '3c4d5e60-33cc-4d01-9e01-000000000013', 1, FALSE),
(1, '3c4d5e60-33cc-4d05-9e05-000000000017', 1, FALSE),
(1, '4d5e6f70-44dd-4e01-9f01-000000000037', 1, FALSE),
(1, '4d5e6f70-44dd-4e02-9f02-000000000038', 1, FALSE),
(1, '4d5e6f70-44dd-4e03-9f03-000000000039', 1, FALSE),
(1, '4d5e6f70-44dd-4e04-9f04-000000000040', 1, FALSE),
(1, '4d5e6f70-44dd-4e05-9f05-000000000041', 1, FALSE),
(1, '1a2b3c40-11aa-4b04-9c04-000000000004', 10, FALSE);
