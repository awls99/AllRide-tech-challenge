# Arthur's Allride tech challenge

## Dependencies

 - `java.21.0.2` (I used sdk man to install, version was picked for no reason in particular)
 - `npm 10.9.2`
 - `node v22.14.0`
 - `rabbitmq:4.2.1` (or `rabbitmq:4.2.1-management` if you want to see the queues)

## Backend

### Running

Start by starting RabbitMQ, during devel time I used docker: 
```
docker run -d \
  --name rabbitmq \
  -p 15671:15671 \
  -p 15672:15672 \
  -p 15691:15691 \
  -p 15692:15692 \
  -p 25672:25672 \
  -p 4369:4369 \
  -p 5671:5671 \
  -p 5672:5672 \
  rabbitmq:4.2.1-management
  ```

Then start the backend server with: `./gradlew run` (inside the `./backend` folder) - this will start on `http://localhost:8080`.
This starts both the server and the worker, it's not a good representation of real world use as these would normally be
different services, likely different repos, but a lot of the choices made for this project were made for the sake of 
simplicity.

Tests can be run with `./gradlew test`

### Stack and Notes
This was built with Ktor, chosen for simplicity, I started with the template InteliJ provides for a new project, after
getting it to do most of what I wanted I added Koin for Dependency Injection and unit tests.
RabbitMQ was chosen because of the simplicity to use for a pub/sub model, it's meant to vaguely represent a situation where
the parsing of the files is so intensive we need a queue, a bit an overkill for the exercise demonstrated by the fact that
this is the simplest possible usage of RabbitMQ. I could have gone with Kafka, and honestly I don't think there would have
been any benefit *to this particular* use case to do, so I went with something I had more familiarity with, not having to
read the docs of a tool is a great reason to use them sometimes. Kotlin coroutines or something in those lines was an 
alternative, but since the exercise mentioned the usage of GPC I thought using an actual queue system would be preferred.

I ran out of time before adding tests to the Worker, I realised the mistake of stubbing my own published class, but not 
adding the RabbitMQ connection to the DI - with that I could have properly tested the Worker (and publishing) class.
Another thing I ran out of time for was creating a docker compose file to setup everything.

Finally, I must admit I had trouble with DDD in such small scope.


## Frontend 

### Running

`npm run start` this opens `http://localhost:3000`

### Stack and notes
This is a very simple front end, started with `npx create-react-app my-app --template typescript` and because anytime I
do a frontend from scratch it looks horrible, so I asked Claude to make this, gave it instructions so it would build a 
maintainable frontend app, using an AI agent to bootstrap react pages has been great for the UI/UX challenged people 
like me - I still had to fix a few of Claude's mistakes.
