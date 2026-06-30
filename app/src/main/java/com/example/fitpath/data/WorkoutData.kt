package com.example.fitpath.data

import com.example.fitpath.R
import com.example.fitpath.model.Exercise

object WorkoutData {
    fun getExercisesForDay(day: Int): List<Exercise> {
        return when (day) {
            1 -> listOf(
                Exercise(1, "Jumping Jacks", "20 sec", R.drawable.jumpingjacks),
                Exercise(2, "Incline Push-Ups", "10 times", R.drawable.inclinepushups),
                Exercise(3, "Tricep Dips on Chair", "8 times", R.drawable.tricepdipsonchair),
                Exercise(4, "Shoulder Taps", "12 times", R.drawable.shouldertaps),
                Exercise(5, "Incline Push-Ups", "8 times", R.drawable.inclinepushups),
                Exercise(6, "Tricep Dips on Chair", "6 times", R.drawable.tricepdipsonchair),
                Exercise(7, "Shoulder Taps", "10 times", R.drawable.shouldertaps),
                Exercise(8, "Cobra Stretch", "30 sec", R.drawable.cobrastretch)
            )
            2 -> listOf(
                Exercise(1, "Jumping Jacks", "20 sec", R.drawable.jumpingjacks),
                Exercise(2, "Heel Touch", "12 times", R.drawable.heeltouch),
                Exercise(3, "Glute Bridges", "10 times", R.drawable.glutebridges),
                Exercise(4, "Plank", "20 sec", R.drawable.plank),
                Exercise(5, "Heel Touch", "10 times", R.drawable.heeltouch),
                Exercise(6, "Glute Bridges", "8 times", R.drawable.glutebridges),
                Exercise(7, "Plank", "15 sec", R.drawable.plank),
                Exercise(8, "Cobra Stretch", "30 sec", R.drawable.cobrastretch)
            )
            3 -> emptyList() // Rest Day
            4 -> listOf(
                Exercise(1, "Jumping Jacks", "20 sec", R.drawable.jumpingjacks),
                Exercise(2, "Bodyweight Squats", "10 times", R.drawable.bodyweightsquats),
                Exercise(3, "Donkey Kicks", "10 times", R.drawable.donkeykicks),
                Exercise(4, "Calf Raises", "12 times", R.drawable.calfraises),
                Exercise(5, "Wall Sit", "15 sec", R.drawable.wallsit),
                Exercise(6, "Bodyweight Squats", "8 times", R.drawable.bodyweightsquats),
                Exercise(7, "Calf Raises", "10 times", R.drawable.calfraises),
                Exercise(8, "Cobra Stretch", "30 sec", R.drawable.cobrastretch)
            )
            5 -> listOf(
                Exercise(1, "Jumping Jacks", "20 sec", R.drawable.jumpingjacks),
                Exercise(2, "High Knees", "20 sec", R.drawable.highknees),
                Exercise(3, "Inchworm", "5 times", R.drawable.inchworm),
                Exercise(4, "High Knees", "15 sec", R.drawable.highknees),
                Exercise(5, "Inchworm", "4 times", R.drawable.inchworm),
                Exercise(6, "Bird Dog", "8 times", R.drawable.birddog),
                Exercise(7, "Plank", "20 sec", R.drawable.plank),
                Exercise(8, "Cobra Stretch", "30 sec", R.drawable.cobrastretch)
            )
            6 -> listOf(
                Exercise(1, "Jumping Jacks", "20 sec", R.drawable.jumpingjacks),
                Exercise(2, "Wall Sit", "20 sec", R.drawable.wallsit),
                Exercise(3, "Bird Dog", "8 times", R.drawable.birddog),
                Exercise(4, "Heel Touch", "12 times", R.drawable.heeltouch),
                Exercise(5, "Incline Push-Ups", "8 times", R.drawable.inclinepushups),
                Exercise(6, "Bodyweight Squats", "10 times", R.drawable.bodyweightsquats),
                Exercise(7, "Glute Bridges", "10 times", R.drawable.glutebridges),
                Exercise(8, "Cobra Stretch", "30 sec", R.drawable.cobrastretch)
            )
            7 -> emptyList() // Rest Day
            8 -> listOf(
                Exercise(1, "Jumping Jacks", "30 sec", R.drawable.jumpingjacks),
                Exercise(2, "Incline Push-Ups", "12 times", R.drawable.inclinepushups),
                Exercise(3, "Push-Ups", "8 times", R.drawable.pushups),
                Exercise(4, "Tricep Dips on Chair", "10 times", R.drawable.tricepdipsonchair),
                Exercise(5, "Shoulder Taps", "16 times", R.drawable.shouldertaps),
                Exercise(6, "Incline Push-Ups", "10 times", R.drawable.inclinepushups),
                Exercise(7, "Tricep Dips on Chair", "8 times", R.drawable.tricepdipsonchair),
                Exercise(8, "Shoulder Taps", "12 times", R.drawable.shouldertaps),
                Exercise(9, "Cobra Stretch", "40 sec", R.drawable.cobrastretch)
            )
            9 -> listOf(
                Exercise(1, "Jumping Jacks", "30 sec", R.drawable.jumpingjacks),
                Exercise(2, "Heel Touch", "16 times", R.drawable.heeltouch),
                Exercise(3, "Reverse Crunches", "8 times", R.drawable.reversecrunches),
                Exercise(4, "Flutter Kicks", "20 sec", R.drawable.flutterkicks),
                Exercise(5, "Plank", "30 sec", R.drawable.plank),
                Exercise(6, "Heel Touch", "12 times", R.drawable.heeltouch),
                Exercise(7, "Reverse Crunches", "6 times", R.drawable.reversecrunches),
                Exercise(8, "Flutter Kicks", "15 sec", R.drawable.flutterkicks),
                Exercise(9, "Cobra Stretch", "40 sec", R.drawable.cobrastretch)
            )
            10 -> emptyList()
            11 -> listOf(
                Exercise(1, "Jumping Jacks", "30 sec", R.drawable.jumpingjacks),
                Exercise(2, "Bodyweight Squats", "12 times", R.drawable.bodyweightsquats),
                Exercise(3, "Backward Lunges", "8 times", R.drawable.backwardlunges),
                Exercise(4, "Donkey Kicks", "12 times", R.drawable.donkeykicks),
                Exercise(5, "Wall Sit", "30 sec", R.drawable.wallsit),
                Exercise(6, "Calf Raises", "15 times", R.drawable.calfraises),
                Exercise(7, "Bodyweight Squats", "10 times", R.drawable.bodyweightsquats),
                Exercise(8, "Donkey Kicks", "10 times", R.drawable.donkeykicks),
                Exercise(9, "Cobra Stretch", "40 sec", R.drawable.cobrastretch)
            )
            12 -> listOf(
                Exercise(1, "Jumping Jacks", "30 sec", R.drawable.jumpingjacks),
                Exercise(2, "High Knees", "30 sec", R.drawable.highknees),
                Exercise(3, "Inchworm", "7 times", R.drawable.inchworm),
                Exercise(4, "Burpees", "5 times", R.drawable.burpees),
                Exercise(5, "High Knees", "20 sec", R.drawable.highknees),
                Exercise(6, "Inchworm", "5 times", R.drawable.inchworm),
                Exercise(7, "Burpees", "4 times", R.drawable.burpees),
                Exercise(8, "Plank", "30 sec", R.drawable.plank),
                Exercise(9, "Cobra Stretch", "40 sec", R.drawable.cobrastretch)
            )
            13 -> listOf(
                Exercise(1, "Jumping Jacks", "30 sec", R.drawable.jumpingjacks),
                Exercise(2, "Bird Dog", "12 times", R.drawable.birddog),
                Exercise(3, "Glute Bridges", "12 times", R.drawable.glutebridges),
                Exercise(4, "Calf Raises", "15 times", R.drawable.calfraises),
                Exercise(5, "Plank", "30 sec", R.drawable.plank),
                Exercise(6, "Bird Dog", "10 times", R.drawable.birddog),
                Exercise(7, "Glute Bridges", "10 times", R.drawable.glutebridges),
                Exercise(8, "Calf Raises", "12 times", R.drawable.calfraises),
                Exercise(9, "Cobra Stretch", "40 sec", R.drawable.cobrastretch)
            )
            14 -> emptyList()
            15 -> listOf(
                Exercise(1, "Jumping Jacks", "40 sec", R.drawable.jumpingjacks),
                Exercise(2, "Push-Ups", "10 times", R.drawable.pushups),
                Exercise(3, "Push Up and Rotation", "6 times", R.drawable.pushupandrotation),
                Exercise(4, "Decline Push-Ups", "6 times", R.drawable.declinepushups),
                Exercise(5, "Tricep Dips on Chair", "12 times", R.drawable.tricepdipsonchair),
                Exercise(6, "Push-Ups", "8 times", R.drawable.pushups),
                Exercise(7, "Decline Push-Ups", "5 times", R.drawable.declinepushups),
                Exercise(8, "Tricep Dips on Chair", "10 times", R.drawable.tricepdipsonchair),
                Exercise(9, "Shoulder Taps", "16 times", R.drawable.shouldertaps),
                Exercise(10, "Cobra Stretch", "45 sec", R.drawable.cobrastretch)
            )
            16 -> listOf(
                Exercise(1, "Jumping Jacks", "40 sec", R.drawable.jumpingjacks),
                Exercise(2, "Reverse Crunches", "12 times", R.drawable.reversecrunches),
                Exercise(3, "Flutter Kicks", "30 sec", R.drawable.flutterkicks),
                Exercise(4, "Heel Touch", "20 times", R.drawable.heeltouch),
                Exercise(5, "Plank", "40 sec", R.drawable.plank),
                Exercise(6, "Reverse Crunches", "10 times", R.drawable.reversecrunches),
                Exercise(7, "Flutter Kicks", "20 sec", R.drawable.flutterkicks),
                Exercise(8, "Heel Touch", "16 times", R.drawable.heeltouch),
                Exercise(9, "Glute Bridges", "12 times", R.drawable.glutebridges),
                Exercise(10, "Cobra Stretch", "45 sec", R.drawable.cobrastretch)
            )
            17 -> emptyList()
            18 -> listOf(
                Exercise(1, "Jumping Jacks", "40 sec", R.drawable.jumpingjacks),
                Exercise(2, "Bodyweight Squats", "15 times", R.drawable.bodyweightsquats),
                Exercise(3, "Backward Lunges", "10 times", R.drawable.backwardlunges),
                Exercise(4, "Wall Sit", "40 sec", R.drawable.wallsit),
                Exercise(5, "Calf Raises", "18 times", R.drawable.calfraises),
                Exercise(6, "Donkey Kicks", "12 times", R.drawable.donkeykicks),
                Exercise(7, "Bodyweight Squats", "12 times", R.drawable.bodyweightsquats),
                Exercise(8, "Backward Lunges", "8 times", R.drawable.backwardlunges),
                Exercise(9, "Wall Sit", "30 sec", R.drawable.wallsit),
                Exercise(10, "Cobra Stretch", "45 sec", R.drawable.cobrastretch)
            )
            19 -> listOf(
                Exercise(1, "Jumping Jacks", "40 sec", R.drawable.jumpingjacks),
                Exercise(2, "High Knees", "40 sec", R.drawable.highknees),
                Exercise(3, "Burpees", "8 times", R.drawable.burpees),
                Exercise(4, "Inchworm", "8 times", R.drawable.inchworm),
                Exercise(5, "High Knees", "30 sec", R.drawable.highknees),
                Exercise(6, "Burpees", "6 times", R.drawable.burpees),
                Exercise(7, "Inchworm", "6 times", R.drawable.inchworm),
                Exercise(8, "Plank", "40 sec", R.drawable.plank),
                Exercise(9, "Bird Dog", "12 times", R.drawable.birddog),
                Exercise(10, "Cobra Stretch", "45 sec", R.drawable.cobrastretch)
            )
            20 -> listOf(
                Exercise(1, "Jumping Jacks", "40 sec", R.drawable.jumpingjacks),
                Exercise(2, "Push Up and Rotation", "8 times", R.drawable.pushupandrotation),
                Exercise(3, "Glute Bridges", "15 times", R.drawable.glutebridges),
                Exercise(4, "Bird Dog", "14 times", R.drawable.birddog),
                Exercise(5, "Shoulder Taps", "20 times", R.drawable.shouldertaps),
                Exercise(6, "Push-Ups", "8 times", R.drawable.pushups),
                Exercise(7, "Bodyweight Squats", "15 times", R.drawable.bodyweightsquats),
                Exercise(8, "Plank", "45 sec", R.drawable.plank),
                Exercise(9, "Cobra Stretch", "45 sec", R.drawable.cobrastretch)
            )
            21 -> emptyList()
            22 -> listOf(
                Exercise(1, "Jumping Jacks", "50 sec", R.drawable.jumpingjacks),
                Exercise(2, "Push-Ups", "12 times", R.drawable.pushups),
                Exercise(3, "Push Up and Rotation", "10 times", R.drawable.pushupandrotation),
                Exercise(4, "Decline Push-Ups", "8 times", R.drawable.declinepushups),
                Exercise(5, "Shoulder Taps", "24 times", R.drawable.shouldertaps),
                Exercise(6, "Push-Ups", "10 times", R.drawable.pushups),
                Exercise(7, "Decline Push-Ups", "6 times", R.drawable.declinepushups),
                Exercise(8, "Tricep Dips on Chair", "12 times", R.drawable.tricepdipsonchair),
                Exercise(9, "Shoulder Taps", "16 times", R.drawable.shouldertaps),
                Exercise(10, "Cobra Stretch", "50 sec", R.drawable.cobrastretch)
            )
            23 -> listOf(
                Exercise(1, "Jumping Jacks", "50 sec", R.drawable.jumpingjacks),
                Exercise(2, "Reverse Crunches", "15 times", R.drawable.reversecrunches),
                Exercise(3, "Flutter Kicks", "40 sec", R.drawable.flutterkicks),
                Exercise(4, "Glute Bridges", "20 times", R.drawable.glutebridges),
                Exercise(5, "Plank", "50 sec", R.drawable.plank),
                Exercise(6, "Reverse Crunches", "12 times", R.drawable.reversecrunches),
                Exercise(7, "Flutter Kicks", "30 sec", R.drawable.flutterkicks),
                Exercise(8, "Heel Touch", "20 times", R.drawable.heeltouch),
                Exercise(9, "Plank", "40 sec", R.drawable.plank),
                Exercise(10, "Cobra Stretch", "50 sec", R.drawable.cobrastretch)
            )
            24 -> emptyList()
            25 -> listOf(
                Exercise(1, "Jumping Jacks", "50 sec", R.drawable.jumpingjacks),
                Exercise(2, "Bodyweight Squats", "20 times", R.drawable.bodyweightsquats),
                Exercise(3, "Backward Lunges", "12 times", R.drawable.backwardlunges),
                Exercise(4, "Wall Sit", "50 sec", R.drawable.wallsit),
                Exercise(5, "Donkey Kicks", "15 times", R.drawable.donkeykicks),
                Exercise(6, "Calf Raises", "20 times", R.drawable.calfraises),
                Exercise(7, "Bodyweight Squats", "15 times", R.drawable.bodyweightsquats),
                Exercise(8, "Backward Lunges", "10 times", R.drawable.backwardlunges),
                Exercise(9, "Wall Sit", "40 sec", R.drawable.wallsit),
                Exercise(10, "Cobra Stretch", "50 sec", R.drawable.cobrastretch)
            )
            26 -> listOf(
                Exercise(1, "Jumping Jacks", "50 sec", R.drawable.jumpingjacks),
                Exercise(2, "High Knees", "50 sec", R.drawable.highknees),
                Exercise(3, "Burpees", "12 times", R.drawable.burpees),
                Exercise(4, "Inchworm", "10 times", R.drawable.inchworm),
                Exercise(5, "High Knees", "40 sec", R.drawable.highknees),
                Exercise(6, "Burpees", "8 times", R.drawable.burpees),
                Exercise(7, "Inchworm", "8 times", R.drawable.inchworm),
                Exercise(8, "Plank", "50 sec", R.drawable.plank),
                Exercise(9, "Bird Dog", "12 times", R.drawable.birddog),
                Exercise(10, "Cobra Stretch", "50 sec", R.drawable.cobrastretch)
            )
            27 -> listOf(
                Exercise(1, "Jumping Jacks", "50 sec", R.drawable.jumpingjacks),
                Exercise(2, "Push-Ups", "12 times", R.drawable.pushups),
                Exercise(3, "Bodyweight Squats", "18 times", R.drawable.bodyweightsquats),
                Exercise(4, "Plank", "45 sec", R.drawable.plank),
                Exercise(5, "Calf Raises", "20 times", R.drawable.calfraises),
                Exercise(6, "Shoulder Taps", "16 times", R.drawable.shouldertaps),
                Exercise(7, "Glute Bridges", "15 times", R.drawable.glutebridges),
                Exercise(8, "Heel Touch", "20 times", R.drawable.heeltouch),
                Exercise(9, "Cobra Stretch", "50 sec", R.drawable.cobrastretch)
            )
            28 -> listOf(
                Exercise(1, "Jumping Jacks", "60 sec", R.drawable.jumpingjacks),
                Exercise(2, "Burpees", "10 times", R.drawable.burpees),
                Exercise(3, "Push Up and Rotation", "8 times", R.drawable.pushupandrotation),
                Exercise(4, "Wall Sit", "60 sec", R.drawable.wallsit),
                Exercise(5, "Plank", "60 sec", R.drawable.plank),
                Exercise(6, "Bodyweight Squats", "20 times", R.drawable.bodyweightsquats),
                Exercise(7, "Reverse Crunches", "15 times", R.drawable.reversecrunches),
                Exercise(8, "High Knees", "45 sec", R.drawable.highknees),
                Exercise(9, "Cobra Stretch", "60 sec", R.drawable.cobrastretch)
            )
            else -> emptyList()
        }
    }
}
