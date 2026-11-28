package com.caldepro.br.ui.navigation

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "CALDEPRO BR")
    object Cylinder : Screen("cylinder", "Desenvolvimento de Cilindro")
    object Cone : Screen("cone", "Desenvolvimento de Cone")
    object ConcentricReducer : Screen("concentric_reducer", "Redução Concêntrica")
    object SegmentElbow : Screen("segment_elbow", "Curva de Gomos")
    object PlateWeight : Screen("plate_weight", "Peso da Chapa")
    object PipeWeight : Screen("pipe_weight", "Peso do Tubo")
    object PlateArea : Screen("plate_area", "Área da Chapa")
    object TankVolume : Screen("tank_volume", "Volume de Tanques")
    object Pythagoras : Screen("pythagoras", "Pitágoras")
    object Converter : Screen("converter", "Conversor mm/pol")
    object Settings : Screen("settings", "Configurações")
}
