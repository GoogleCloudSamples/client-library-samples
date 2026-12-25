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

// [START configdelivery_v1beta_configdelivery_rollouts_list]
import com.google.cloud.configdelivery.v1beta.ConfigDeliveryClient;
import com.google.cloud.configdelivery.v1beta.ConfigDeliverySettings;
import com.google.cloud.configdelivery.v1beta.FleetPackageName;
import com.google.cloud.configdelivery.v1beta.Rollout;

public class ListRollouts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String fleetPackageId = "example-fleet-package-id";
    listRollouts(projectId, locationId, fleetPackageId);
  }

  /** Lists rollouts for a FleetPackage in a project and location. */
  public static void listRollouts(String projectId, String locationId, String fleetPackageId)
      throws Exception {
    // Initialize client with HTTP/JSON transport that will be closed at the end of the block
    ConfigDeliverySettings settings = ConfigDeliverySettings.newHttpJsonBuilder().build();
    try (ConfigDeliveryClient client = ConfigDeliveryClient.create(settings)) {
      String parent = FleetPackageName.of(projectId, locationId, fleetPackageId).toString();
      for (Rollout rollout : client.listRollouts(parent).iterateAll()) {
        System.out.println("Rollout: " + rollout.getName());
        if (rollout.hasCreateTime()) {
          System.out.println("Create Time: " + rollout.getCreateTime().getSeconds());
        }
        if (rollout.hasInfo()) {
          System.out.println("State: " + rollout.getInfo().getState());
        }
      }
    }
  }
}
// [END configdelivery_v1beta_configdelivery_rollouts_list]