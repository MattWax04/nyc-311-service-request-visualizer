# NYC-311

## NYC 311 Service Requests Visualizer

Thousands of service requests flood the civic departments of New York City daily.

**But how many are getting fixed?**

Civic Operation Analysts delve into the search for answers to that question, as they look through trivial data, work with information that's hard to process, and spend countless hours attempting to analyze a fraction of the work to be completed.

**Our project removes that busywork entirely.**

By creating a visual heatmap of the 5 Boroughs, capable of sorting features and reducing the time it takes for requests to be processed, we can get analysts back to the most important question:

**How can we help New Yorkers?** 


## Developing with Docker

The project is set up as 3 separate docker containers (front end, back end, database).  You will need to [have docker installed](https://www.docker.com/products/docker-desktop/) and set up your development environment so that you can attach to a docker container and develop without having to constantly restart the container.

The Docker project provides a [list of IDEs that have docker extensions](https://www.docker.com/products/ide/)

## How to Run

From the root directory, run `docker compose up --build` with the docker app running in the background.

## Build Tools

Gradle is the build tool used for the spring boot portions of this project.  You can use gradle on the command line to perform build and testing tasks.  You can also use it from within your IDE.    Windows users, you will need to make sure that line endings are set to be LF rather than the windows standard of CRLF.   You can set this in most editors.

## Branching and Merging

Pushes to the main branch are disabled.  Developers should make a branch for the issue they are working on and merge the branch when the issue is complete.  Merged branches may be deleted.  A code review is required in order to merge a branch.

##  Deploy

Deployment will be done on the mint server. You may not use the server for development. It is for deployment only. 

NOTE: Steps 4-6 only need to be performed the first time. Ignore them for each subsequent deployment


1. Make sure the project compiles, builds and runs with docker compose
2. Checkout the deployment branch in the git repo and merge the working, deployable version of your code to that branch.
    - ensure you have pulled the latest version of `main` first.
    - use `git pull origin main` while in the deployment branch to pull the latest changes from main.
    - push the changes to the remote branch.
3. Log in to the mint server
    - ```mint.socs.uoguelph.ca```
    - ssh to server
    - make sure you have the vpn running or are on campus
    - username is `socs`
    - the password is in the grades section on moodle
4. On your server, create an ssh key pair
    - `ssh-keygen -t ed25519`
    - hit enter to skip creating a passphrase
    - hit enter to accept default save location and filenames
    - copy the generated key
        - `cat ~/.ssh/id_ed25519.pub`
        - copy the output to your clipboard
5. Create aa deploy token in gitlab
    - navigate to the project (not the group)
    - go to settings|repository
    - scroll down to the `deploy keys` section
    - add a new key
        - the name doesn't matter
        - paste in the copied key
        - do not grant write permission
        - click add key    
6. Clone the project repo onto the assigned server
    - use ssh to clone, not https
    - the deploy key will take care of authentication. Do not use your own username/password
7. Enter the project directory and check out the deployment branch
    - do `git pull`
    - `sudo docker compose -f compose.deploy.yaml up --build` , then Ctrl-C.
    - `sudo docker compose -f compose.deploy.yaml up -d`
    - NOTE: The `-d` flag runs Docker Compose in detached (daemon) mode, so you will not see build/startup logs in your terminal. The first build can take several minutes (pulling images, installing dependencies), so for your first few runs omit `-d` to watch progress and spot errors early.
        - First time on the server (recommended): `sudo docker compose -f compose.deploy.yaml up`. Press Ctrl-C to initiate a graceful shutdown when you’re done (Compose sends signals to stop containers cleanly). 
        - Run in the background later: `sudo docker compose -f compose.deploy.yaml up -d`  To stop containers started with `-d`, use: `sudo docker compose -f compose.deploy.yaml down`.
8. Connect to the mint website
    - ```https://cis3760.socs.uoguelph.ca/mint``` Note that this URL is different from the host name that you SSH into.
    - check the operations of the program to make sure it is all working