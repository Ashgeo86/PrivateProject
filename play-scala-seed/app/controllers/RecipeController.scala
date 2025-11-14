package controllers

import javax.inject._
import play.api.mvc._

@Singleton
class RecipeController @Inject()(cc: ControllerComponents) extends AbstractController(cc) {

  def list() = Action { implicit request =>
    Ok("Recipe list will go here")
  }

  def show(id: Long) = Action { implicit request =>
    Ok(s"Showing recipe $id")
  }

  def test() = Action {
    Ok("Recipe controller is working!")
  }
}