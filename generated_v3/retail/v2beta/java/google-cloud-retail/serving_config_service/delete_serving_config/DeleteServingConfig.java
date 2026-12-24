// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_servingconfigservice_servingconfig_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.DeleteServingConfigRequest;
import com.google.cloud.retail.v2beta.ServingConfigName;
import com.google.cloud.retail.v2beta.ServingConfigServiceClient;
import java.io.IOException;

public class DeleteServingConfig {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String servingConfigId = "example-serving_config_id";
    String projectNumber = "example-project_number";
    deleteServingConfig(locationId, catalogId, servingConfigId, projectNumber);
  }

  public static void deleteServingConfig(
      String locationId, String catalogId, String servingConfigId, String projectNumber)
      throws Exception {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String name =
          ServingConfigName.of(projectNumber, locationId, catalogId, servingConfigId).toString();

      DeleteServingConfigRequest request =
          DeleteServingConfigRequest.newBuilder().setName(name).build();

      client.deleteServingConfig(request);
      System.out.println("Deleted serving config: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteServingConfig request failed for serving config "
              + servingConfigId
              + " in project "
              + projectNumber
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_servingconfigservice_servingconfig_delete]