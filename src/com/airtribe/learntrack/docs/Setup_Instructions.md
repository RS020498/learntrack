=>Environment Setup
	- JDK Version Used: Java 17 (LTS).
	- Build Tool: Manual compilation using javac.
	
=>Installation Steps
	* Download JDK from official website:
		https://www.oracle.com/java/technologies/downloads/
	* Install the JDK on your system.
	* Set environment variables:
		- JAVA_HOME → path to JDK
		- Add bin folder to PATH
		
=>Verify Installation
	* Open terminal / command prompt and run:
		java -version
		javac -version
		[If installed correctly, it will show the Java version.]

=>Hello World Execution
	* To verify the installation, I create a HelloWorld.java file and run the following commands:
	Compile:
		- javac HelloWorld.java — This creates a HelloWorld.class file containing bytecode.
	Run:
		- java HelloWorld — This launches the JVM and prints "Hello World" to the console.
	[NOTE: HelloWorldDemonstrationSS.png attached in docs]