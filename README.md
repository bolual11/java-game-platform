# SENG-Project


## Description
This program is meant replicate steam in the simplests capacity in terms
of functionality. It is a simple program that allows the user to create
an account, log in, and play different games, namely chess, 
tic-tac-toe, as well as Go Game. The user has the capacity to perform a 
variety of different functions, such as viewing a leaderboard, which was made 
with a pre-exisiting list of users, due to the lack of online functionality. 
The user can also search for other users, manage their account, start a game, as well as logout.


## Running the Program/Usage
The program will be run in Main, where the program will be initialized.
At this time also, a mock user will be added to the database to allow for testability
of functions requiring online usage, such as searching for profile. Once the program runs,  
the user will be asked to log in. Initially, nothing will work as the only user in the data base is the mock user, so you will have to create an
account. Once an account is created, you may enter the credentials and login, here you should be presented with the main menu of the program.
You can first check "view profile", which will show relevant information about the user. Information should correspond with information
when creating account. You can also go to manage account and change a variety of information. For example if you change the 
password and logout, your old password should not work anymore. Similarily, if you change email or username, that information will change
in view profile as well. You can also check the leaderboard, which will already have players in it simply to demonstrate functionality.
When clicking join game, you will be prompted to click one of three games. Simply pressing the button will start the game. Finally, logging out will
return the user to the login page, however their credentials will remain in the database until the window is closed. Everytime the program is run, a new database is created,
meaning that ending the program and starting a new one will not accept old credentials.
## Support
Tell people where they can go to for help. It can be any combination of an issue tracker, a chat room, an email address, etc.

## Roadmap
If you have ideas for releases in the future, it is a good idea to list them in the README.

## Contributing
State if you are open to contributions and what your requirements are for accepting them.

For people who want to make changes to your project, it's helpful to have some documentation on how to get started. Perhaps there is a script that they should run or some environment variables that they need to set. Make these steps explicit. These instructions could also be useful to your future self.

You can also document commands to lint the code or run tests. These steps help to ensure high code quality and reduce the likelihood that the changes inadvertently break something. Having instructions for running tests is especially helpful if it requires external setup, such as starting a Selenium server for testing in a browser.

## Authors and acknowledgment
Show your appreciation to those who have contributed to the project.

## License
For open source projects, say how it is licensed.

## Project status
If you have run out of energy or time for your project, put a note at the top of the README saying that development has slowed down or stopped completely. Someone may choose to fork your project or volunteer to step in as a maintainer or owner, allowing your project to keep going. You can also make an explicit request for maintainers.
