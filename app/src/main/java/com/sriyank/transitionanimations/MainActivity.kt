package com.sriyank.transitionanimations

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.transition.*
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
//import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {

	lateinit var scene1: Scene
	lateinit var scene2: Scene
	lateinit var currentScene: Scene
	lateinit var transition: Transition

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.activity_main)

        val sceneRootFrameLayout: ViewGroup
        sceneRootFrameLayout = findViewById( R.id.sceneRootFrameLayout );

		// Step 1: Create a Scene object for both the starting and ending layout
		scene1 = Scene.getSceneForLayout(sceneRootFrameLayout, R.layout.scene1, this)
		scene2 = Scene.getSceneForLayout(sceneRootFrameLayout, R.layout.scene2, this)

		// Step 2: Create a Transition object to define what type of animation you want
		//transition = TransitionInflater.from(this).inflateTransition(R.transition.example_transition)

		scene1.enter()
		currentScene = scene1

	}

	fun onClick(view: View) {

		// Step 3: Call TransitionManager.go() to run animation
		if (currentScene == scene1) {
			currentScene = scene2
		} else {
			currentScene = scene1
		}

	}
}