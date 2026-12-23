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

package com.google.cloud.configdelivery.v1beta;

// [START configdelivery_v1beta_configdelivery_resourcebundles_list]
import com.google.cloud.configdelivery.v1beta.ConfigDeliveryClient;
import com.google.cloud.configdelivery.v1beta.ConfigDeliverySettings;
import com.google.cloud.configdelivery.v1beta.ListResourceBundlesRequest;
import com.google.cloud.configdelivery.v1beta.LocationName;
import com.google.cloud.configdelivery.v1beta.ResourceBundle;
import java.time.Instant;

public class ListResourceBundles {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listResourceBundles(projectId, locationId);
  }

  /**
   * Lists ResourceBundle resources in a Google Cloud project and location.
   *
   * @param projectId the Google Cloud project ID
   * @param locationId the Google Cloud location ID (for example, us-central1)
   * @throws Exception if the Config Delivery client or RPC call fails
   */
  public static void listResourceBundles(String projectId, String locationId) throws Exception {
    ConfigDeliverySettings settings = ConfigDeliverySettings.newHttpJsonBuilder().build();
    try (ConfigDeliveryClient client = ConfigDeliveryClient.create(settings)) {
      String parent = LocationName.of(projectId, locationId).toString();

      ListResourceBundlesRequest request =
          ListResourceBundlesRequest.newBuilder()
              .setParent(parent)
              .build();

      for (ResourceBundle resourceBundle : client.listResourceBundles(request).iterateAll()) {
        System.out.println("Resource ID: " + resourceBundle.getName());
        if (resourceBundle.hasCreateTime()) {
          System.out.println(
              "Creation Date: "
                  + Instant.ofEpochSecond(
                      resourceBundle.getCreateTime().getSeconds(),
                      resourceBundle.getCreateTime().getNanos()));
        }
        if (!resourceBundle.getDescription().isEmpty()) {
          System.out.println("Description: " + resourceBundle.getDescription());
        }
      }
    }
  }
}
// [END configdelivery_v1beta_configdelivery_resourcebundles_list]