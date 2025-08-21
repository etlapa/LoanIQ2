# LoanIQCommon

This is a maven project with common functionality for Spring Boot projects. It contains the following:

  - Common properties in yaml format. It has the default profile if anyone is specified. Additionally contains the credentials for the server, the default file names for the output (log, xml source & report) and a default delimiter for the report.
  - LoanIQService. Allows to make xQueries to server
  - ScriptLoader. Allows the loading for xQuery files. They should be located at sources/xq folder.
  - Reporter formatter. Update the data format for the report
  - XML Wrapper. Hold the response to the server in XML object

# Properties
The following properties are the minimum ones required to get this project working. They are presented as properties for reduce view/reading, but they should be translated to yaml format.
> ####Default profile####
spring.profiles.active: dev `(Name of the preselected profile - Required)`
--
####Custom profile definition####
spring.profiles: dev `(Name of the profile - required)`
logging.file: c:/tmp/application.log `(log file output - optional)`
logging.level.com.company.loan.iq: DEBUG `(logging level. Recommended - optional)`
#Server config
loan.iq.hostname: udevliq01 `(server hostname - required)`
loan.iq.portnumber: 9000 `(server portnumber - required)`
#Default input/output settings
loan.iq.source.folder: C:\\tmp\\ `(output folder - required)`
loan.iq.source.input.file: application.xml `(output xml file. Hold data for first xQuery call - required)`
loan.iq.source.output.file: application.txt `(output report name - required)`
#Delimiter for the report
loan.iq.report.delimiter: | `(delimiter for the report. Can be empty - required)`
  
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
