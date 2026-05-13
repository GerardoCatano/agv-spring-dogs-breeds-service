-- Initial dog breed seed data
INSERT INTO dog_breeds (name, origin, description, size_category, life_expectancy_min, life_expectancy_max, average_weight_kg, temperament, hypoallergenic, created_at, updated_at)
VALUES
('Labrador Retriever', 'Canada', 'Friendly and outgoing, Labs are energetic, playful, and great with families.', 'LARGE', 10, 12, 29.5, 'Friendly, Active, Outgoing', false, NOW(), NOW()),
('German Shepherd', 'Germany', 'Highly intelligent and versatile, German Shepherds excel as working dogs and loyal family pets.', 'LARGE', 9, 13, 32.0, 'Confident, Courageous, Smart', false, NOW(), NOW()),
('Golden Retriever', 'United Kingdom', 'Gentle, loyal, and eager to please, Golden Retrievers are one of the most popular family dogs.', 'LARGE', 10, 12, 30.0, 'Friendly, Reliable, Trustworthy', false, NOW(), NOW()),
('French Bulldog', 'France', 'Adaptable, playful, and smart, French Bulldogs thrive in cities and apartments.', 'SMALL', 10, 12, 10.5, 'Playful, Adaptable, Smart', false, NOW(), NOW()),
('Poodle', 'Germany', 'Exceptionally intelligent and trainable, Poodles come in three sizes and are hypoallergenic.', 'MEDIUM', 10, 18, 25.0, 'Intelligent, Active, Alert', true, NOW(), NOW()),
('Bulldog', 'United Kingdom', 'Docile and willful, Bulldogs are courageous dogs with a very affectionate nature.', 'MEDIUM', 8, 10, 22.5, 'Docile, Willful, Friendly', false, NOW(), NOW()),
('Beagle', 'United Kingdom', 'Merry and curious, Beagles are excellent family companions and skilled scent hounds.', 'SMALL', 10, 15, 10.0, 'Merry, Friendly, Curious', false, NOW(), NOW()),
('Shih Tzu', 'China', 'Lively and alert, Shih Tzus were bred as companion dogs for Chinese royalty.', 'SMALL', 10, 16, 6.0, 'Affectionate, Playful, Outgoing', true, NOW(), NOW()),
('Siberian Husky', 'Russia', 'Athletic and energetic, Huskies are known for their endurance and striking appearance.', 'MEDIUM', 12, 14, 24.5, 'Loyal, Mischievous, Outgoing', false, NOW(), NOW()),
('Chihuahua', 'Mexico', 'The smallest dog breed, Chihuahuas are saucy and confident despite their tiny size.', 'SMALL', 12, 20, 2.5, 'Charming, Graceful, Sassy', false, NOW(), NOW());
