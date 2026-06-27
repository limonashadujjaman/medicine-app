Lappeenrannan teknillinen yliopisto
School of Business and Management

Software Development Skills

Student name: Ashadujjaman Limon
Student number: 002893121

# LEARNING DIARY, ANDROID MOBILE DEVELOPMENT MODULE

# 25.6.2026

I started the project by thinking about what kind of Android app I should make. I did not want to make something too complicated, because the course only focused on the basic parts of Android development. At the same time, I wanted the app idea to feel useful and interesting so that I would stay motivated while working on it.

At first, I considered several simple ideas, such as a book tracker, shopping list, movie list, habit tracker, and study planner. However, some of these ideas felt either too similar to common examples or too close to normal task-management apps. I wanted the project to have a different theme while still using the same Android concepts taught in the course.

After comparing the ideas, I chose to make a **Medicine Reminder** app. I liked this idea because it is simple, practical, and easy to explain. Many people need to remember when to take medicine, so even a basic version of this app can feel useful. I also thought the medicine theme would allow me to design a cleaner and more modern-looking interface using colors, icons, and list items.

The goal of the app was not to make a real alarm or notification system. Instead, I planned it as a simple medicine list app where the user can add medicines, write the time, mark whether the medicine has been taken, and open a details screen. This matched the course level because it could be made using Activities, Intents, EditText, Button, CheckBox, ListView, custom layouts, and ImageView.

After deciding the idea, I started planning the screens of the app. I planned a home screen for showing medicines, an add screen for entering medicine information, and a details screen for viewing selected medicine information. This gave me a clear direction before starting the coding part.


# 25.6.2026

After going through the first tutorial part, I started working on the first version of the Medicine Reminder app.

In this part, I focused on simple user interface components. I worked with:

* TextView
* Button
* EditText
* CheckBox

I designed the first screen of the app using XML. The home screen showed the name of the app and a button for adding a new medicine. I also created a simple input screen where the user could write the medicine name and the time when the medicine should be taken.

From this step, I understood more clearly how XML and Java work together in Android development. XML is used to design the screen, while Java is used to control what happens when the user clicks a button or enters information.

I used `findViewById` to connect the XML components with Java code. This was one of the most important things I learned because without connecting the UI components to Java, the app cannot react to user actions.

At this stage, the app was still very basic, but it already had the foundation of a real Android application.


# 26.6.2026

On the second day, I focused on the second tutorial topic, which was about Android core elements such as Activities and Intents.

I learned that an Activity represents one screen in an Android app. I also learned that Intents are used to move from one screen to another and to pass data between screens.

I applied this knowledge by creating a separate **Add Medicine** screen. The user can open this screen from the main screen, enter medicine information, and then return the data back to the home screen.

The Add Medicine screen included:

* Medicine name input
* Medicine time input
* A CheckBox for “taken today”
* A save button

I also added validation so the user cannot save a medicine without entering a medicine name. If the medicine time is left empty, the app automatically uses a default time value. This made the app more stable and user-friendly.

One challenge I faced was keeping the activity names and XML layout names consistent. When I renamed some files, I had to update the Java files and AndroidManifest file correctly. This helped me understand how Android project files are connected to each other.

By the end of this part, the app had more than one screen and could move between Activities using Intents.


# 26.6.2026

Later on the same day, I worked on the third tutorial topic, which was about Lists, Layouts, and Images.

I used `ListView` to display multiple medicines on the home screen. Before using ListView, the app could only work with one item at a time, but ListView made it possible to show several medicines in a proper list.

I also created a custom row layout called `medicine_row.xml`. Each medicine item in the list shows:

* Medicine icon
* Medicine name
* Time
* Taken or pending status

This made the app look more complete and easier to understand. Instead of showing only plain text, the custom row layout gave each medicine its own card-like design.

I also added a Details screen. When the user clicks on a medicine from the list, the app opens another Activity and shows more information about that medicine. This allowed me to practice Intents again because the medicine name, time, and status were passed from the main screen to the details screen.

This part was important because the course project required a component that displays information. In my app, the ListView performs that role.


# 27.6.2026

On the final day, I improved the design and completed the app.

I wanted the Medicine Reminder app to look different from a basic classroom example, so I redesigned the home screen with a modern health-style interface. I used a light background, green color theme, rounded card-style layouts, and a cleaner medicine list. I also added a greeting text such as “Good Morning”, “Good Afternoon”, or “Good Evening” based on the current time.

I added sample medicines so the app does not look empty when it first opens. This also makes the app easier to demonstrate in the final video.

At this point, the app included the main course requirements:

* Functionality with components
* Multiple views
* Intents
* ListView
* Custom layout
* ImageView / icon usage
* Input validation
* A simple useful app idea

The final project became a simple **Medicine Reminder** app. It is not a real alarm or notification app, but it helps users keep a list of medicines and remember whether they have taken them for the day.

---

# 27.6.2026

After finishing the app, I worked on GitHub and the final project files.

During development, I was so focused on building and improving the app that I kept making commits in the terminal but forgot to push them to GitHub one by one. Later, I realized that although the commits were saved locally, they had not been uploaded to the online repository yet.

To fix this, I checked the Git status, confirmed the remote repository, and pushed the commits to GitHub. I also had to use a GitHub personal access token because GitHub does not allow normal password authentication from the terminal anymore.

This part taught me that Git commits and GitHub pushes are not the same thing. A commit saves the progress locally, while a push uploads it to GitHub.

Finally, I checked the repository and confirmed that the project files were uploaded successfully. I also updated the README and learning diary so the project could be understood properly.

Overall, this module helped me understand the basic process of Android app development. I learned how to create screens, design layouts, use Java for app logic, connect components, pass data between Activities, display information using ListView, and manage project progress with GitHub.

The Medicine Reminder app was simple, but it helped me apply the main Android concepts from the course in a practical way.
