<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Upload Study Material</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Inter:wght@100..900&display=swap');
        body { font-family: 'Inter', sans-serif; background-color: #f3f4f6; }
    </style>
</head>
<body class="min-h-screen flex items-center justify-center">

    <div class="bg-white rounded-xl shadow-2xl w-full max-w-xl p-8 m-4">
        <h3 class="text-3xl font-bold text-gray-800 mb-1">Upload Material</h3>
        <p class="text-sm text-gray-500 mb-6">Share documents with your peers.</p>

        <c:if test="${not empty param.error}">
            <div class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded relative mb-4" role="alert">
                <strong class="font-bold">Error!</strong>
                <span class="block sm:inline">${param.error}</span>
            </div>
        </c:if>

        <form action="uploadMaterial" method="POST" enctype="multipart/form-data" class="space-y-6">
            
            <div>
                <label for="title" class="block text-sm font-medium text-gray-700 mb-2">Material Title</label>
                <input type="text" id="title" name="title" required minlength="5" maxlength="100"
                    class="w-full border border-gray-300 rounded-lg p-3 focus:ring-indigo-500 focus:border-indigo-500 shadow-sm" 
                    placeholder="e.g., Final Exam Review Guide">
            </div>

            <div>
                <label for="courseId" class="block text-sm font-medium text-gray-700 mb-2">Select Course</label>
                <select id="courseId" name="courseId" required
                    class="w-full border border-gray-300 rounded-lg p-3 focus:ring-indigo-500 focus:border-indigo-500 shadow-sm">
                    <option value="" disabled selected>-- Choose a Course --</option>
                    <c:forEach var="course" items="${courseList}">
                        <option value="${course.id}">${course.code}: ${course.name} (${course.professor})</option>
                    </c:forEach>
                </select>
            </div>

            <div>
                <label for="studyFile" class="block text-sm font-medium text-gray-700 mb-2">Select File (Max 5MB)</label>
                <input type="file" id="studyFile" name="studyFile" required 
                    class="w-full text-sm text-gray-500
                    file:mr-4 file:py-2 file:px-4
                    file:rounded-full file:border-0
                    file:text-sm file:font-semibold
                    file:bg-indigo-50 file:text-indigo-700
                    hover:file:bg-indigo-100">
                <p class="text-xs text-gray-500 mt-1">PDF, DOCX, PPT, etc. only.</p>
            </div>

            <div class="pt-4 flex justify-between space-x-3">
                <a href="materials" class="px-5 py-2.5 text-sm font-medium text-gray-700 bg-gray-100 rounded-lg hover:bg-gray-200 transition border">
                    Back to Materials
                </a>
                <button type="submit" class="px-6 py-2.5 text-sm font-medium text-white bg-indigo-600 rounded-lg hover:bg-indigo-700 transition shadow-lg">
                    Upload & Share
                </button>
            </div>
        </form>
    </div>
</body>
</html>