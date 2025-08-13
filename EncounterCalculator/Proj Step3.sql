Create database EncounterCalculator;
use EncounterCalculator; 
show databases;
create table Charac(CharacterName varchar(30), CharLevel int, 
CharClass varchar(12), Health int, Armor int, profBonus int,
 PartyID int, primary key(CharacterName));
 create table Attribute(AttrID int, AttrName varchar(3),
primary key(AttrName));

create table Abillity(AbillityName varchar(20), AbilType varchar(15), 
bonus int, AttrName varchar(3), CharacterName varchar(30),
 primary key(AbillityName),
 foreign key(CharacterName)References Charac(CharacterName),
 foreign key(AttrName) References Attribute(AttrName));
create table HasAttribute(AttrID int, AttrName varchar(3), CharacterName varchar(30),
Profic boolean, AttrVal int, foreign key(CharacterName) references Charac(CharacterName),
foreign key(AttrName) references Attribute(AttrName));
create table Saves(SavesID int, SaveName varchar(6),
primary key(SavesID));
create table HasSaves(SavesID int, SaveName varchar(6), CharacterName varchar(30),
Profic Boolean, foreign key(CharacterName) references Charac(CharacterName),
foreign key(SavesID) references Saves(SavesID));
create table Party (PartyID int, PartyName varchar(20), primary key(PartyID));
create table Encounter(EncounterName varchar(20), Duration int, Difficulty int,
PartyID int, EncounterType varchar(15), primary key(EncounterName), foreign key(PartyID) 
References Party (PartyID));


insert into Charac (CharacterName, CharLevel, CharClass, Health, Armor, profBonus, PartyID) 
values('Malcom moon', 11, 'Wizard', 77, 18, 4, 1),
('Ureek Undertail', 11, 'Druid', 92, 17, 4, 1),
('Rhodium Strontium', 11, 'Barbarian', 104, 17, 4, 1),
('Lure of Endless Oceans', 11, 'Monk', 84, 17, 4, 1),
('Nephvir Amrius',9 , 'Sorcerer', 82, 16, 3, 2),
('Rocian nalo', 9, 'Rogue', 72, 16, 3, 2),
('Shard Elric', 9, 'Artificer', 59, 24, 3,2);


insert into Attribute (AttrID , AttrName) 
values ( 1, 'Str'), ( 2, 'Dex'), ( 3, 'Con'),
( 4, 'Wis'), ( 5, 'Int'), ( 6, 'Cha');

insert into Abillity (AbillityName, AbilType, bonus, AttrName, CharacterName)
values('Chromatic Orb','Spell Atk', 1, 'Int', 'Malcom moon'),
('Flame bolt', 'Spell Atk', 2, 'Wis','Ureek Undertail'),
('Anvalic Hammer','Melee Atk', 0, 'Str', 'Rhodium Strontium'),
('Martial Arts','Melee Atk' , 1, 'Dex','Lure of Endless Oceans'),
('ShadowBlade', 'Spell Atk', 1, 'Cha', 'Nephvir Amrius'),
('Swamps Gem', 'Ranged Atk', 2, 'Dex', 'Rocian nalo'),
('Armor Attack', 'Spell Atk', 2, 'Int', 'Shard Elric');


insert into HasAttribute (AttrID, AttrName, CharacterName, Profic, AttrVal) 
values (1, 'Str',  'Malcom moon', FALSE, 14),
(2, 'Dex',  'Malcom moon', FALSE, 14),
(3, 'Con',  'Malcom moon', FALSE, 16),
(4, 'Wis',  'Malcom moon', FALSE, 14),
(5, 'Int',  'Malcom moon', FALSE, 18),
(6, 'Cha',  'Malcom moon', FALSE, 16);

insert into Saves (SavesID, SaveName ) 
values ( 11, 'Streng'), ( 12, 'Dexter'), ( 13, 'Consti'),
( 14, 'Wisdom'), ( 15, 'Intell'), ( 16, 'Charis');

insert into HasSaves (SavesID, SaveName, CharacterName, Profic) 
values (11, 'Streng',  'Malcom moon', FALSE),
(12, 'Dexter',  'Malcom moon', FALSE),
(13, 'Consti',  'Malcom moon', FALSE),
(14, 'Wisdom',  'Malcom moon', TRUE),
(15, 'Intell',  'Malcom moon', TRUE),
(16, 'Charis',  'Malcom moon', FALSE);

insert into Party (PartyID, Partyname)
values(1, 'Primortals'), (2, 'Dragons Call');

insert into Encounter(EncounterName, Duration, Difficulty, PartyID , EncounterType)
values ('Storm Dragon', 6, 2, 2,'Boss'),
('Sons of Thunder', 8, 2, 2,'Multi Boss'),
('Drill Room', 4, 1, 1,'Complex Trap'),
('Into the Trench', 3, 0, 1, 'Combat'),
('Priest and Idol', 5, 2, 1, 'Boss');

drop database EncounterCalculator;