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

package com.google.cloud.retail.v2;

// [START retail_v2_servingconfigservice_add_control]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.AddControlRequest;
import com.google.cloud.retail.v2.ServingConfig;
import com.google.cloud.retail.v2.ServingConfigServiceClient;
import java.io.IOException;

public class AddControl {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String servingConfigId = "example-serving_config_id";
    String controlId = "example-control_id";
    String projectId = "example-project_id";
    addControl(locationId, catalogId, servingConfigId, controlId, projectId);
  }

  public static void addControl(
      String locationId,
      String catalogId,
      String servingConfigId,
      String controlId,
      String projectId)
      throws Exception {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String servingConfig =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/servingConfigs/%s",
              projectId, locationId, catalogId, servingConfigId);

      AddControlRequest request =
          AddControlRequest.newBuilder()
              .setServingConfig(servingConfig)
              .setControlId(controlId)
              .build();

      ServingConfig response = client.addControl(request);
      System.out.println("Added control to serving config: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the serving config and control exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: AddControl request failed for serving config %s in project %s, location %s: %s",
              servingConfigId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END retail_v2_servingconfigservice_add_control]