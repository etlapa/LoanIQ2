This project can be compiled & executed as shown below. The properties are written in yaml format. For more details about property & use, review the readme.md file from project LoanIQCommon

# Compilation
Locate at the same level than .pom file and type:
```sh
$ mvn clean install
```

# Execution
As simple as: 
```sh
$ java -jar your_project.jar
```

By default the **spring.profiles.active** *profile* is loaded when running like show above. It allows also to use a custom properties as external yaml. To do so, you need to execute like:
```sh
$ java -Dspring.profiles.active=prod -Dspring.config.location=/your_path/your_file.yml -jar your_project.jar
```

If you have a preselected profile in your yaml configuration file, you can run as:
```sh
$ java -Dspring.config.location=/your_path/your_file.yml -jar your_project.jar
```

Where:
- D**spring.profiles.active** is equal to the required profile
- D**spring.config.location** is the location from the yaml file. It should provide at least the properties provided in the section Properties
