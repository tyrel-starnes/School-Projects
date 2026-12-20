# School-Projects
Coursework projects for peer/Instructor review.

version 1.0 12/20/2026

# CS-230 Portfolio: Draw It or Lose It

Software design document for The Gaming Room, created in CS-230 Operating Platforms.

## The client and their software
(Who was The Gaming Room, and what did they want built?)

-The Gaming Room was a game company and my client
-The wanted their game, Draw It or Lose it, to be built with the following specifications:
  *A web-based version of the game that runs on multiple platforms(Linux, Windows, Mac, Mobile.)
  *A game can have one or more teams.
  *Game and team names must be unique.
  *Only one instance of the game service can exist at one time(Singleton Pattern.)


## What I did particularly well
(Which part of the design document was strongest?)

-I believe the Evaluation portion of the design document was my strongest. From my perspective, that's where I showed the most growth since starting this class. I was panicking about this section the day I began it, because I felt like I knew absolutely nothing about the topic. However, a few days, about a dozen pots of coffee, and a fistful of pulled hair later, I had a fairly polished, if rushed, final draft. I was intentional about being specific in this section, because that's what I'd do if I were getting paid to draft this document. Also, the more specific I was in the beginning, the less I needed to be for later sections, both to save time and redundancy for the client. This section also laid the foundation for the recommendations, so I felt the more I understood in Evaluations, the better my recommendations would be. 

## How the design document helped when coding
First, drafting this design document prompted me at points I felt lost to search for answers, and pointed me in the right direction to achieve understanding. That gave me the know how into how the code was structured as well as how everything needed to work and connect( the classes and roles, dependencies, server-side vs. client side, and so on.)

## What I would revise
I'd improve on all of it if I had the time. However, looking back I'd take a closer look at the sections preceding the Evaluation section. I understand operating platforms way better now, so making revisions with that in mind would be nice. Also, I work a 50 hour a week job, have a partner I'm building a life with, school, needed to move during this term, among other responsibilities. Working on a deadline as tight as coursework at SNHU doesn't grant me nearly enough time to understand everything I want to. It's a rush. I put in hard work to understand what I could and to draft something palatable, but time was short. And I genuinely appreciate Dr. Eaton's willingness to work with students and accept late coursework.  

## Interpreting the user's needs
(How did you interpret the client's needs, and why does that matter in design?)

Answering the second part of the question first: it matters in design because developers design products around a clients needs, and I'm learning there's numerous ways to accomplish that objective. So, finding the best solutions requires a comprehensive understanding of client needs in order to to make informed decisions on what optimal design and trade-offs look like. 
The Gaming Room's needs were addressed in the following ways:
-Unique names were addressed by running an iterator on existing names before creating anything new.
- The need to only have one instance of the game service was addressed by adopting the Singleton Pattern.
- The need to accommodate multiple platform compatibility was addressed via a web-based client-server design, where a web-based version of the game was accessible to any device that had a browser. 


## My design approach
(How did you approach the design, and what would you do next time?)

I began with the requirements, or the design parameters and constraints, used a UML diagram to get a visual depiction of what was needed and how to connect it all, then chose the design pattern that would fulfill the client's needs, which was The Singleton Pattern. Next time I'd try to begin earlier and work more consistently. I'd focus less on understanding every detail during reading, and focus more on a prototype I could refine. 
