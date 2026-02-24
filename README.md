Project Documentation: Thumbnail Generation Service
Overview

This project implements a REST API service that allows users to upload images, generate thumbnails, and retrieve them. The service supports both preset sizes (small, medium, large) and custom dimensions for resizing. It also ensures that the aspect ratio of the original image is preserved during the resizing process. The generated thumbnails can be retrieved by the user using specific endpoints.

Technologies Used

Spring Boot: The backend framework for building the REST API.

Java: The programming language used for the service.

Maven: Dependency management tool.

Thymeleaf (optional): For templating, if needed.

Apache Commons IO: For file handling.

ImageIO (Java): To handle image manipulation (resizing and format conversion).

Postman: Used for testing and verifying the API.

API Endpoints
1. POST /api/thumbnails/upload

Description: Accepts one or more images for uploading. Generates thumbnails based on the provided width and height (or preset size).

Request Parameters:

images: The list of images to be uploaded (required).

width: Desired width of the generated thumbnail (optional, default is 100).

height: Desired height of the generated thumbnail (optional, default is 100).

preset: Optional preset size for the thumbnail (can be small, medium, or large).

Response:

200 OK: A list of generated thumbnail filenames and their respective metadata.

500 Internal Server Error: In case of any errors during processing.

2. GET /api/thumbnails/retrieve/{filename}

Description: Allows the user to retrieve a previously generated thumbnail by its filename.

Request Parameter:

filename: The filename of the thumbnail to retrieve.

Response:

200 OK: Returns the thumbnail image in binary format (JPEG/PNG).

404 Not Found: If the specified thumbnail is not found.

Features

Image Upload: The service allows uploading multiple images at once.

Aspect Ratio Preservation: While resizing, the service preserves the aspect ratio of the original image to avoid distortion.

Preset Sizes: The API provides preset sizes (small, medium, large) for thumbnails, or the user can specify custom dimensions.

Metadata Return: After image processing, the API returns metadata (e.g., filename and dimensions) of the generated thumbnails.

Thumbnail Retrieval: Once a thumbnail is generated, it can be retrieved via its filename.

Installation & Setup
1. Clone the repository

To get started with the project, clone the repository to your local machine:

git clone https://github.com/yourusername/thumbnail-service.git
cd thumbnail-service
2. Set up the project

Make sure you have JDK 17 or later installed. If not, download and install it from here
.

3. Run the application

After cloning the repository, run the following Maven command to build and run the Spring Boot application:

mvn spring-boot:run

The application will be accessible on http://localhost:8080
.

Usage

Uploading Images:
Use Postman or any API testing tool to send a POST request to /api/thumbnails/upload. Make sure to add the image files in the form-data body under the key images.

Retrieving Thumbnails:
Once the thumbnails are generated, send a GET request to /api/thumbnails/retrieve/{filename} to download the generated thumbnail.

Error Handling

400 Bad Request: Invalid input, such as missing image files or incorrect file formats.

500 Internal Server Error: Issues encountered while processing the image (e.g., out of memory, unsupported file format).

404 Not Found: If the requested thumbnail doesn't exist.

Testing

You can use Postman to test the API endpoints. Here's a sample POST request for uploading an image:

URL: http://localhost:8080/api/thumbnails/upload

Body: Select form-data and upload an image. Optionally, set the width, height, and preset parameters.

For retrieving a thumbnail:

URL: http://localhost:8080/api/thumbnails/retrieve/{filename}

Future Enhancements

Asynchronous Processing: Currently, the service processes each image synchronously. We could implement a queue-based system (e.g., using RabbitMQ or Kafka) to process images asynchronously.

Error Logging: Improve error handling and logging for easier debugging.

Support More Formats: Currently, the service supports JPEG and PNG. Adding support for more formats like GIF or BMP could be considered.