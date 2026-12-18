package br.com.usinasantafe.pcp.presenter.navigation

import androidx.navigation.NavHostController
import br.com.usinasantafe.pcp.presenter.navigation.Args.CPF_VISIT_TERC_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.FLOW_APP_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.FLOW_VEICULO_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.MATRIC_COLAB_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.ID_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.TYPE_EQUIP_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.TYPE_MOV_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.TYPE_OCUPANTE_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Screens.CHAVE_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MATRIC_COLAB_CHAVE_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.CONFIG_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.CPF_VISIT_TERC_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.DESTINO_PROPRIO_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.DESTINO_VISIT_TERC_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.DETALHE_CHAVE_EQUIP_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.DETALHE_CHAVE_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.DETALHE_PROPRIO_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.DETALHE_RESIDENCIA_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.DETALHE_VISIT_TERC_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.EQUIP_CHAVE_EQUIP_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.NRO_EQUIP_PROPRIO_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.EQUIP_SEG_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.PASSAG_COLAB_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.LOCAL_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MATRIC_COLAB_CHAVE_EQUIP_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MATRIC_COLAB_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MATRIC_VIGIA_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MENU_APONT_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MENU_INICIAL_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MOTORISTA_RESIDENCIA_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.CONTROLE_CHAVE_EDIT_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.CONTROLE_CHAVE_EQUIP_EDIT_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.CONTROLE_CHAVE_EQUIP_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.CONTROLE_CHAVE_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.FOTO_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MOV_EQUIP_PROPRIO_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MOV_EQUIP_RESIDENCIA_EDIT_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MOV_EQUIP_RESIDENCIA_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MOV_EQUIP_VISIT_TERC_EDIT_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.MOV_EQUIP_VISIT_TERC_LIST_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.NOME_COLAB_CHAVE_EQUIP_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.NOME_COLAB_CHAVE_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.NOME_COLAB_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.NOME_VIGIA_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.NOME_VISIT_TERC_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.NOTA_FISCAL_PROPRIO_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.OBSERV_CHAVE_EQUIP_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.OBSERV_CHAVE_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.OBSERV_PROPRIO_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.OBSERV_RESIDENCIA_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.OBSERV_VISIT_TERC_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.PASSAG_VISIT_TERC_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.PLACA_RESIDENCIA_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.PLACA_VISIT_TERC_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.SENHA_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.SPLASH_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.TIPO_VISIT_TERC_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.VEICULO_RESIDENCIA_SCREEN
import br.com.usinasantafe.pcp.presenter.navigation.Screens.VEICULO_VISIT_TERC_SCREEN

object Screens {
    const val SPLASH_SCREEN = "splash"
    const val MENU_INICIAL_SCREEN = "menuInicial"
    const val SENHA_SCREEN = "senha"
    const val CONFIG_SCREEN = "config"
    const val MATRIC_VIGIA_SCREEN = "matricVigia"
    const val NOME_VIGIA_SCREEN = "nomeVigia"
    const val LOCAL_SCREEN = "local"
    const val MENU_APONT_SCREEN = "menuApont"
    const val MOV_EQUIP_PROPRIO_LIST_SCREEN = "movEquipProprioList"
    const val MATRIC_COLAB_SCREEN = "matricColab"
    const val NOME_COLAB_SCREEN = "nomeColab"
    const val DETALHE_PROPRIO_SCREEN = "detalheProprio"
    const val PASSAG_COLAB_LIST_SCREEN = "passagColabList"
    const val NRO_EQUIP_PROPRIO_SCREEN = "equipProprio"
    const val EQUIP_SEG_LIST_SCREEN = "equipSegList"
    const val DESTINO_PROPRIO_SCREEN = "destinoProprio"
    const val NOTA_FISCAL_PROPRIO_SCREEN = "notaFiscalProprio"
    const val OBSERV_PROPRIO_SCREEN = "observProprio"
    const val MOV_EQUIP_VISIT_TERC_LIST_SCREEN = "movEquipVisitTercList"
    const val CPF_VISIT_TERC_SCREEN = "cpfVisitTerc"
    const val DESTINO_VISIT_TERC_SCREEN = "destinoVisitTerc"
    const val DETALHE_VISIT_TERC_SCREEN = "detalheVisitTerc"
    const val MOV_EQUIP_VISIT_TERC_EDIT_SCREEN = "movEquipVisitTercEditList"
    const val NOME_VISIT_TERC_SCREEN = "nomeVisitTerc"
    const val OBSERV_VISIT_TERC_SCREEN = "observVisitTerc"
    const val PASSAG_VISIT_TERC_SCREEN = "passagVisitTerc"
    const val PLACA_VISIT_TERC_SCREEN = "placaVisitTerc"
    const val TIPO_VISIT_TERC_SCREEN = "tipoVisitTerc"
    const val VEICULO_VISIT_TERC_SCREEN = "veiculoVisitTerc"
    const val MOV_EQUIP_RESIDENCIA_LIST_SCREEN = "movEquipResidenciaList"
    const val MOTORISTA_RESIDENCIA_SCREEN = "motoristaResidencia"
    const val OBSERV_RESIDENCIA_SCREEN = "observResidencia"
    const val PLACA_RESIDENCIA_SCREEN = "placaResidencia"
    const val VEICULO_RESIDENCIA_SCREEN = "veiculoResidencia"
    const val MOV_EQUIP_RESIDENCIA_EDIT_LIST_SCREEN = "movEquipResidencialEditList"
    const val DETALHE_RESIDENCIA_SCREEN = "detalheResidencia"
    const val CONTROLE_CHAVE_LIST_SCREEN = "controleChaveList"
    const val CONTROLE_CHAVE_EDIT_LIST_SCREEN = "controleChaveEditList"
    const val DETALHE_CHAVE_SCREEN = "detalheChave"
    const val CHAVE_LIST_SCREEN = "chaveList"
    const val MATRIC_COLAB_CHAVE_SCREEN = "matricColabChave"
    const val NOME_COLAB_CHAVE_SCREEN = "nomeColabChave"
    const val OBSERV_CHAVE_SCREEN = "observChave"
    const val CONTROLE_CHAVE_EQUIP_LIST_SCREEN = "controleChaveEquipList"
    const val CONTROLE_CHAVE_EQUIP_EDIT_LIST_SCREEN = "controleChaveEquipEditList"
    const val DETALHE_CHAVE_EQUIP_SCREEN = "detalheChaveEquip"
    const val MATRIC_COLAB_CHAVE_EQUIP_SCREEN = "matricColabChaveEquip"
    const val NOME_COLAB_CHAVE_EQUIP_SCREEN = "nomeColabChaveEquip"
    const val EQUIP_CHAVE_EQUIP_SCREEN = "equipChaveEquip"
    const val OBSERV_CHAVE_EQUIP_SCREEN = "observChaveEquip"
    const val FOTO_SCREEN = "foto"
}

object Args {
    const val FLOW_APP_ARGS = "flowApp"
    const val TYPE_OCUPANTE_ARGS = "typeOcupante"
    const val TYPE_EQUIP_ARGS = "typeEquip"
    const val TYPE_MOV_ARGS = "typeMov"
    const val ID_ARGS = "id"
    const val MATRIC_COLAB_ARGS = "matricColab"
    const val CPF_VISIT_TERC_ARGS = "cpfVisitTerc"
    const val FLOW_VEICULO_ARGS = "flowVeiculo"
}

object Routes {
    const val SPLASH_ROUTE = SPLASH_SCREEN
    const val MENU_INICIAL_ROUTE = MENU_INICIAL_SCREEN
    const val SENHA_ROUTE = SENHA_SCREEN
    const val CONFIG_ROUTE = CONFIG_SCREEN
    const val MATRIC_VIGIA_ROUTE = MATRIC_VIGIA_SCREEN
    const val NOME_VIGIA_ROUTE = NOME_VIGIA_SCREEN
    const val LOCAL_ROUTE = LOCAL_SCREEN
    const val MENU_APONT_ROUTE = MENU_APONT_SCREEN
    const val MOV_EQUIP_PROPRIO_LIST_ROUTE = MOV_EQUIP_PROPRIO_LIST_SCREEN
    const val MATRIC_COLAB_ROUTE =
        "$MATRIC_COLAB_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_OCUPANTE_ARGS}/{$ID_ARGS}"
    const val NOME_COLAB_ROUTE =
        "$NOME_COLAB_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_OCUPANTE_ARGS}/{$ID_ARGS}/{$MATRIC_COLAB_ARGS}"
    const val PASSAG_COLAB_LIST_ROUTE =
        "$PASSAG_COLAB_LIST_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_OCUPANTE_ARGS}/{$ID_ARGS}"
    const val DETALHE_MOV_PROPRIO_ROUTE = "$DETALHE_PROPRIO_SCREEN/{$ID_ARGS}"
    const val NRO_EQUIP_PROPRIO_ROUTE =
        "$NRO_EQUIP_PROPRIO_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_EQUIP_ARGS}/{$ID_ARGS}"
    const val EQUIP_SEG_LIST_ROUTE =
        "$EQUIP_SEG_LIST_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_EQUIP_ARGS}/{$ID_ARGS}"
    const val DESTINO_PROPRIO_ROUTE = "$DESTINO_PROPRIO_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val NOTA_FISCAL_PROPRIO_ROUTE = "$NOTA_FISCAL_PROPRIO_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val OBSERV_PROPRIO_ROUTE = "$OBSERV_PROPRIO_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val MOV_EQUIP_VISIT_TERC_LIST_ROUTE = MOV_EQUIP_VISIT_TERC_LIST_SCREEN
    const val VEICULO_VISIT_TERC_ROUTE = "$VEICULO_VISIT_TERC_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val PLACA_VISIT_TERC_ROUTE = "$PLACA_VISIT_TERC_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val TIPO_VISIT_TERC_ROUTE = TIPO_VISIT_TERC_SCREEN
    const val CPF_VISIT_TERC_ROUTE =
        "$CPF_VISIT_TERC_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_OCUPANTE_ARGS}/{$ID_ARGS}"
    const val NOME_VISIT_TERC_ROUTE =
        "$NOME_VISIT_TERC_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_OCUPANTE_ARGS}/{$ID_ARGS}/{$CPF_VISIT_TERC_ARGS}"
    const val PASSAG_VISIT_TERC_ROUTE =
        "$PASSAG_VISIT_TERC_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_OCUPANTE_ARGS}/{$ID_ARGS}"
    const val DESTINO_VISIT_TERC_ROUTE = "$DESTINO_VISIT_TERC_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val OBSERV_VISIT_TERC_ROUTE = "$OBSERV_VISIT_TERC_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}"
    const val MOV_EQUIP_VISIT_TERC_EDIT_ROUTE = MOV_EQUIP_VISIT_TERC_EDIT_SCREEN
    const val DETALHE_VISIT_TERC_ROUTE = "$DETALHE_VISIT_TERC_SCREEN/{$ID_ARGS}"
    const val MOV_EQUIP_RESIDENCIA_LIST_ROUTE = MOV_EQUIP_RESIDENCIA_LIST_SCREEN
    const val VEICULO_RESIDENCIA_ROUTE = "$VEICULO_RESIDENCIA_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val PLACA_RESIDENCIA_ROUTE = "$PLACA_RESIDENCIA_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val MOTORISTA_RESIDENCIA_ROUTE = "$MOTORISTA_RESIDENCIA_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val OBSERV_RESIDENCIA_ROUTE = "$OBSERV_RESIDENCIA_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}"
    const val MOV_EQUIP_RESIDENCIA_EDIT_LIST_ROUTE = MOV_EQUIP_RESIDENCIA_EDIT_LIST_SCREEN
    const val DETALHE_RESIDENCIA_ROUTE = "$DETALHE_RESIDENCIA_SCREEN/{$ID_ARGS}"
    const val CONTROLE_CHAVE_LIST_ROUTE = CONTROLE_CHAVE_LIST_SCREEN
    const val CONTROLE_CHAVE_EDIT_LIST_ROUTE = CONTROLE_CHAVE_EDIT_LIST_SCREEN
    const val DETALHE_CHAVE_ROUTE = "$DETALHE_CHAVE_SCREEN/{$ID_ARGS}"
    const val CHAVE_LIST_ROUTE = "$CHAVE_LIST_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val MATRIC_COLAB_CHAVE_ROUTE = "$MATRIC_COLAB_CHAVE_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}"
    const val NOME_COLAB_CHAVE_ROUTE = "$NOME_COLAB_CHAVE_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}/{$MATRIC_COLAB_ARGS}"
    const val OBSERV_CHAVE_ROUTE = "$OBSERV_CHAVE_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}"
    const val CONTROLE_CHAVE_EQUIP_LIST_ROUTE = CONTROLE_CHAVE_EQUIP_LIST_SCREEN
    const val CONTROLE_CHAVE_EQUIP_EDIT_LIST_ROUTE = CONTROLE_CHAVE_EQUIP_EDIT_LIST_SCREEN
    const val DETALHE_CHAVE_EQUIP_ROUTE = "$DETALHE_CHAVE_EQUIP_SCREEN/{$ID_ARGS}"
    const val EQUIP_CHAVE_EQUIP_ROUTE = "$EQUIP_CHAVE_EQUIP_SCREEN/{$FLOW_APP_ARGS}/{$ID_ARGS}"
    const val MATRIC_COLAB_CHAVE_EQUIP_ROUTE = "$MATRIC_COLAB_CHAVE_EQUIP_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}"
    const val NOME_COLAB_CHAVE_EQUIP_ROUTE = "$NOME_COLAB_CHAVE_EQUIP_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}/{$MATRIC_COLAB_ARGS}"
    const val OBSERV_CHAVE_EQUIP_ROUTE = "$OBSERV_CHAVE_EQUIP_SCREEN/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}"
    const val FOTO_ROUTE = "$FOTO_SCREEN/{$FLOW_VEICULO_ARGS}/{$FLOW_APP_ARGS}/{$TYPE_MOV_ARGS}/{$ID_ARGS}"
}

class NavigationActions(private val navController: NavHostController) {

    fun navigateToSplash() {
        navController.navigate(SPLASH_SCREEN)
    }

    ///////////////////////// Config //////////////////////////////////

    fun navigateToSenha() {
        navController.navigate(SENHA_SCREEN)
    }

    fun navigateToMenuInicial() {
        navController.navigate(MENU_INICIAL_SCREEN)
    }

    fun navigateToConfig() {
        navController.navigate(CONFIG_SCREEN)
    }

    ////////////////////////////////////////////////////////////////////

    ///////////////////////// Initial //////////////////////////////////

    fun navigateToMatricVigia() {
        navController.navigate(MATRIC_VIGIA_SCREEN)
    }

    fun navigateToNomeVigia() {
        navController.navigate(NOME_VIGIA_SCREEN)
    }

    fun navigateToLocal() {
        navController.navigate(LOCAL_SCREEN)
    }

    fun navigateToMenuApont() {
        navController.navigate(MENU_APONT_SCREEN)
    }

    ////////////////////////////////////////////////////////////////////

    ///////////////////////// Proprio //////////////////////////////////

    fun navigationToMovEquipProprioList() {
        navController.navigate(MOV_EQUIP_PROPRIO_LIST_SCREEN)
    }

    fun navigationToMatricColab(flowApp: Int, typeOcupante: Int, id: Int) {
        navController.navigate("${MATRIC_COLAB_SCREEN}/${flowApp}/${typeOcupante}/${id}")
    }

    fun navigationToNomeColab(flowApp: Int, typeOcupante: Int, id: Int, matricColab: String) {
        navController.navigate("${NOME_COLAB_SCREEN}/${flowApp}/${typeOcupante}/${id}/${matricColab}")
    }

    fun navigationToPassagColabList(flowApp: Int, typeOcupante: Int, id: Int) {
        navController.navigate("${PASSAG_COLAB_LIST_SCREEN}/${flowApp}/${typeOcupante}/${id}")
    }

    fun navigationToNroEquip(flowApp: Int, typeEquip: Int, id: Int) {
        navController.navigate("$NRO_EQUIP_PROPRIO_SCREEN/${flowApp}/${typeEquip}/${id}")
    }

    fun navigationToEquipSegList(flowApp: Int, typeEquip: Int, id: Int) {
        navController.navigate("${EQUIP_SEG_LIST_SCREEN}/${flowApp}/${typeEquip}/${id}")
    }

    fun navigationToDetalheProprio(id: Int) {
        navController.navigate("${DETALHE_PROPRIO_SCREEN}/${id}")
    }

    fun navigationToDestinoProprio(flowApp: Int, id: Int) {
        navController.navigate("${DESTINO_PROPRIO_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToNotaFiscalProprio(flowApp: Int, id: Int) {
        navController.navigate("${NOTA_FISCAL_PROPRIO_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToObservProprio(flowApp: Int, id: Int) {
        navController.navigate("${OBSERV_PROPRIO_SCREEN}/${flowApp}/${id}")
    }

    ////////////////////////////////////////////////////////////////////

    ///////////////////////// VisitTerc ////////////////////////////////

    fun navigationToMovEquipVisitTercList() {
        navController.navigate(MOV_EQUIP_VISIT_TERC_LIST_SCREEN)
    }

    fun navigationToVeiculoVisitTerc(flowApp: Int, id: Int) {
        navController.navigate("${VEICULO_VISIT_TERC_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToPlacaVisitTerc(flowApp: Int, id: Int) {
        navController.navigate("${PLACA_VISIT_TERC_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToTipoVisitTerc() {
        navController.navigate(TIPO_VISIT_TERC_SCREEN)
    }

    fun navigationToCpfVisitTerc(flowApp: Int, typeOcupante: Int, id: Int) {
        navController.navigate("${CPF_VISIT_TERC_SCREEN}/${flowApp}/${typeOcupante}/${id}")
    }

    fun navigationToNomeVisitTerc(flowApp: Int, typeOcupante: Int, id: Int, cpfVisitTerc: String) {
        navController.navigate("${NOME_VISIT_TERC_SCREEN}/${flowApp}/${typeOcupante}/${id}/${cpfVisitTerc}")
    }

    fun navigationToPassagVisitTerc(flowApp: Int, typeOcupante: Int, id: Int) {
        navController.navigate("${PASSAG_VISIT_TERC_SCREEN}/${flowApp}/${typeOcupante}/${id}")
    }

    fun navigationToDestinoVisitTerc(flowApp: Int, id: Int) {
        navController.navigate("${DESTINO_VISIT_TERC_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToObservVisitTerc(flowApp: Int, typeMov: Int, id: Int) {
        navController.navigate("${OBSERV_VISIT_TERC_SCREEN}/${flowApp}/${typeMov}/${id}")
    }

    fun navigationToMovEquipVisitTercEditList() {
        navController.navigate(MOV_EQUIP_VISIT_TERC_EDIT_SCREEN)
    }

    fun navigationToDetalheVisitTerc(id: Int) {
        navController.navigate("${DETALHE_VISIT_TERC_SCREEN}/${id}")
    }

    ////////////////////////////////////////////////////////////////////

    ///////////////////////// Residencia ///////////////////////////////

    fun navigationToMovEquipResidenciaList() {
        navController.navigate(MOV_EQUIP_RESIDENCIA_LIST_SCREEN)
    }

    fun navigationToVeiculoResidencia(flowApp: Int, id: Int) {
        navController.navigate("${VEICULO_RESIDENCIA_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToPlacaResidencia(flowApp: Int, id: Int) {
        navController.navigate("${PLACA_RESIDENCIA_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToMotoristaResidencia(flowApp: Int, id: Int) {
        navController.navigate("${MOTORISTA_RESIDENCIA_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToObservResidencia(flowApp: Int, typeMov: Int, id: Int) {
        navController.navigate("${OBSERV_RESIDENCIA_SCREEN}/${flowApp}/${typeMov}/${id}")
    }

    fun navigationToMovEquipResidenciaEditList() {
        navController.navigate(MOV_EQUIP_RESIDENCIA_EDIT_LIST_SCREEN)
    }

    fun navigationToDetalheResidencia(id: Int) {
        navController.navigate("${DETALHE_RESIDENCIA_SCREEN}/${id}")
    }

    ////////////////////////////////////////////////////////////////////

    /////////////////////////// Chave //////////////////////////////////

    fun navigationToControleChaveList() {
        navController.navigate(CONTROLE_CHAVE_LIST_SCREEN)
    }

    fun navigationToChaveList(flowApp: Int, id: Int) {
        navController.navigate("${CHAVE_LIST_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToMatriColabChave(flowApp: Int, typeMov: Int, id: Int) {
        navController.navigate("${MATRIC_COLAB_CHAVE_SCREEN}/${flowApp}/${typeMov}/${id}")
    }

    fun navigationToNomeColabChave(flowApp: Int, typeMov: Int, id: Int, matricColab: String) {
        navController.navigate("${NOME_COLAB_CHAVE_SCREEN}/${flowApp}/${typeMov}/${id}/${matricColab}")
    }

    fun navigationToObservChave(flowApp: Int, typeMov: Int, id: Int) {
        navController.navigate("${OBSERV_CHAVE_SCREEN}/${flowApp}/${typeMov}/${id}")
    }

    fun navigationToControleChaveEditList() {
        navController.navigate(CONTROLE_CHAVE_EDIT_LIST_SCREEN)
    }

    fun navigationToDetalheChave(id: Int) {
        navController.navigate("${DETALHE_CHAVE_SCREEN}/${id}")
    }

    ////////////////////////////////////////////////////////////////////

    /////////////////////////// Chave Equip //////////////////////////////////

    fun navigationToControleChaveEquipList() {
        navController.navigate(CONTROLE_CHAVE_EQUIP_LIST_SCREEN)
    }

    fun navigationToEquipChave(flowApp: Int, id: Int) {
        navController.navigate("${EQUIP_CHAVE_EQUIP_SCREEN}/${flowApp}/${id}")
    }

    fun navigationToMatricColabChaveEquip(flowApp: Int, typeMov: Int, id: Int) {
        navController.navigate("${MATRIC_COLAB_CHAVE_EQUIP_SCREEN}/${flowApp}/${typeMov}/${id}")
    }

    fun navigationToNomeColabChaveEquip(flowApp: Int, typeMov: Int, id: Int, matricColab: String) {
        navController.navigate("${NOME_COLAB_CHAVE_EQUIP_SCREEN}/${flowApp}/${typeMov}/${id}/${matricColab}")
    }

    fun navigationToObservChaveEquip(flowApp: Int, typeMov: Int, id: Int) {
        navController.navigate("${OBSERV_CHAVE_EQUIP_SCREEN}/${flowApp}/${typeMov}/${id}")
    }

    fun navigationToControleChaveEquipEditList() {
        navController.navigate(CONTROLE_CHAVE_EQUIP_EDIT_LIST_SCREEN)
    }

    fun navigationToDetalheChaveEquip(id: Int) {
        navController.navigate("${DETALHE_CHAVE_EQUIP_SCREEN}/${id}")
    }

    ////////////////////////////////////////////////////////////////////

    /////////////////////////// Foto //////////////////////////////////

    fun navigationToFoto(flowVeiculo: Int, flowApp: Int, typeMov: Int, id: Int) {
        navController.navigate("${FOTO_SCREEN}/${flowVeiculo}/${flowApp}/${typeMov}/${id}")
    }

    ////////////////////////////////////////////////////////////////////

}
