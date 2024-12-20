-- Insert users

INSERT INTO users (username, email, role, password) VALUES
    ('username1', 'username1@gmail.com', 'ROLE_ADMIN', 'password1'),
    ('username2', 'username2@gmail.com', 'ROLE_USER', 'password2'),
    ('username3', 'username3@gmail.com', 'ROLE_USER', 'password3');


-- Insert recipes
INSERT INTO recipes (name, diet, daytime, duration, description) VALUES
                                                                     ('Vegan Burrito', 'Vegan', 'Lunch', 20, 'A delicious vegan burrito filled with black beans, rice, avocado, and salsa. [Recipe](https://www.example.com/vegan-burrito)'),
                                                                     ('Vegetarian Lasagna', 'Vegetarian', 'Dinner', 60, 'Classic lasagna made with layers of vegetables and a rich tomato sauce. [Recipe](https://www.example.com/vegetarian-lasagna)'),
                                                                     ('Vegan Buddha Bowl', 'Vegan', 'Lunch', 30, 'A nourishing bowl with quinoa, chickpeas, and a variety of fresh veggies. [Recipe](https://www.example.com/vegan-buddha-bowl)'),
                                                                     ('Vegetarian Pizza', 'Vegetarian', 'Dinner', 45, 'Pizza topped with fresh vegetables and mozzarella cheese. [Recipe](https://www.example.com/vegetarian-pizza)'),
                                                                     ('Vegan Pancakes', 'Vegan', 'Breakfast', 15, 'Fluffy pancakes made with plant-based ingredients. [Recipe](https://www.example.com/vegan-pancakes)');
