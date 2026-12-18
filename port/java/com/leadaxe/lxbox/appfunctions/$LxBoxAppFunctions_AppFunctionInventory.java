package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.internal.AppFunctionInventory;
import androidx.appfunctions.metadata.AppFunctionArrayTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionBooleanTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.AppFunctionDataTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionIntTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionObjectTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionParameterMetadata;
import androidx.appfunctions.metadata.AppFunctionReferenceTypeMetadata;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionSchemaMetadata;
import androidx.appfunctions.metadata.AppFunctionStringTypeMetadata;
import androidx.appfunctions.metadata.CompileTimeAppFunctionMetadata;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class $LxBoxAppFunctions_AppFunctionInventory implements AppFunctionInventory {
   @NotNull
   private final Map<String, CompileTimeAppFunctionMetadata> functionIdToMetadataMap;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_BODY;
   @NotNull
   private final AppFunctionIntTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_STATUS;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP;
   @NotNull
   private final List<String> COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
   @NotNull
   private final AppFunctionObjectTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP_LABEL;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP_PACKAGENAME;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP;
   @NotNull
   private final List<String> COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
   @NotNull
   private final AppFunctionObjectTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_COUNTRY;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_ERROR;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_IP;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_OUTCOME;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP;
   @NotNull
   private final List<String> COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
   @NotNull
   private final AppFunctionObjectTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXITS_PRIMITIVE_ITEM_TYPE;
   @NotNull
   private final AppFunctionArrayTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXITS;
   @NotNull
   private final AppFunctionIntTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_TOTAL;
   @NotNull
   private final AppFunctionBooleanTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_TRUNCATED;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP;
   @NotNull
   private final List<String> COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
   @NotNull
   private final AppFunctionObjectTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE;
   @NotNull
   private final AppFunctionBooleanTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_CHANGED;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP;
   @NotNull
   private final List<String> COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
   @NotNull
   private final AppFunctionObjectTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE;
   @NotNull
   private final AppFunctionBooleanTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_BLOCKED;
   @NotNull
   private final AppFunctionBooleanTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECT;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP;
   @NotNull
   private final List<String> COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
   @NotNull
   private final AppFunctionObjectTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ADVICE;
   @NotNull
   private final AppFunctionIntTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ELAPSEDMS;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ERROR;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FAILEDSTAGE;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FINDINGS_PRIMITIVE_ITEM_TYPE;
   @NotNull
   private final AppFunctionArrayTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FINDINGS;
   @NotNull
   private final AppFunctionIntTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_HTTPSTATUS;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_OUTCOME;
   @NotNull
   private final AppFunctionReferenceTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ROUTE;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP;
   @NotNull
   private final List<String> COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
   @NotNull
   private final AppFunctionObjectTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE;
   @NotNull
   private final AppFunctionStringTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_PROPERTIES_MAP_STATUS;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_PROPERTIES_MAP;
   @NotNull
   private final List<String> COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST;
   @NotNull
   private final AppFunctionObjectTypeMetadata COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE;
   @NotNull
   private final Map<String, AppFunctionDataTypeMetadata> componentsMetadataDataTypesMap;
   @NotNull
   private final AppFunctionComponentsMetadata componentsMetadata;

   public $LxBoxAppFunctions_AppFunctionInventory() {
      Pair[] var1 = new Pair[]{
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#startVpn",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsStartVpnMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#stopVpn",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsStopVpnMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#getVpnStatus",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsGetVpnStatusMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#listExits",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsListExitsMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#checkUrl",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCheckUrlMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#checkExit",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCheckExitMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#findApps",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsFindAppsMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#selectExit",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsSelectExitMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#getApiHelp",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsGetApiHelpMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         ),
         TuplesKt.to(
            "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#callApi",
            $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCallApiMetadataObject.INSTANCE.getAPP_FUNCTION_METADATA()
         )
      };
      this.functionIdToMetadataMap = MapsKt.mapOf(var1);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_BODY = new AppFunctionStringTypeMetadata(false, "The answer body as a JSON string.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_STATUS = new AppFunctionIntTypeMetadata(
         false, "The status code of the route, as in HTTP: 200 is success, 4xx is a rejected request.", null
      );
      var1 = new Pair[]{
         TuplesKt.to("body", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_BODY),
         TuplesKt.to("status", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP_STATUS)
      };
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP = MapsKt.mapOf(var1);
      String[] var3 = new String[]{"status", "body"};
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = CollectionsKt.listOf(var3);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE = new AppFunctionObjectTypeMetadata(
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_PROPERTIES_MAP,
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST,
         "com.leadaxe.lxbox.appfunctions.ApiResponse",
         true,
         "The answer of an L×Box API route."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP_LABEL = new AppFunctionStringTypeMetadata(false, "The app name shown on the device.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP_PACKAGENAME = new AppFunctionStringTypeMetadata(
         false, "The app package name, such as \"org.telegram.messenger\".", null, null, null
      );
      var1 = new Pair[]{
         TuplesKt.to("label", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP_LABEL),
         TuplesKt.to("packageName", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP_PACKAGENAME)
      };
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP = MapsKt.mapOf(var1);
      String[] var5 = new String[]{"packageName", "label"};
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = CollectionsKt.listOf(var5);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE = new AppFunctionObjectTypeMetadata(
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_PROPERTIES_MAP,
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST,
         "com.leadaxe.lxbox.appfunctions.AppMatch",
         true,
         "An installed app."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_COUNTRY = new AppFunctionStringTypeMetadata(false, "The two-letter country code of the exit address; empty when unknown.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_ERROR = new AppFunctionStringTypeMetadata(false, "The error text; empty on success.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT = new AppFunctionStringTypeMetadata(
         false, "The name of the selected exit, as set by the subscription provider or the user.", null, null, null
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_IP = new AppFunctionStringTypeMetadata(false, "The public IP address of the exit; empty when unknown.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_OUTCOME = new AppFunctionStringTypeMetadata(
         false, "The outcome: \"ok\", \"failed\" or \"vpn_off\".", null, null, null
      );
      var1 = new Pair[]{
         TuplesKt.to("country", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_COUNTRY),
         TuplesKt.to("error", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_ERROR),
         TuplesKt.to("exit", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT),
         TuplesKt.to("ip", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_IP),
         TuplesKt.to("outcome", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP_OUTCOME)
      };
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP = MapsKt.mapOf(var1);
      String[] var7 = new String[]{"outcome", "country", "ip", "exit", "error"};
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = CollectionsKt.listOf(var7);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE = new AppFunctionObjectTypeMetadata(
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_PROPERTIES_MAP,
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST,
         "com.leadaxe.lxbox.appfunctions.ExitCheck",
         true,
         "The actual exit of a routing direction as seen from the internet."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION = new AppFunctionStringTypeMetadata(false, "The direction identifier.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXITS_PRIMITIVE_ITEM_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXITS = new AppFunctionArrayTypeMetadata(
         (AppFunctionDataTypeMetadata)this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXITS_PRIMITIVE_ITEM_TYPE,
         false,
         "Exit names as set by the subscription provider or the user; a name often carries a country flag or a country name."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_TOTAL = new AppFunctionIntTypeMetadata(
         false, "The number of matching exits.", null
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_TRUNCATED = new AppFunctionBooleanTypeMetadata(
         false, "Whether the list was cut short."
      );
      var1 = new Pair[]{
         TuplesKt.to("direction", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION),
         TuplesKt.to("exits", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXITS),
         TuplesKt.to("total", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_TOTAL),
         TuplesKt.to("truncated", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP_TRUNCATED)
      };
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP = MapsKt.mapOf(var1);
      String[] var9 = new String[]{"direction", "exits", "total", "truncated"};
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = CollectionsKt.listOf(var9);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE = new AppFunctionObjectTypeMetadata(
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_PROPERTIES_MAP,
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST,
         "com.leadaxe.lxbox.appfunctions.ExitList",
         true,
         "Exits of a routing direction."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_CHANGED = new AppFunctionBooleanTypeMetadata(
         false, "Whether the selection changed."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION = new AppFunctionStringTypeMetadata(false, "The direction identifier.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT = new AppFunctionStringTypeMetadata(false, "The name of the selected exit.", null, (List)null, null);
      var1 = new Pair[]{
         TuplesKt.to("changed", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_CHANGED),
         TuplesKt.to("direction", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION),
         TuplesKt.to("exit", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT)
      };
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP = MapsKt.mapOf(var1);
      String[] var11 = new String[]{"direction", "exit", "changed"};
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = CollectionsKt.listOf(var11);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE = new AppFunctionObjectTypeMetadata(
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_PROPERTIES_MAP,
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST,
         "com.leadaxe.lxbox.appfunctions.ExitSelection",
         true,
         "The result of selecting an exit in a routing direction."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_BLOCKED = new AppFunctionBooleanTypeMetadata(
         false, "Whether a routing rule blocked the request."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECT = new AppFunctionBooleanTypeMetadata(
         false, "Whether the request went directly, without the VPN."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION = new AppFunctionStringTypeMetadata(false, "The direction identifier the request went through; empty for a direct or blocked route.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT = new AppFunctionStringTypeMetadata(
         false, "The name of the exit the request went through, as set by the subscription provider or the user; empty when unknown.", null, null, null
      );
      var1 = new Pair[]{
         TuplesKt.to("blocked", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_BLOCKED),
         TuplesKt.to("direct", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECT),
         TuplesKt.to("direction", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_DIRECTION),
         TuplesKt.to("exit", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP_EXIT)
      };
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP = MapsKt.mapOf(var1);
      String[] var13 = new String[]{"direction", "exit", "direct", "blocked"};
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = CollectionsKt.listOf(var13);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE = new AppFunctionObjectTypeMetadata(
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_PROPERTIES_MAP,
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST,
         "com.leadaxe.lxbox.appfunctions.RouteInfo",
         true,
         "The route a checked request took."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ADVICE = new AppFunctionStringTypeMetadata(
         false, "What to do next, in one or two sentences.", null, null, null
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ELAPSEDMS = new AppFunctionIntTypeMetadata(
         false, "How long the check took, in milliseconds.", null
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ERROR = new AppFunctionStringTypeMetadata(false, "The error text of the failed step; empty when nothing failed.", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FAILEDSTAGE = new AppFunctionStringTypeMetadata(
         false, "The step that failed: \"dns\", \"route\", \"tunnel\", \"connect\", \"tls\", \"http\"; empty when nothing failed.", null, null, null
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FINDINGS_PRIMITIVE_ITEM_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FINDINGS = new AppFunctionArrayTypeMetadata(
         (AppFunctionDataTypeMetadata)this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FINDINGS_PRIMITIVE_ITEM_TYPE,
         false,
         "Diagnostic codes found during the check."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_HTTPSTATUS = new AppFunctionIntTypeMetadata(
         false, "The HTTP status of the answer; 0 when there was no answer.", null
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_OUTCOME = new AppFunctionStringTypeMetadata(
         false, "The outcome: \"ok\", \"failed\", \"vpn_off\", \"busy\" or \"timeout\".", null, null, null
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ROUTE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.RouteInfo", false, "The route the request took."
      );
      var1 = new Pair[]{
         TuplesKt.to("advice", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ADVICE),
         TuplesKt.to("elapsedMs", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ELAPSEDMS),
         TuplesKt.to("error", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ERROR),
         TuplesKt.to("failedStage", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FAILEDSTAGE),
         TuplesKt.to("findings", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_FINDINGS),
         TuplesKt.to("httpStatus", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_HTTPSTATUS),
         TuplesKt.to("outcome", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_OUTCOME),
         TuplesKt.to("route", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP_ROUTE)
      };
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP = MapsKt.mapOf(var1);
      String[] var15 = new String[]{"outcome", "failedStage", "error", "httpStatus", "elapsedMs", "route", "findings", "advice"};
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = CollectionsKt.listOf(var15);
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE = new AppFunctionObjectTypeMetadata(
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_PROPERTIES_MAP,
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST,
         "com.leadaxe.lxbox.appfunctions.UrlCheckReport",
         true,
         "The result of a check whether an address opens."
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_PROPERTIES_MAP_STATUS = new AppFunctionStringTypeMetadata(
         false, "The tunnel state: one of \"stopped\", \"starting\", \"started\" or \"stopping\".", null, null, null
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_PROPERTIES_MAP = MapsKt.mapOf(
         TuplesKt.to("status", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_PROPERTIES_MAP_STATUS)
      );
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST = CollectionsKt.listOf("status");
      this.COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE = new AppFunctionObjectTypeMetadata(
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_PROPERTIES_MAP,
         this.COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE_REQUIRED_PROPERTIES_LIST,
         "com.leadaxe.lxbox.appfunctions.VpnState",
         true,
         "The state of the L×Box VPN tunnel."
      );
      var1 = new Pair[]{
         TuplesKt.to("com.leadaxe.lxbox.appfunctions.ApiResponse", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APIRESPONSE_OBJECT_DATA_TYPE),
         TuplesKt.to("com.leadaxe.lxbox.appfunctions.AppMatch", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_APPMATCH_OBJECT_DATA_TYPE),
         TuplesKt.to("com.leadaxe.lxbox.appfunctions.ExitCheck", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITCHECK_OBJECT_DATA_TYPE),
         TuplesKt.to("com.leadaxe.lxbox.appfunctions.ExitList", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITLIST_OBJECT_DATA_TYPE),
         TuplesKt.to("com.leadaxe.lxbox.appfunctions.ExitSelection", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_EXITSELECTION_OBJECT_DATA_TYPE),
         TuplesKt.to("com.leadaxe.lxbox.appfunctions.RouteInfo", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_ROUTEINFO_OBJECT_DATA_TYPE),
         TuplesKt.to("com.leadaxe.lxbox.appfunctions.UrlCheckReport", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_URLCHECKREPORT_OBJECT_DATA_TYPE),
         TuplesKt.to("com.leadaxe.lxbox.appfunctions.VpnState", this.COM_LEADAXE_LXBOX_APPFUNCTIONS_VPNSTATE_OBJECT_DATA_TYPE)
      };
      this.componentsMetadataDataTypesMap = MapsKt.mapOf(var1);
      this.componentsMetadata = new AppFunctionComponentsMetadata(this.componentsMetadataDataTypesMap);
   }

   @NotNull
   public Map<String, CompileTimeAppFunctionMetadata> getFunctionIdToMetadataMap() {
      return this.functionIdToMetadataMap;
   }

   @NotNull
   public AppFunctionComponentsMetadata getComponentsMetadata() {
      return this.componentsMetadata;
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCallApiMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCallApiMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCallApiMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_METHOD_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata METHOD_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "method", true, (AppFunctionDataTypeMetadata)PARAMETER_METADATA_METHOD_PRIMITIVE_DATA_TYPE, "The request method: GET, POST, PUT, PATCH or DELETE."
      );
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_PATH_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata PATH_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "path",
         true,
         (AppFunctionDataTypeMetadata)PARAMETER_METADATA_PATH_PRIMITIVE_DATA_TYPE,
         "The route path starting with \"/\", with the query string if any."
      );
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_BODY_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(true, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata BODY_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "body", true, (AppFunctionDataTypeMetadata)PARAMETER_METADATA_BODY_PRIMITIVE_DATA_TYPE, "The request body as a JSON string; none when empty."
      );
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST;
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.ApiResponse", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA;

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }

      static {
         AppFunctionParameterMetadata[] var0 = new AppFunctionParameterMetadata[]{METHOD_PARAMETER_METADATA, PATH_PARAMETER_METADATA, BODY_PARAMETER_METADATA};
         PARAMETER_METADATA_LIST = CollectionsKt.listOf(var0);
         APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#callApi", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCheckExitMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCheckExitMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCheckExitMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_DIRECTION_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata DIRECTION_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "direction", true, (AppFunctionDataTypeMetadata)PARAMETER_METADATA_DIRECTION_PRIMITIVE_DATA_TYPE, "The direction identifier, such as \"vpn-1\"."
      );
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST = CollectionsKt.listOf(DIRECTION_PARAMETER_METADATA);
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.ExitCheck", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#checkExit", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCheckUrlMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCheckUrlMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsCheckUrlMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_URL_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata URL_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "url",
         true,
         (AppFunctionDataTypeMetadata)PARAMETER_METADATA_URL_PRIMITIVE_DATA_TYPE,
         "The address to check; https is assumed when the scheme is missing."
      );
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_APPPACKAGE_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(true, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata APPPACKAGE_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "appPackage",
         true,
         (AppFunctionDataTypeMetadata)PARAMETER_METADATA_APPPACKAGE_PRIMITIVE_DATA_TYPE,
         "The package name of the app whose routing rules apply; none when empty."
      );
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST;
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.UrlCheckReport", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA;

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }

      static {
         AppFunctionParameterMetadata[] var0 = new AppFunctionParameterMetadata[]{URL_PARAMETER_METADATA, APPPACKAGE_PARAMETER_METADATA};
         PARAMETER_METADATA_LIST = CollectionsKt.listOf(var0);
         APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#checkUrl", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsFindAppsMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsFindAppsMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsFindAppsMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_QUERY_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata QUERY_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "query",
         true,
         (AppFunctionDataTypeMetadata)PARAMETER_METADATA_QUERY_PRIMITIVE_DATA_TYPE,
         "At least 2 characters of the app name or package name, ignoring case."
      );
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST = CollectionsKt.listOf(QUERY_PARAMETER_METADATA);
      @NotNull
      private static final AppFunctionReferenceTypeMetadata ARRAY_RESPONSE_VALUE_TYPE_REFERENCE_ITEM_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.AppMatch", false, ""
      );
      @NotNull
      private static final AppFunctionArrayTypeMetadata ARRAY_RESPONSE_VALUE_TYPE = new AppFunctionArrayTypeMetadata(
         (AppFunctionDataTypeMetadata)ARRAY_RESPONSE_VALUE_TYPE_REFERENCE_ITEM_TYPE, false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)ARRAY_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#findApps", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsGetApiHelpMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsGetApiHelpMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsGetApiHelpMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST = CollectionsKt.emptyList();
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.ApiResponse", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#getApiHelp", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsGetVpnStatusMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsGetVpnStatusMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsGetVpnStatusMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST = CollectionsKt.emptyList();
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.VpnState", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#getVpnStatus", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsListExitsMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsListExitsMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsListExitsMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_DIRECTION_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata DIRECTION_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "direction", true, (AppFunctionDataTypeMetadata)PARAMETER_METADATA_DIRECTION_PRIMITIVE_DATA_TYPE, "The direction identifier, such as \"vpn-1\"."
      );
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_QUERY_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(true, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata QUERY_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "query",
         true,
         (AppFunctionDataTypeMetadata)PARAMETER_METADATA_QUERY_PRIMITIVE_DATA_TYPE,
         "Text to look for in exit names, ignoring case; all exits when empty."
      );
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST;
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.ExitList", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA;

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }

      static {
         AppFunctionParameterMetadata[] var0 = new AppFunctionParameterMetadata[]{DIRECTION_PARAMETER_METADATA, QUERY_PARAMETER_METADATA};
         PARAMETER_METADATA_LIST = CollectionsKt.listOf(var0);
         APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#listExits", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsSelectExitMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsSelectExitMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsSelectExitMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_DIRECTION_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata DIRECTION_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "direction", true, (AppFunctionDataTypeMetadata)PARAMETER_METADATA_DIRECTION_PRIMITIVE_DATA_TYPE, "The direction identifier, such as \"vpn-1\"."
      );
      @NotNull
      private static final AppFunctionStringTypeMetadata PARAMETER_METADATA_EXIT_PRIMITIVE_DATA_TYPE = new AppFunctionStringTypeMetadata(false, "", null, (List)null, null);
      @NotNull
      private static final AppFunctionParameterMetadata EXIT_PARAMETER_METADATA = new AppFunctionParameterMetadata(
         "exit", true, (AppFunctionDataTypeMetadata)PARAMETER_METADATA_EXIT_PRIMITIVE_DATA_TYPE, "The exact exit name from the list of exits."
      );
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST;
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.ExitSelection", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA;

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }

      static {
         AppFunctionParameterMetadata[] var0 = new AppFunctionParameterMetadata[]{DIRECTION_PARAMETER_METADATA, EXIT_PARAMETER_METADATA};
         PARAMETER_METADATA_LIST = CollectionsKt.listOf(var0);
         APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#selectExit", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsStartVpnMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsStartVpnMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsStartVpnMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST = CollectionsKt.emptyList();
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.VpnState", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#startVpn", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }
   }

      private static final class ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsStopVpnMetadataObject {
      @NotNull
      public static final $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsStopVpnMetadataObject INSTANCE = new $LxBoxAppFunctions_AppFunctionInventory.ComLeadaxeLxboxAppfunctionsLxBoxAppFunctionsStopVpnMetadataObject();
      @Nullable
      private static final AppFunctionSchemaMetadata SCHEMA_METADATA;
      @NotNull
      private static final List<AppFunctionParameterMetadata> PARAMETER_METADATA_LIST = CollectionsKt.emptyList();
      @NotNull
      private static final AppFunctionReferenceTypeMetadata REFERENCE_RESPONSE_VALUE_TYPE = new AppFunctionReferenceTypeMetadata(
         "com.leadaxe.lxbox.appfunctions.VpnState", false, ""
      );
      @NotNull
      private static final AppFunctionResponseMetadata RESPONSE_METADATA = new AppFunctionResponseMetadata(
         (AppFunctionDataTypeMetadata)REFERENCE_RESPONSE_VALUE_TYPE, ""
      );
      @NotNull
      private static final CompileTimeAppFunctionMetadata APP_FUNCTION_METADATA = new CompileTimeAppFunctionMetadata("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#stopVpn", false, SCHEMA_METADATA, PARAMETER_METADATA_LIST, RESPONSE_METADATA, null, null, null, 0, 0, false);

      @NotNull
      public final CompileTimeAppFunctionMetadata getAPP_FUNCTION_METADATA() {
         return APP_FUNCTION_METADATA;
      }
   }
}
