# Use the mariadb image
FROM mariadb

# Copy all the files in the docker-entrypoint-initdb.d inside the container 
# which will run automatically when the sql server will start
# https://www.geeksforgeeks.org/devops/copying-files-to-and-from-docker-containers/#dockerfile-copy-command
COPY ./scripts/setup.sql /docker-entrypoint-initdb.d/
COPY ./testdata/testing.csv /var/lib/mysql-files/testing.csv