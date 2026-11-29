# Project 4: Java GUI

## Run the trip map

Extract the project and double-click `run-project4.cmd` on Windows. The launcher uses a Java JDK 17 or newer. It compiles the source and opens the Swing window. In Eclipse, import the folder as an existing project and run `src/Driver.java` as a Java Application with the project folder as the working directory.

The window has a fixed size and shows the entire route area. Select 15, 30, 60, or 90 seconds, choose whether to include stops, and click **Play / Restart**. The checkbox starts unchecked. **Play / Restart** reads the current settings and clears any previous trail, including when a run is still playing. Edit `student-name.txt` to change the name in the title.

`Driver.java` loads the GPS data with `TripPoint` and uses its first stop-detection method. A Swing timer uses elapsed time to select the current GPS point. `RouteMap.java` converts latitude and longitude to pixels, draws lines between the points reached so far, and draws the raccoon at the current point. The bundled map covers the supplied trip and works offline.

Map services and data available from U.S. Geological Survey, National Geospatial Program. The `assets/route-basemap.png` image is a [USGSTopo export](https://basemap.nationalmap.gov/arcgis/rest/services/USGSTopo/MapServer) in EPSG:4326 with bounds `-119,28.5,-95,40.5`.

## Starter assignment

In Project 4, you will be implementing a map GUI for the triplog dataset which we have been working with over the course of the semester. Last project, you implemented a couple methods of stop detection in order to remove excess points. Now it is time to plot those points on a map and do a simple animation of the path. You will be given a completed TripPoint class (you should not have to edit this class at all). Your task will be to create any classes or methods required in order to implement the GUI map and components as well as the simple animation. To help you, an outline of the steps required is provided in the Driver.java class. You are not required to follow the outline. 

## Mapping Libraries

You are allowed to use any external libraries for your map. However, the jar file for JMapViewer is included in your repo under the lib directory. If you choose to use it, you can learn about JMapViewer from the github page [here](https://github.com/openstreetmap/svn-archive/tree/main/applications/viewer/jmapviewer). There is Demo included there under src/.../jmapviewer which gives an overview of all the basic mechanics of JMapViewer you will need for this project. 

## Required GUI Components and Functionality

Your program should include three main components in addition to your map. 

1) A JComboBox to select the animation time in seconds. The options should be 15, 30, 60, and 90 seconds.
2) A JCheckBox to select whether or not stops should be included. It should default to unchecked, which means do not include stops. 
3) A JButton to play / reset the animation. When the play button is pressed, the animation should begin with the animation speed that is currently selected in the ComboBox, and with or without stops based on whether the CheckBox is checked. It should also remove the leftover track if the animation was played previously, so that the next animation has a blank map to work on. 

An example of what this could look like:

<img src=./ComponentEx.png width=50% height=50%>

Also, include your name in the title of the window:

<img src=./NameEx.PNG width=50% height=50%>

## The Animation

The animation should be a simple animation where the current position is tracked by an image, and a line should be left behind showing the path that was taken to the current position. The image that you should use for the current position is a [raccoon head](./raccoon.png) that is provided for you in the repo. If you use JMapViewer, there is no built-in map marker for images, so you can use the included [IconMarker.java](./src/IconMarker.java).

As discussed already, the animation should be able to accomodate being 15, 30, 60, or 90 seconds in length depending on the selection of the JComboBox. It should also be able to accomodate animating the path either with or without stops included. For stop detection feel free to use either h1 or h2 stop detection. 

Also, the map should center on the area where the animation takes place. That way you can see the whole animation play out without having to move the map at all. You can either hardcode this, or do it dynamically depending on the track that is loaded. 

![Example animation](./Animation.gif)

## Grading

Plagiarism will not be tolerated under any circumstances. Participating students will be penalized depending on the degree of plagiarism. It includes "No-code" sharing among the students. It can lead to academic misconduct reporting to the authority if identical code is found among students. 

You will be graded on your implementation of the required GUI elements and the required funcitonality. 

50 points will come from the GUI components

* 20 points for displaying the map and centering correctly
  * the map is visible and is centered over the area where the animation takes place
* 10 points for a working JComboBox 
  * all options present
* 10 points for a working JCheckBox 
  * checkbox to "include stops" and defaults to unchecked
* 10 points for a working JButton 
  * play button which begins the animation and clears the previous animation

50 points will come from the animation

* 10 points for the current position being modeled by the raccoon
  * the raccoon head should travel along the path as the position is updated
* 10 points for the line drawn behind the raccoon head
  * the line trails the raccoon head 
* 30 points for the full path being animated in the correct amount of time
  * the correct path is animated for each selection of animation time whether or not stops are included

Submit your project before the due date/time. **No late submissions allowed.**

